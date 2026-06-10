package ni.edu.uam.gestiontareas.viewmodel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import ni.edu.uam.gestiontareas.Repository.GestorTareas
import ni.edu.uam.gestiontareas.model.Tarea


class TareaViewModel : ViewModel() {

    private val gestor = GestorTareas()

    var tareas by mutableStateOf(listOf<Tarea>())
        private set

    init {
        actualizarLista()
    }

    private fun actualizarLista() {
        tareas = gestor.obtenerTodas()
    }

    fun agregarTarea(
        titulo: String,
        descripcion: String
    ) {
        if (titulo.isNotBlank()) {
            gestor.agregarTarea(titulo, descripcion)
            actualizarLista()
        }
    }

    fun eliminarTarea(id: Int) {
        gestor.eliminarTarea(id)
        actualizarLista()
    }

    fun completarTarea(id: Int) {
        gestor.completarTarea(id)
        actualizarLista()
    }

    fun contarPendientes(): Int {
        return gestor.contarPendientes()
    }

    fun porcentajeCompletadas(): Float {
        return gestor.porcentajeCompletadas()
    }

    fun mostrarPendientes() {
        tareas = gestor.obtenerPendientes()
    }

    fun mostrarCompletadas() {
        tareas = gestor.obtenerCompletadas()
    }

    fun mostrarTodas() {
        tareas = gestor.obtenerTodas()
    }

    fun ordenarAlfabeticamente() {
        tareas = gestor.ordenarAlfabeticamente()
    }
}