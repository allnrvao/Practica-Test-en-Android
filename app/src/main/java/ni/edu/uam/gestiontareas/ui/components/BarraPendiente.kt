package ni.edu.uam.gestiontareas.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun BarraPendientes(
    pendientes: Int,
    porcentaje: Float
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("contadorPendientes")
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "Pendientes: $pendientes"
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                text = "Completadas: ${"%.1f".format(porcentaje)}%"
            )

        }

    }

}