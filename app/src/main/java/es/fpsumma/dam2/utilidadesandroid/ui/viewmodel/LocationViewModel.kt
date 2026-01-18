package es.fpsumma.dam2.utilidadesandroid.ui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import es.fpsumma.dam2.utilidadesandroid.data.location.getCurrentLatLon
import es.fpsumma.dam2.utilidadesandroid.ui.screen.LocationUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


class LocationViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(LocationUiState())
    val uiState: StateFlow<LocationUiState> = _uiState.asStateFlow()

    fun onPermissionDenied() {
        _uiState.update { it.copy(isLoading = false, message = "Permiso de ubicación denegado.") }
    }

    fun fetchLocation(context: Context) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, message = null) }
            val latLon = getCurrentLatLon(context)
            _uiState.update {
                if (latLon != null) {
                    it.copy(isLoading = false, lat = latLon.first, lon = latLon.second, message = null)
                } else {
                    it.copy(isLoading = false, message = "No se pudo obtener la ubicación.")
                }
            }
        }
    }
}