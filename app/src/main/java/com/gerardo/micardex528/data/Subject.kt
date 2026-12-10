package com.gerardo.micardex528.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Única tabla de la base de datos: una fila por materia. */
@Entity(tableName = "subjects")
data class Subject(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val semester: Int,
    val normalGrade: Int? = null,
    val repetitionGrade: Int? = null,
    val specialGrade: Int? = null,
) {
    /** Calificación vigente: especial > repetición > normal. */
    val finalGrade: Int?
        get() = specialGrade ?: repetitionGrade ?: normalGrade
}

/** Resultado de la consulta de promedio por semestre. */
data class SemesterAverage(
    val semester: Int,
    val average: Double,
    val total: Int,
)
