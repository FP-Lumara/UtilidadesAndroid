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
import es.fpsumma.dam2.utilidadesandroid.ui.viewmodel.LocationViewModel

@Composable
fun LocationRoute(
    navController: NavController,
    viewModel: LocationViewModel = viewModel(),
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()

    val requestPermission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) viewModel.fetchLocation(context)
        else viewModel.onPermissionDenied()
    }

    LocationContent(
        uiState = uiState,
        onBack = {
            navController.popBackStack()
        },
        onGetLocationClick = {
            requestPermission.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }
    )
}