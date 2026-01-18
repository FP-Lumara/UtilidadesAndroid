package es.fpsumma.dam2.utilidadesandroid.ui.screen

import android.Manifest
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import es.fpsumma.dam2.utilidadesandroid.data.camera.createImageUri

@Composable
fun CameraRoute(navController: NavController) {
    val context = LocalContext.current

    // Uri "pendiente" (para que la cámara escriba aquí)
    val pendingUriState = remember { mutableStateOf<Uri?>(null) }
    // Uri "confirmada" (para previsualizar)
    val photoUriState = remember { mutableStateOf<Uri?>(null) }

    val messageState = remember { mutableStateOf<String?>(null) }

    val takePicture = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { ok ->
        if (ok) {
            // ✅ ahora el archivo ya tiene contenido, ya se puede previsualizar
            photoUriState.value = pendingUriState.value
            messageState.value = null
        } else {
            messageState.value = "No se hizo la foto."
        }
    }

    val requestCameraPermission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            val uri = createImageUri(context)
            pendingUriState.value = uri
            takePicture.launch(uri)
        } else {
            messageState.value = "Permiso de cámara denegado."
        }
    }

    CameraContent(
        photoUri = photoUriState.value,
        message = messageState.value,
        onBack = { navController.popBackStack() },
        onTakePhotoClick = { requestCameraPermission.launch(Manifest.permission.CAMERA) }
    )
}