package es.fpsumma.dam2.utilidadesandroid.ui.screen

import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController

@Composable
fun PhoneRoute(navController: NavController) {
    val context = LocalContext.current

    PhoneContent(
        onBack = { navController.popBackStack() },
        onDial = { telefono ->
            val phone = telefono.trim()
            if (phone.isNotEmpty()) {
                val uri = Uri.parse("tel:$phone")
                val intent = Intent(Intent.ACTION_DIAL, uri)
                context.startActivity(intent)
            }
        }
    )
}