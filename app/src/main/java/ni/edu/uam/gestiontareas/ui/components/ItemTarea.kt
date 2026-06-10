package ni.edu.uam.gestiontareas.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ni.edu.uam.gestiontareas.model.Tarea

@Composable
fun ItemTarea(
    tarea: Tarea,
    onCompletar: () -> Unit,
    onEliminar: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = tarea.titulo,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(
                modifier = Modifier.height(4.dp)
            )

            Text(
                text = tarea.descripcion
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                text =
                    if (tarea.completada)
                        "Completada"
                    else
                        "Pendiente"
            )

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Row {

                Button(
                    onClick = onCompletar
                ) {

                    Text("Completar")

                }

                Spacer(
                    modifier = Modifier.width(8.dp)
                )

                Button(
                    onClick = onEliminar
                ) {

                    Text("Eliminar")

                }

            }

        }

    }

}