package es.fpsumma.dam2.utilidadesandroid.ui.screen


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OpenMapsContent(
    onBack: () -> Unit,
    onOpenMaps: (Double, Double, String) -> Unit
) {
    val latState = remember { mutableStateOf("40.4168") }
    val lonState = remember { mutableStateOf("-3.7038") }
    val labelState = remember { mutableStateOf("Madrid") }
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("GPS")
                },
                navigationIcon = {

                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }

                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Abrir Google Maps", style = MaterialTheme.typography.headlineSmall)

            OutlinedTextField(
                value = latState.value,
                onValueChange = { latState.value = it },
                label = { Text("Latitud") }
            )
            OutlinedTextField(
                value = lonState.value,
                onValueChange = { lonState.value = it },
                label = { Text("Longitud") }
            )
            OutlinedTextField(
                value = labelState.value,
                onValueChange = { labelState.value = it },
                label = { Text("Etiqueta") }
            )

            Button(onClick = {
                val lat = latState.value.toDoubleOrNull()
                val lon = lonState.value.toDoubleOrNull()
                if (lat != null && lon != null) {
                    onOpenMaps(lat, lon, labelState.value)
                }
            }) {
                Text("Abrir en Google Maps")
            }

            Text("Cuando cierres Maps (atrás), volverás a esta app.")

        }
    }
}