package com.gerardo.micardex528.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.gerardo.micardex528.Profile

@Composable
fun ProfileScreen(initial: Profile?, onSave: (String, String) -> Unit) {
    val c = MaterialTheme.colorScheme
    var control by remember { mutableStateOf(initial?.controlNumber ?: "") }
    var name by remember { mutableStateOf(initial?.name ?: "") }
    var error by remember { mutableStateOf<String?>(null) }

    Box(Modifier.fillMaxSize().background(c.background).crossGrid(c.outline.copy(alpha = 0.55f))) {
        Column(
            Modifier.fillMaxSize().systemBarsPadding().imePadding().padding(24.dp),
            verticalArrangement = Arrangement.Center,
        ) {
            Eyebrow("Datos del alumno")
            Spacer(Modifier.height(8.dp))
            HeroTitle("Tus", "datos")
            Spacer(Modifier.height(8.dp))
            Text(
                "Se guardan en el dispositivo y no forman parte de la base de datos de materias.",
                color = c.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium,
            )
            Spacer(Modifier.height(28.dp))
            OutlinedTextField(
                value = control,
                onValueChange = { control = it.filter(Char::isDigit).take(12) },
                label = { Text("Número de control") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nombre completo") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
            error?.let {
                Spacer(Modifier.height(8.dp))
                Text(it, color = c.error, style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(Modifier.height(24.dp))
            Box(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(c.primary)
                    .clickable {
                        if (control.isBlank() || name.isBlank()) {
                            error = "Escribe tu número de control y tu nombre para continuar."
                        } else onSave(control, name)
                    }
                    .padding(vertical = 14.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text("GUARDAR", color = c.onPrimary, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}
