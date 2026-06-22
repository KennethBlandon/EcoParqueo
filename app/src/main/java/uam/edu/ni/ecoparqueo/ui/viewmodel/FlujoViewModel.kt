package uam.edu.ni.ecoparqueo.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch
import uam.edu.ni.ecoparqueo.data.model.RegistroResponseDTO
import uam.edu.ni.ecoparqueo.data.repository.AuthRepository
import uam.edu.ni.ecoparqueo.data.repository.FlujoRepository

class FlujoViewModel(
    private val flujoRepository: FlujoRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<FlujoUiState>(FlujoUiState.Idle)
    val uiState: StateFlow<FlujoUiState> = _uiState.asStateFlow()

    private val _ultimoRegistro = MutableStateFlow<RegistroResponseDTO?>(null)
    val ultimoRegistro: StateFlow<RegistroResponseDTO?> = _ultimoRegistro.asStateFlow()

    sealed class FlujoUiState {
        object Idle : FlujoUiState()
        object Loading : FlujoUiState()
        data class Success(val message: String = "") : FlujoUiState()
        data class Error(val message: String) : FlujoUiState()
    }

    fun registrarEntrada(placaVehiculo: String, idParqueo: Long) {
        if (placaVehiculo.isEmpty()) { _uiState.value = FlujoUiState.Error("Ingresa la placa"); return }
        viewModelScope.launch {
            _uiState.value = FlujoUiState.Loading
            val token = authRepository.getToken().firstOrNull()
            val userId = authRepository.getUserId().firstOrNull()
            if (token == null || userId == null) { _uiState.value = FlujoUiState.Error("No hay sesión activa"); return@launch }
            flujoRepository.registrarEntrada(placaVehiculo.uppercase(), idParqueo, userId.toLong(), token)
                .onSuccess { reg -> _ultimoRegistro.value = reg; _uiState.value = FlujoUiState.Success("Entrada: ${reg.placaVehiculo} en ${reg.zona}") }
                .onFailure { e -> _uiState.value = FlujoUiState.Error(e.message ?: "Error registrando entrada") }
        }
    }

    fun registrarSalida(idRegistro: Long? = null, placaVehiculo: String? = null) {
        if (idRegistro == null && placaVehiculo.isNullOrEmpty()) { _uiState.value = FlujoUiState.Error("Ingresa la placa o ID de registro"); return }
        viewModelScope.launch {
            _uiState.value = FlujoUiState.Loading
            val token = authRepository.getToken().firstOrNull()
            if (token == null) { _uiState.value = FlujoUiState.Error("No hay sesión activa"); return@launch }
            flujoRepository.registrarSalida(idRegistro, placaVehiculo?.uppercase(), token)
                .onSuccess { reg -> _ultimoRegistro.value = reg; _uiState.value = FlujoUiState.Success("Salida: ${reg.placaVehiculo} de ${reg.zona}") }
                .onFailure { e -> _uiState.value = FlujoUiState.Error(e.message ?: "Error registrando salida") }
        }
    }

    companion object {
        fun factory(flujoRepo: FlujoRepository, authRepo: AuthRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T =
                    FlujoViewModel(flujoRepo, authRepo) as T
            }
    }
}
