package com.gerardo.micardex528

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.gerardo.micardex528.data.AppDatabase
import com.gerardo.micardex528.data.CardexRepository
import com.gerardo.micardex528.data.SemesterAverage
import com.gerardo.micardex528.data.Subject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/** Datos del alumno: viven en SharedPreferences, no en la base de datos. */
data class Profile(val controlNumber: String, val name: String)

class CardexViewModel(app: Application) : AndroidViewModel(app) {

    private val repository = CardexRepository(AppDatabase.get(app).subjectDao())
    private val prefs = app.getSharedPreferences("cardex_prefs", Context.MODE_PRIVATE)

    // null = todavía cargando
    val subjects: StateFlow<List<Subject>?> = repository.subjects
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val generalAverage: StateFlow<Double?> = repository.generalAverage
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val semesterAverages: StateFlow<List<SemesterAverage>> = repository.semesterAverages
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _profile = MutableStateFlow(readProfile())
    val profile: StateFlow<Profile?> = _profile.asStateFlow()

    /** 0 = sistema, 1 = claro, 2 = oscuro */
    private val _themeMode = MutableStateFlow(prefs.getInt(KEY_THEME, 0))
    val themeMode: StateFlow<Int> = _themeMode.asStateFlow()

    private fun readProfile(): Profile? {
        val control = prefs.getString(KEY_CONTROL, null)
        val name = prefs.getString(KEY_NAME, null)
        return if (control.isNullOrBlank() || name.isNullOrBlank()) null else Profile(control, name)
    }

    fun saveProfile(controlNumber: String, name: String) {
        prefs.edit().putString(KEY_CONTROL, controlNumber.trim()).putString(KEY_NAME, name.trim()).apply()
        _profile.value = Profile(controlNumber.trim(), name.trim())
    }

    fun cycleTheme() {
        val next = (_themeMode.value + 1) % 3
        prefs.edit().putInt(KEY_THEME, next).apply()
        _themeMode.value = next
    }

    fun save(subject: Subject) = viewModelScope.launch { repository.save(subject) }

    fun delete(subject: Subject) = viewModelScope.launch { repository.delete(subject) }

    fun loadSeed() = viewModelScope.launch { repository.loadSeed() }

    private companion object {
        const val KEY_CONTROL = "control_number"
        const val KEY_NAME = "student_name"
        const val KEY_THEME = "theme_mode"
    }
}