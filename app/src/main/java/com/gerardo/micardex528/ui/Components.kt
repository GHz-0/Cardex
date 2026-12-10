package com.gerardo.micardex528.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** Fondo de cruces "+" como el de las capturas de referencia. */
fun Modifier.crossGrid(color: Color, step: Dp = 44.dp): Modifier = drawBehind {
    val s = step.toPx()
    val arm = 4.dp.toPx()
    val sw = 1.dp.toPx()
    var x = s / 2
    while (x < size.width) {
        var y = s / 2
        while (y < size.height) {
            drawLine(color, Offset(x - arm, y), Offset(x + arm, y), sw)
            drawLine(color, Offset(x, y - arm), Offset(x, y + arm), sw)
            y += s
        }
        x += s
    }
}

/** Etiqueta pequeña, en mayúsculas y espaciada. */
@Composable
fun Eyebrow(text: String, modifier: Modifier = Modifier, color: Color = MaterialTheme.colorScheme.onSurfaceVariant) {
    Text(text.uppercase(), modifier, color = color, style = MaterialTheme.typography.labelSmall)
}

/** Título grande: la primera parte en blanco/negro y la segunda con el acento. */
@Composable
fun HeroTitle(first: String, accent: String, modifier: Modifier = Modifier) {
    Text(
        buildAnnotatedString {
            append(first.uppercase())
            append(" ")
            withStyle(SpanStyle(color = MaterialTheme.colorScheme.primary)) { append(accent.uppercase()) }
        },
        modifier,
        color = MaterialTheme.colorScheme.onBackground,
        style = MaterialTheme.typography.displaySmall,
    )
}

@Composable
fun Panel(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        content = content,
    )
}

/** Botón de texto con borde, al estilo de los botones "Lateral / 3D" de la referencia. */
@Composable
fun Pill(text: String, selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val c = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(8.dp)
    Box(
        modifier
            .clip(shape)
            .background(if (selected) c.primaryContainer else Color.Transparent)
            .border(1.dp, if (selected) c.primary else c.outline, shape)
            .clickable(onClick = onClick)
            .padding(PaddingValues(horizontal = 14.dp, vertical = 9.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text.uppercase(),
            color = if (selected) c.primary else c.onSurfaceVariant,
            style = MaterialTheme.typography.labelMedium,
        )
    }
}

/** Sello con borde de color, como los avisos rojos de la referencia. */
@Composable
fun Stamp(text: String, color: Color, modifier: Modifier = Modifier) {
    val shape = RoundedCornerShape(6.dp)
    Box(
        modifier
            .clip(shape)
            .background(color.copy(alpha = 0.12f))
            .border(1.dp, color.copy(alpha = 0.7f), shape)
            .padding(horizontal = 8.dp, vertical = 3.dp)
    ) {
        Text(text.uppercase(), color = color, style = MaterialTheme.typography.labelMedium)
    }
}
