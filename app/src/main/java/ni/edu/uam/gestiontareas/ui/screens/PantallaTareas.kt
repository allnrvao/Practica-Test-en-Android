package ni.edu.uam.gestiontareas.ui.screens

import ni.edu.uam.gestiontareas.ui.components.ItemTarea

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ni.edu.uam.gestiontareas.viewmodel.TareaViewModel
import ni.edu.uam.gestiontareas.ui.components.BarraPendientes
import ni.edu.uam.gestiontareas.ui.components.CampoNuevaTarea


@Composable
fun PantallaTareas(
    viewModel: TareaViewModel = viewModel()
) {

    val tareas = viewModel.tareas

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Gestor de Tareas",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        CampoNuevaTarea(
            onAgregar = { titulo, descripcion ->
                viewModel.agregarTarea(
                    titulo,
                    descripcion
                )
            }
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        BarraPendientes(
            pendientes = viewModel.contarPendientes(),
            porcentaje = viewModel.porcentajeCompletadas()
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Button(
                onClick = {
                    viewModel.mostrarTodas()
                }
            ) {
                Text("Todas")
            }

            Button(
                onClick = {
                    viewModel.mostrarPendientes()
                }
            ) {
                Text("Pendientes")
            }

            Button(
                onClick = {
                    viewModel.mostrarCompletadas()
                }
            ) {
                Text("Completadas")
            }

        }

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Button(
            onClick = {
                viewModel.ordenarAlfabeticamente()
            }
        ) {
            Text("Ordenar A-Z")
        }

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            items(
                tareas,
                key = { it.id }
            ) { tarea ->

                ItemTarea(
                    tarea = tarea,
                    onCompletar = {
                        viewModel.completarTarea(
                            tarea.id
                        )
                    },
                    onEliminar = {
                        viewModel.eliminarTarea(
                            tarea.id
                        )
                    }
                )

            }

        }

    }

}