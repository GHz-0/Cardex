package com.gerardo.micardex528.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.gerardo.micardex528.data.Subject

private fun String.gradeOrNull(): Int? = trim().toIntOrNull()?.takeIf { it in 0..100 }
private fun String.validGrade(): Boolean = isBlank() || gradeOrNull() != null

@Composable
fun SubjectDialog(
    initial: Subject?,
    onDismiss: () -> Unit,
    onSave: (Subject) -> Unit,
    onDelete: (Subject) -> Unit,
) {
    val c = MaterialTheme.colorScheme
    var name by remember { mutableStateOf(initial?.name ?: "") }
    var semester by remember { mutableStateOf(initial?.semester?.toString() ?: "") }
    var normal by remember { mutableStateOf(initial?.normalGrade?.toString() ?: "") }
    var repetition by remember { mutableStateOf(initial?.repetitionGrade?.toString() ?: "") }
    var special by remember { mutableStateOf(initial?.specialGrade?.toString() ?: "") }
    var error by remember { mutableStateOf<String?>(null) }

    val numeric = KeyboardOptions(keyboardType = KeyboardType.Number)

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = c.surfaceContainerHigh,
        title = { Eyebrow(if (initial == null) "Nueva materia" else "Editar materia", color = c.primary) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(name, { name = it }, label = { Text("Nombre de la materia") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(
                    semester, { semester = it.filter(Char::isDigit).take(2) },
                    label = { Text("Semestre") }, singleLine = true, keyboardOptions = numeric,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    normal, { normal = it.filter(Char::isDigit).take(3) },
                    label = { Text("Calificación normal") }, singleLine = true, keyboardOptions = numeric,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    repetition, { repetition = it.filter(Char::isDigit).take(3) },
                    label = { Text("Calificación en repetición") }, singleLine = true, keyboardOptions = numeric,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    special, { special = it.filter(Char::isDigit).take(3) },
                    label = { Text("Calificación en especial") }, singleLine = true, keyboardOptions = numeric,
                    modifier = Modifier.fillMaxWidth(),
                )
                error?.let { Text(it, color = c.error, style = MaterialTheme.typography.bodyMedium) }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val sem = semester.toIntOrNull()
                when {
                    name.isBlank() -> error = "Escribe el nombre de la materia."
                    sem == null || sem !in 1..15 -> error = "El semestre debe estar entre 1 y 15."
                    !(normal.validGrade() && repetition.validGrade() && special.validGrade()) ->
                        error = "Las calificaciones deben estar entre 0 y 100."
                    else -> onSave(
                        Subject(
                            id = initial?.id ?: 0,
                            name = name.trim(),
                            semester = sem,
                            normalGrade = normal.gradeOrNull(),
                            repetitionGrade = repetition.gradeOrNull(),
                            specialGrade = special.gradeOrNull(),
                        )
                    )
                }
            }) { Text("GUARDAR", color = c.primary, style = MaterialTheme.typography.labelLarge) }
        },
        dismissButton = {
            Row {
                if (initial != null) {
                    TextButton(onClick = { onDelete(initial) }) {
                        Text("ELIMINAR", color = c.tertiary, style = MaterialTheme.typography.labelLarge)
                    }
                }
                TextButton(onClick = onDismiss) {
                    Text("CANCELAR", color = c.onSurfaceVariant, style = MaterialTheme.typography.labelLarge)
                }
            }
        },
    )
}
