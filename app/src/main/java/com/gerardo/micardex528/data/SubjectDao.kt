package com.gerardo.micardex528.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SubjectDao {

    @Query("SELECT * FROM subjects ORDER BY semester, name")
    fun observeAll(): Flow<List<Subject>>

    // AVG ignora los NULL, así que las materias sin calificación no afectan el promedio.
    @Query("SELECT AVG(COALESCE(specialGrade, repetitionGrade, normalGrade)) FROM subjects")
    fun observeGeneralAverage(): Flow<Double?>

    @Query(
        """
        SELECT semester,
               AVG(COALESCE(specialGrade, repetitionGrade, normalGrade)) AS average,
               COUNT(*) AS total
        FROM subjects
        WHERE COALESCE(specialGrade, repetitionGrade, normalGrade) IS NOT NULL
        GROUP BY semester
        ORDER BY semester
        """
    )
    fun observeSemesterAverages(): Flow<List<SemesterAverage>>

    @Insert
    suspend fun insert(subject: Subject)

    @Insert
    suspend fun insertAll(subjects: List<Subject>)

    @Update
    suspend fun update(subject: Subject)

    @Delete
    suspend fun delete(subject: Subject)
}
