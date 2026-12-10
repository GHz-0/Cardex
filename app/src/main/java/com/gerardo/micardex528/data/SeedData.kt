package com.gerardo.micardex528.data

/** Historial tomado del kárdex (Seguimiento del Alumno) para tener datos desde el inicio. */
object SeedData {
    private fun s(name: String, sem: Int, n: Int?, r: Int? = null, e: Int? = null) =
        Subject(name = name, semester = sem, normalGrade = n, repetitionGrade = r, specialGrade = e)

    val subjects: List<Subject> = listOf(
        // Semestre 1 (ago-dic 2022)
        s("Cálculo Diferencial", 1, 70),
        s("Fundamentos de Programación", 1, 83),
        s("Taller de Ética", 1, 99),
        s("Matemáticas Discretas", 1, 73),
        s("Taller de Administración", 1, 93),
        s("Fundamentos de Investigación", 1, 94),
        // Semestre 2 (ene-jun 2023)
        s("Cálculo Integral", 2, 75),
        s("Química", 2, 79),
        s("Programación Orientada a Objetos", 2, 88),
        s("Álgebra Lineal", 2, 98),
        s("Física General", 2, null, null, 71),
        s("Desarrollo Sustentable", 2, 95),
        s("Contabilidad Financiera", 2, 99),
        // Semestre 3 (ago-dic 2023)
        s("Investigación de Operaciones", 3, 75),
        s("Fundamentos de Bases de Datos", 3, 79),
        s("Probabilidad y Estadística", 3, null, 99),
        s("Cálculo Vectorial", 3, 91),
        s("Taller de Sistemas Operativos", 3, 75),
        s("Principios Eléctricos y Aplicaciones Digitales", 3, 76),
        s("Estructura de Datos", 3, 87),
        // Semestre 4 (ene-jun 2024)
        s("Simulación", 4, 96),
        s("Fundamentos de Telecomunicaciones", 4, 83),
        s("Arquitectura de Computadoras", 4, 90),
        s("Ecuaciones Diferenciales", 4, 86),
        // Semestre 5 (ago-dic 2024)
        s("Taller de Bases de Datos", 5, 92),
        s("Tópicos Avanzados de Programación", 5, 75),
        s("Métodos Numéricos", 5, 80),
        // Semestre 6 (ene-jun 2025)
        s("Administración de Bases de Datos", 6, 90),
        s("Fundamentos de Ingeniería de Software", 6, 78),
        s("Sistemas Operativos", 6, 75),
        s("Redes de Computadoras", 6, 90),
        s("Lenguajes y Autómatas I", 6, 86),
        s("Programación Web", 6, 93),
        // Semestre 7 (ago-dic 2025)
        s("Cultura Empresarial", 7, 83),
        s("Lenguajes de Interfaz", 7, 81),
        s("Ingeniería de Software", 7, 74),
        s("Graficación", 7, 85),
        s("Lenguajes y Autómatas II", 7, 78),
        s("Conmutación y Enrutamiento de Redes de Datos", 7, 97),
        // Semestre 8 (ene-jun 2026)
        s("Taller de Investigación I", 8, 97),
        s("Programación Lógica y Funcional", 8, 91),
        s("Gestión de Proyectos de Software", 8, 77),
        s("Administración de Redes", 8, 100),
        s("Sistemas Programables", 8, 79),
        s("Proyectos y Planes Tecnológicos", 8, 86),
        s("E-Business", 8, 90),
    )
}
