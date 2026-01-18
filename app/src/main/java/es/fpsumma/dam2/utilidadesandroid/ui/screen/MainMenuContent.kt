package es.fpsumma.dam2.utilidadesandroid.ui.screen


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MainMenuContent(
    onOpenGps: () -> Unit,
    onOpenCamera: () -> Unit,
    onOpenShare: () -> Unit,
    onOpenMaps: () -> Unit,
    onPhone: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Elige una utilidad", style = MaterialTheme.typography.headlineSmall)

        Button(onClick = onOpenGps) { Text("📍 GPS (ubicación actual)") }
        Button(onClick = onOpenCamera) { Text("📷 Cámara (hacer foto)") }
        Button(onClick = onOpenMaps) { Text("Google Maps") }
        Button(onClick = onOpenShare) { Text("Compartir a través de App") }
        Button(onClick = onPhone) { Text("Llamar por teléfono") }
    }
}