package uam.edu.ni.ecoparqueo.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch
import uam.edu.ni.ecoparqueo.data.model.EstadoParqueoDTO
import uam.edu.ni.ecoparqueo.data.repository.AuthRepository
import uam.edu.ni.ecoparqueo.data.repository.ParqueoRepository

class ParqueoViewModel(
    private val parqueoRepository: ParqueoRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<ParqueoUiState>(ParqueoUiState.Idle)
    val uiState: StateFlow<ParqueoUiState> = _uiState.asStateFlow()

    private val _parqueosList = MutableStateFlow<List<EstadoParqueoDTO>>(emptyList())
    val parqueosList: StateFlow<List<EstadoParqueoDTO>> = _parqueosList.asStateFlow()

    sealed class ParqueoUiState {
        object Idle : ParqueoUiState()
        object Loading : ParqueoUiState()
        data class Success(val message: String = "") : ParqueoUiState()
        data class Error(val message: String) : ParqueoUiState()
    }

    fun obtenerDisponibilidad() {
        viewModelScope.launch {
            _uiState.value = ParqueoUiState.Loading
            val token = authRepository.getToken().firstOrNull()
            if (token == null) { _uiState.value = ParqueoUiState.Error("No hay sesión activa"); return@launch }
            parqueoRepository.obtenerDisponibilidad(token)
                .onSuccess { parqueos -> _parqueosList.value = parqueos; _uiState.value = ParqueoUiState.Success() }
                .onFailure { e -> _uiState.value = ParqueoUiState.Error(e.message ?: "Error obteniendo disponibilidad") }
        }
    }

    fun crearParqueo(zona: String, capacidadTotal: String) {
        if (zona.isEmpty() || capacidadTotal.isEmpty()) { _uiState.value = ParqueoUiState.Error("Completa todos los campos"); return }
        viewModelScope.launch {
            _uiState.value = ParqueoUiState.Loading
            val token = authRepository.getToken().firstOrNull()
            if (token == null) { _uiState.value = ParqueoUiState.Error("No hay sesión activa"); return@launch }
            try {
                parqueoRepository.crearParqueo(zona, capacidadTotal.toInt(), token)
                    .onSuccess { _uiState.value = ParqueoUiState.Success("Parqueo creado"); obtenerDisponibilidad() }
                    .onFailure { e -> _uiState.value = ParqueoUiState.Error(e.message ?: "Error creando parqueo") }
            } catch (e: NumberFormatException) {
                _uiState.value = ParqueoUiState.Error("La capacidad debe ser un número")
            }
        }
    }

    companion object {
        fun factory(parqueoRepo: ParqueoRepository, authRepo: AuthRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T =
                    ParqueoViewModel(parqueoRepo, authRepo) as T
            }
    }
}
