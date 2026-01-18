package es.fpsumma.dam2.api.ui.navegation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import es.fpsumma.dam2.utilidadesandroid.ui.screen.CameraRoute
import es.fpsumma.dam2.utilidadesandroid.ui.screen.LocationRoute
import es.fpsumma.dam2.utilidadesandroid.ui.screen.MainMenuRoute
import es.fpsumma.dam2.utilidadesandroid.ui.screen.OpenMapsRoute
import es.fpsumma.dam2.utilidadesandroid.ui.screen.PhoneRoute
import es.fpsumma.dam2.utilidadesandroid.ui.screen.ShareRoute

@Composable
fun AppNavHost(
    navController: NavHostController,

    ) {
    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.GPS_UBICACION) { LocationRoute(navController) }
        composable(Routes.CAMARA) { CameraRoute(navController) }
        composable(Routes.HOME) { MainMenuRoute(navController) }
        composable(Routes.SHARE) { ShareRoute(navController) }
        composable(Routes.GOOGLE_MAPS) { OpenMapsRoute(navController) }
        composable(Routes.PHONE) { PhoneRoute(navController) }

    }
}