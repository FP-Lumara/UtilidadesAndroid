package es.fpsumma.dam2.utilidadesandroid.ui.screen

data class LocationUiState(
    val isLoading: Boolean = false,
    val lat: Double? = null,
    val lon: Double? = null,
    val message: String? = null
)