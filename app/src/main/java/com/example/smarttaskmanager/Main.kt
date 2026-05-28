package com.example.smarttaskmanager

data class Task(
    val name: String,
    val priority: Int,
    val estimatedHours: Int,
    val completed: Boolean
)

fun processTasks(tasks: List<Task>, operation: (List<Task>) -> Unit) {
    operation(tasks)
}

fun main() {

    val tasks = listOf(
        Task("Sacar a pasear al perro", 8, 1, false),
        Task("Regar las plantas", 6, 1, true),
        Task("Salir a caminar", 5, 2, false),
        Task("Hacer tarea", 10, 3, false),
        Task("Comprar leche", 4, 1, true),
        Task("Calcular impuestos", 9, 4, false),
        Task("Hacer la cena", 7, 2, true),
        Task("Ir al banco", 8, 2, false),
        Task("Sacar la basura", 6, 1, true),
        Task("Hacer el proyecto", 5, 1, false)
    )

    println("===== Gestor de tareas =====\n")

    println("Todas las tareas:")
    tasks.forEach { println(it) }
    println()

    println("Tareas completadas:")
    tasks.filter { it.completed }.forEach { println(it) }
    println()

    println("Tareas pendientes:")
    tasks.filter { !it.completed }.forEach { println(it) }
    println()

    println("Nombres de las tareas:")
    tasks.map { it.name }.forEach { println(it) }
    println()

    println("Tareas de alta prioridad:")
    tasks.filter { it.priority >= 8 }.forEach { println(it) }
    println()

    println("Tareas ordenadas por prioridad:")
    tasks.sortedByDescending { it.priority }.forEach { println(it) }
    println()

    val totalHours = tasks.sumOf { it.estimatedHours }
    println("Total de horas estimadas:")
    println(totalHours)
    println()

    val averageHours = tasks.map { it.estimatedHours }.average()
    println("Promedio de horas estimadas:")
    println(averageHours)
    println()

    val search = tasks.find { it.name.contains("Proyecto") }
    println("Resultado de busqueda:")
    println(search)
    println()

    val updatedTask = tasks[0].copy(completed = true)
    println("Tarea actualizada:")
    println(updatedTask)
    println()

    println("Procesamiento de tareas (lambda):")
    processTasks(tasks) { list ->
        list.filter { it.priority > 8 }.forEach { println(it.name) }
    }
}