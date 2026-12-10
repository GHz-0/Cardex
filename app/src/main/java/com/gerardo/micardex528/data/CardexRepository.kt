package com.gerardo.micardex528.data

import kotlinx.coroutines.flow.Flow

/**
 * Repositorio: único punto por el que el ViewModel accede a los datos de materias.
 * Así el ViewModel no conoce el DAO ni Room directamente.
 */
class CardexRepository(private val dao: SubjectDao) {

    val subjects: Flow<List<Subject>> = dao.observeAll()
    val generalAverage: Flow<Double?> = dao.observeGeneralAverage()
    val semesterAverages: Flow<List<SemesterAverage>> = dao.observeSemesterAverages()

    // Si la materia es nueva (id = 0) se inserta, si ya existe se actualiza.
    suspend fun save(subject: Subject) {
        if (subject.id == 0) dao.insert(subject) else dao.update(subject)
    }

    suspend fun delete(subject: Subject) = dao.delete(subject)

    suspend fun loadSeed() = dao.insertAll(SeedData.subjects)
}
