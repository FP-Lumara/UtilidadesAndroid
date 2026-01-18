package es.fpsumma.dam2.utilidadesandroid.ui.screen


import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController

@Composable
fun OpenMapsRoute(navController: NavController) {
    val context = LocalContext.current

    OpenMapsContent(
        onBack = { navController.popBackStack() },
        onOpenMaps = { lat, lon, label ->
            // Abre Maps mostrando un pin y el texto del sitio
            val uri = Uri.parse("geo:$lat,$lon?q=$lat,$lon(${Uri.encode(label)})")
            val intent = Intent(Intent.ACTION_VIEW, uri).apply {
                // Opcional: fuerza Google Maps si está instalado
                setPackage("com.google.android.apps.maps")
            }

            // Si no hay Google Maps, quitamos el package y dejamos que el sistema elija
            if (intent.resolveActivity(context.packageManager) != null) {
                context.startActivity(intent)
            } else {
                val fallback = Intent(Intent.ACTION_VIEW, uri)
                context.startActivity(fallback)
            }
        }
    )
}