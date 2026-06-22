package uam.edu.ni.ecoparqueo.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import uam.edu.ni.ecoparqueo.data.repository.AuthRepository

class AuthViewModel(private val authRepository: AuthRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    sealed class AuthUiState {
        object Idle : AuthUiState()
        object Loading : AuthUiState()
        data class Success(val userId: String, val rol: String, val nombre: String) : AuthUiState()
        data class Error(val message: String) : AuthUiState()
    }

    fun loginEstudiante(carnet: String, password: String) {
        if (carnet.isEmpty() || password.isEmpty()) { _uiState.value = AuthUiState.Error("Completa todos los campos"); return }
        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            authRepository.loginEstudiante(carnet, password)
                .onSuccess { auth -> _uiState.value = AuthUiState.Success(auth.usuarioId.toString(), auth.rol, auth.nombre) }
                .onFailure { e -> _uiState.value = AuthUiState.Error(e.message ?: "Error en login") }
        }
    }

    fun signupEstudiante(nombre: String, carnet: String, carrera: String, password: String) {
        if (nombre.isEmpty() || carnet.isEmpty() || carrera.isEmpty() || password.isEmpty()) { _uiState.value = AuthUiState.Error("Completa todos los campos"); return }
        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            authRepository.signupEstudiante(nombre, carnet, carrera, password)
                .onSuccess { auth -> _uiState.value = AuthUiState.Success(auth.usuarioId.toString(), auth.rol, auth.nombre) }
                .onFailure { e -> _uiState.value = AuthUiState.Error(e.message ?: "Error en registro") }
        }
    }

    fun loginSeguridad(codigoEmpleado: String, password: String) {
        if (codigoEmpleado.isEmpty() || password.isEmpty()) { _uiState.value = AuthUiState.Error("Completa todos los campos"); return }
        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            authRepository.loginSeguridad(codigoEmpleado, password)
                .onSuccess { auth -> _uiState.value = AuthUiState.Success(auth.usuarioId.toString(), auth.rol, auth.nombre) }
                .onFailure { e -> _uiState.value = AuthUiState.Error(e.message ?: "Error en login") }
        }
    }

    fun signupSeguridad(nombre: String, codigoEmpleado: String, password: String) {
        if (nombre.isEmpty() || codigoEmpleado.isEmpty() || password.isEmpty()) { _uiState.value = AuthUiState.Error("Completa todos los campos"); return }
        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            authRepository.signupSeguridad(nombre, codigoEmpleado, password)
                .onSuccess { auth -> _uiState.value = AuthUiState.Success(auth.usuarioId.toString(), auth.rol, auth.nombre) }
                .onFailure { e -> _uiState.value = AuthUiState.Error(e.message ?: "Error en registro") }
        }
    }

    fun loginAdmin(codigoAdmin: String, password: String) {
        if (codigoAdmin.isEmpty() || password.isEmpty()) { _uiState.value = AuthUiState.Error("Completa todos los campos"); return }
        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            authRepository.loginAdmin(codigoAdmin, password)
                .onSuccess { auth -> _uiState.value = AuthUiState.Success(auth.usuarioId.toString(), auth.rol, auth.nombre) }
                .onFailure { e -> _uiState.value = AuthUiState.Error(e.message ?: "Error en login") }
        }
    }

    fun signupAdmin(nombre: String, codigoAdmin: String, password: String) {
        if (nombre.isEmpty() || codigoAdmin.isEmpty() || password.isEmpty()) { _uiState.value = AuthUiState.Error("Completa todos los campos"); return }
        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            authRepository.signupAdmin(nombre, codigoAdmin, password)
                .onSuccess { auth -> _uiState.value = AuthUiState.Success(auth.usuarioId.toString(), auth.rol, auth.nombre) }
                .onFailure { e -> _uiState.value = AuthUiState.Error(e.message ?: "Error en registro") }
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
            _uiState.value = AuthUiState.Idle
        }
    }

    companion object {
        fun factory(repo: AuthRepository): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T = AuthViewModel(repo) as T
        }
    }
}
