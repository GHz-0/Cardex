package com.gerardo.micardex528.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.gerardo.micardex528.CardexViewModel
import com.gerardo.micardex528.Profile
import com.gerardo.micardex528.data.Subject
import java.util.Locale

private fun Double?.fmt(): String = if (this == null) "—" else String.format(Locale.US, "%.2f", this)

@Composable
fun HomeScreen(vm: CardexViewModel, profile: Profile, onEditProfile: () -> Unit) {
    val c = MaterialTheme.colorScheme
    val subjects by vm.subjects.collectAsState()
    val general by vm.generalAverage.collectAsState()
    val semesters by vm.semesterAverages.collectAsState()
    val mode by vm.themeMode.collectAsState()

    var tab by remember { mutableIntStateOf(0) }
    var dialogOpen by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<Subject?>(null) }

    val semesterAvg = remember(semesters) { semesters.associate { it.semester to it.average } }

    Box(Modifier.fillMaxSize().background(c.background).crossGrid(c.outline.copy(alpha = 0.55f))) {
        Column(Modifier.fillMaxSize().systemBarsPadding()) {

            // Encabezado
            Column(Modifier.padding(start = 20.dp, end = 20.dp, top = 12.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Eyebrow("Control ${profile.controlNumber}")
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Pill(
                            when (mode) { 1 -> "Claro"; 2 -> "Oscuro"; else -> "Auto" },
                            selected = false,
                            onClick = vm::cycleTheme,
                        )
                        Pill("Perfil", selected = false, onClick = onEditProfile)
                    }
                }
                Spacer(Modifier.height(14.dp))
                HeroTitle("Mi", "cardex")
                Spacer(Modifier.height(4.dp))
                Text(profile.name, color = c.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
            }

            Spacer(Modifier.height(16.dp))

            // Resumen
            Panel(Modifier.padding(horizontal = 20.dp).fillMaxWidth()) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1.4f)) {
                        Eyebrow("Promedio general")
                        Spacer(Modifier.height(4.dp))
                        Text(general.fmt(), color = c.primary, style = MaterialTheme.typography.displaySmall)
                    }
                    Column(Modifier.weight(1f)) {
                        Eyebrow("Materias")
                        Spacer(Modifier.height(4.dp))
                        Text("${subjects?.size ?: 0}", color = c.onSurface, style = MaterialTheme.typography.headlineSmall)
                    }
                    Column(Modifier.weight(1f)) {
                        Eyebrow("Semestres")
                        Spacer(Modifier.height(4.dp))
                        Text("${semesters.size}", color = c.onSurface, style = MaterialTheme.typography.headlineSmall)
                    }
                }
            }

            Spacer(Modifier.height(14.dp))

            Row(Modifier.padding(horizontal = 20.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Pill("Materias", tab == 0, { tab = 0 })
                Pill("Promedios", tab == 1, { tab = 1 })
            }

            Spacer(Modifier.height(12.dp))

            val list = subjects
            when {
                list == null -> Unit
                list.isEmpty() -> EmptyState(onSeed = vm::loadSeed, onAdd = { editing = null; dialogOpen = true })
                tab == 0 -> SubjectList(list, semesterAvg) { editing = it; dialogOpen = true }
                else -> AveragesList(general, semesters)
            }
        }

        // Botón de agregar
        Box(
            Modifier
                .align(Alignment.BottomEnd)
                .navigationBarsPadding()
                .padding(20.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(c.primary)
                .clickable { editing = null; dialogOpen = true }
                .padding(horizontal = 18.dp, vertical = 14.dp)
        ) {
            Text("+ MATERIA", color = c.onPrimary, style = MaterialTheme.typography.labelLarge)
        }
    }

    if (dialogOpen) {
        SubjectDialog(
            initial = editing,
            onDismiss = { dialogOpen = false },
            onSave = { vm.save(it); dialogOpen = false },
            onDelete = { vm.delete(it); dialogOpen = false },
        )
    }
}

@Composable
private fun EmptyState(onSeed: () -> Unit, onAdd: () -> Unit) {
    val c = MaterialTheme.colorScheme
    Panel(Modifier.padding(horizontal = 20.dp).fillMaxWidth()) {
        Column(Modifier.padding(20.dp)) {
            Eyebrow("Sin materias")
            Spacer(Modifier.height(8.dp))
            Text(
                "Captura tus materias una por una o carga el historial de tu kárdex para empezar.",
                color = c.onSurface,
                style = MaterialTheme.typography.bodyLarge,
            )
            Spacer(Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Pill("Cargar mi kárdex", true, onSeed)
                Pill("Agregar", false, onAdd)
            }
        }
    }
}

@Composable
private fun SubjectList(list: List<Subject>, semesterAvg: Map<Int, Double>, onClick: (Subject) -> Unit) {
    val c = MaterialTheme.colorScheme
    val grouped = remember(list) { list.groupBy { it.semester }.toSortedMap() }
    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 110.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        grouped.forEach { (sem, subjects) ->
            item(key = "h$sem") {
                Row(
                    Modifier.fillMaxWidth().padding(top = 14.dp, bottom = 2.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Eyebrow("Semestre $sem", color = c.secondary)
                    Eyebrow("Prom. ${semesterAvg[sem].fmt()}")
                }
            }
            items(subjects, key = { it.id }) { SubjectRow(it) { onClick(it) } }
        }
    }
}

@Composable
private fun SubjectRow(subject: Subject, onClick: () -> Unit) {
    val c = MaterialTheme.colorScheme
    val final = subject.finalGrade
    Panel(Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable(onClick = onClick)) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(subject.name, color = c.onSurface, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    subject.normalGrade?.let { GradeTag("Normal", it) }
                    subject.repetitionGrade?.let { GradeTag("Repetición", it) }
                    subject.specialGrade?.let { GradeTag("Especial", it) }
                    if (final == null) Eyebrow("Sin calificación")
                }
            }
            Spacer(Modifier.width(10.dp))
            Text(
                final?.toString() ?: "—",
                color = if (final != null && final < 70) c.tertiary else c.primary,
                style = MaterialTheme.typography.headlineSmall,
            )
        }
    }
}

@Composable
private fun GradeTag(label: String, grade: Int) {
    val c = MaterialTheme.colorScheme
    Text(
        "${label.uppercase()} $grade",
        color = if (grade < 70) c.tertiary else c.onSurfaceVariant,
        style = MaterialTheme.typography.labelSmall,
    )
}

@Composable
private fun AveragesList(general: Double?, semesters: List<com.gerardo.micardex528.data.SemesterAverage>) {
    val c = MaterialTheme.colorScheme
    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 110.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        items(semesters, key = { it.semester }) { s ->
            Panel(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(14.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column {
                            Eyebrow("Semestre ${s.semester}", color = c.secondary)
                            Spacer(Modifier.height(2.dp))
                            Eyebrow("${s.total} materias")
                        }
                        Text(s.average.fmt(), color = c.primary, style = MaterialTheme.typography.headlineSmall)
                    }
                    Spacer(Modifier.height(10.dp))
                    Box(Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)).background(c.outline)) {
                        Box(
                            Modifier
                                .fillMaxWidth((s.average / 100.0).toFloat().coerceIn(0f, 1f))
                                .fillMaxHeight()
                                .background(c.primary)
                        )
                    }
                }
            }
        }
    }
}
