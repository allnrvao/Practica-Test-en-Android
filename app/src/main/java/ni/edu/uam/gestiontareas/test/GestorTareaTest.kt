package ni.edu.uam.gestiontareas.test

import ni.edu.uam.gestiontareas.Repository.GestorTareas
import kotlin.test.assertEquals


class GestorTareasTest {

    private lateinit var gestor: GestorTareas

    @Before
    fun setUp() {
        gestor = GestorTareas()
    }

    @Test
    fun agregarTarea_incrementaLaLista() {

        gestor.agregarTarea(
            "Estudiar Kotlin",
            "Repasar ViewModel"
        )

        assertEquals(
            1,
            gestor.obtenerTodas().size
        )
    }

    @Test
    fun eliminarTarea_desapareceDeLaLista() {

        gestor.agregarTarea(
            "Tarea 1",
            "Descripción"
        )

        val id = gestor.obtenerTodas()[0].id

        gestor.eliminarTarea(id)

        assertTrue(
            gestor.obtenerTodas().isEmpty()
        )
    }

    @Test
    fun completarTarea_cambiaEstadoACompletada() {

        gestor.agregarTarea(
            "Tarea 1",
            "Descripción"
        )

        val id = gestor.obtenerTodas()[0].id

        gestor.completarTarea(id)

        assertTrue(
            gestor.obtenerTodas()[0].completada
        )
    }

    @Test
    fun contarPendientes_retornaCantidadCorrecta() {

        gestor.agregarTarea(
            "Tarea 1",
            "Descripción"
        )

        gestor.agregarTarea(
            "Tarea 2",
            "Descripción"
        )

        val id = gestor.obtenerTodas()[0].id

        gestor.completarTarea(id)

        assertEquals(
            1,
            gestor.contarPendientes()
        )
    }

    @Test
    fun listaVacia_retornaCeroPendientes() {

        assertEquals(
            0,
            gestor.contarPendientes()
        )
    }

    /**
     * PRUEBA NEGATIVA
     * Esta prueba está diseñada para FALLAR intencionalmente.
     */
    @Test
    fun pruebaNegativa_fallaIntencionalmente() {

        gestor.agregarTarea(
            "Tarea 1",
            "Descripción"
        )

        // Hay 1 tarea pendiente, pero esperamos incorrectamente 0
        assertEquals(
            0,
            gestor.contarPendientes()
        )
    }
}