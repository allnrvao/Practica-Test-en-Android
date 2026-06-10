package ni.edu.uam.gestiontareas.Repository

import ni.edu.uam.gestiontareas.model.Tarea
class GestorTareas {

    private val tareas = mutableListOf<Tarea>()
    private var contadorId = 1

    fun agregarTarea(titulo: String, descripcion: String) {
        tareas.add(
            Tarea(
                id = contadorId++,
                titulo = titulo,
                descripcion = descripcion
            )
        )
    }

    fun eliminarTarea(id: Int) {
        tareas.removeIf { it.id == id }
    }

    fun completarTarea(id: Int) {
        tareas.find { it.id == id }?.completada = true
    }

    fun obtenerTodas(): List<Tarea> {
        return tareas
    }

    fun obtenerPendientes(): List<Tarea> {
        return tareas.filter { !it.completada }
    }

    fun obtenerCompletadas(): List<Tarea> {
        return tareas.filter { it.completada }
    }

    fun contarPendientes(): Int {
        return tareas.count { !it.completada }
    }

    fun ordenarAlfabeticamente(): List<Tarea> {
        return tareas.sortedBy { it.titulo }
    }

    fun porcentajeCompletadas(): Float {

        if (tareas.isEmpty())
            return 0f

        val completadas = tareas.count { it.completada }

        return (completadas.toFloat() / tareas.size) * 100
    }
}