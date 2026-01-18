package es.fpsumma.dam2.utilidadesandroid.ui.screen

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import es.fpsumma.dam2.api.ui.navegation.Routes
import es.fpsumma.dam2.utilidadesandroid.ui.viewmodel.LocationViewModel

@Composable
fun MainMenuRoute(
    navController: NavController
) {

    MainMenuContent(
        onOpenGps = { navController.navigate(Routes.GPS_UBICACION) },
        onOpenCamera = { navController.navigate(Routes.CAMARA) },
        onOpenShare = { navController.navigate(Routes.SHARE) },
        onOpenMaps = { navController.navigate(Routes.GOOGLE_MAPS) },
        onPhone = { navController.navigate(Routes.PHONE) },

    )
}