package uam.edu.ni.ecoparqueo.data.repository

import uam.edu.ni.ecoparqueo.data.local.SessionManager
import uam.edu.ni.ecoparqueo.data.model.AuthResponse
import uam.edu.ni.ecoparqueo.data.model.LoginAdminDTO
import uam.edu.ni.ecoparqueo.data.model.LoginEstudianteDTO
import uam.edu.ni.ecoparqueo.data.model.LoginSeguridadDTO
import uam.edu.ni.ecoparqueo.data.model.SignupAdminDTO
import uam.edu.ni.ecoparqueo.data.model.SignupEstudianteDTO
import uam.edu.ni.ecoparqueo.data.model.SignupSeguridadDTO
import uam.edu.ni.ecoparqueo.data.remote.EcoParqueoApi

class AuthRepository(
    private val api: EcoParqueoApi,
    private val sessionManager: SessionManager
) {
    suspend fun loginEstudiante(carnet: String, password: String): Result<AuthResponse> = runCatching {
        val response = api.loginEstudiante(LoginEstudianteDTO(carnet, password))
        if (!response.isSuccessful) {
            throw Exception(response.errorBody()?.string() ?: "Error en login")
        }
        response.body()?.also { auth ->
            sessionManager.saveSession(auth.token, auth.usuarioId.toString(), auth.rol, auth.nombre, auth.identificador)
        } ?: throw Exception("Respuesta vacía")
    }

    suspend fun signupEstudiante(nombre: String, carnet: String, carrera: String, password: String): Result<AuthResponse> = runCatching {
        val response = api.signupEstudiante(SignupEstudianteDTO(nombre, carnet, carrera, password))
        if (!response.isSuccessful) {
            throw Exception(response.errorBody()?.string() ?: "Error en registro")
        }
        response.body()?.also { auth ->
            sessionManager.saveSession(auth.token, auth.usuarioId.toString(), auth.rol, auth.nombre, auth.identificador)
        } ?: throw Exception("Respuesta vacía")
    }

    suspend fun loginSeguridad(codigoEmpleado: String, password: String): Result<AuthResponse> = runCatching {
        val response = api.loginSeguridad(LoginSeguridadDTO(codigoEmpleado, password))
        if (!response.isSuccessful) {
            throw Exception(response.errorBody()?.string() ?: "Error en login")
        }
        response.body()?.also { auth ->
            sessionManager.saveSession(auth.token, auth.usuarioId.toString(), auth.rol, auth.nombre, auth.identificador)
        } ?: throw Exception("Respuesta vacía")
    }

    suspend fun signupSeguridad(nombre: String, codigoEmpleado: String, password: String): Result<AuthResponse> = runCatching {
        val response = api.signupSeguridad(SignupSeguridadDTO(nombre, codigoEmpleado, password))
        if (!response.isSuccessful) {
            throw Exception(response.errorBody()?.string() ?: "Error en registro")
        }
        response.body()?.also { auth ->
            sessionManager.saveSession(auth.token, auth.usuarioId.toString(), auth.rol, auth.nombre, auth.identificador)
        } ?: throw Exception("Respuesta vacía")
    }

    suspend fun loginAdmin(codigoAdmin: String, password: String): Result<AuthResponse> = runCatching {
        val response = api.loginAdmin(LoginAdminDTO(codigoAdmin, password))
        if (!response.isSuccessful) {
            throw Exception(response.errorBody()?.string() ?: "Error en login")
        }
        response.body()?.also { auth ->
            sessionManager.saveSession(auth.token, auth.usuarioId.toString(), auth.rol, auth.nombre, auth.identificador)
        } ?: throw Exception("Respuesta vacía")
    }

    suspend fun signupAdmin(nombre: String, codigoAdmin: String, password: String): Result<AuthResponse> = runCatching {
        val response = api.signupAdmin(SignupAdminDTO(nombre, codigoAdmin, password))
        if (!response.isSuccessful) {
            throw Exception(response.errorBody()?.string() ?: "Error en registro")
        }
        response.body()?.also { auth ->
            sessionManager.saveSession(auth.token, auth.usuarioId.toString(), auth.rol, auth.nombre, auth.identificador)
        } ?: throw Exception("Respuesta vacía")
    }

    suspend fun logout() {
        sessionManager.clearSession()
    }

    fun getToken() = sessionManager.getToken()
    fun getUserRole() = sessionManager.getUserRole()
    fun getUserId() = sessionManager.getUserId()
    fun getUserName() = sessionManager.getUserName()
}

