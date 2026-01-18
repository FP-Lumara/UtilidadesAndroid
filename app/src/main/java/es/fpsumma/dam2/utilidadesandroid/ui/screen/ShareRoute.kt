package es.fpsumma.dam2.utilidadesandroid.ui.screen


import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController

@Composable
fun ShareRoute(navController: NavController) {
    val context = LocalContext.current

    ShareContent(
        onBack = { navController.popBackStack() },
        onShareText = { subject,text ->
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, subject)
                putExtra(Intent.EXTRA_TEXT, "${subject}\n\n${text}")
            }
            context.startActivity(Intent.createChooser(intent, "Compartir con…"))
        }
    )
}