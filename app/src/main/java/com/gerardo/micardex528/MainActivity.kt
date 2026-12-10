package com.gerardo.micardex528

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.gerardo.micardex528.ui.CardexTheme
import com.gerardo.micardex528.ui.HomeScreen
import com.gerardo.micardex528.ui.ProfileScreen

class MainActivity : ComponentActivity() {
    private val vm: CardexViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val mode by vm.themeMode.collectAsState()
            val dark = when (mode) {
                1 -> false
                2 -> true
                else -> isSystemInDarkTheme()
            }
            CardexTheme(dark) { CardexApp(vm) }
        }
    }
}

@Composable
private fun CardexApp(vm: CardexViewModel) {
    val profile by vm.profile.collectAsState()
    var editingProfile by remember { mutableStateOf(false) }

    BackHandler(enabled = editingProfile) { editingProfile = false }

    val current = profile
    if (current == null || editingProfile) {
        ProfileScreen(
            initial = current,
            onSave = { control, name ->
                vm.saveProfile(control, name)
                editingProfile = false
            },
        )
    } else {
        HomeScreen(vm = vm, profile = current, onEditProfile = { editingProfile = true })
    }
}
