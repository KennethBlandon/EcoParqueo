package uam.edu.ni.ecoparqueo.data.repository

import uam.edu.ni.ecoparqueo.data.model.ActualizarParqueoDTO
import uam.edu.ni.ecoparqueo.data.model.CrearParqueoDTO
import uam.edu.ni.ecoparqueo.data.model.EstadoParqueoDTO
import uam.edu.ni.ecoparqueo.data.remote.EcoParqueoApi

class ParqueoRepository(private val api: EcoParqueoApi) {
    suspend fun obtenerDisponibilidad(token: String): Result<List<EstadoParqueoDTO>> = runCatching {
        val response = api.obtenerDisponibilidad("Bearer $token")
        if (!response.isSuccessful) {
            throw Exception(response.errorBody()?.string() ?: "Error obteniendo disponibilidad")
        }
        response.body() ?: emptyList()
    }

    suspend fun obtenerEstadoParqueo(idParqueo: Long, token: String): Result<EstadoParqueoDTO> = runCatching {
        val response = api.obtenerEstadoParqueo(idParqueo, "Bearer $token")
        if (!response.isSuccessful) {
            throw Exception(response.errorBody()?.string() ?: "Error obteniendo estado del parqueo")
        }
        response.body() ?: throw Exception("Respuesta vacía")
    }

    suspend fun crearParqueo(zona: String, capacidadTotal: Int, token: String): Result<EstadoParqueoDTO> = runCatching {
        val response = api.crearParqueo(CrearParqueoDTO(zona, capacidadTotal), "Bearer $token")
        if (!response.isSuccessful) {
            throw Exception(response.errorBody()?.string() ?: "Error creando parqueo")
        }
        response.body() ?: throw Exception("Respuesta vacía")
    }

    suspend fun actualizarParqueo(idParqueo: Long, capacidadTotal: Int, token: String): Result<EstadoParqueoDTO> = runCatching {
        val response = api.actualizarParqueo(idParqueo, ActualizarParqueoDTO(capacidadTotal), "Bearer $token")
        if (!response.isSuccessful) {
            throw Exception(response.errorBody()?.string() ?: "Error actualizando parqueo")
        }
        response.body() ?: throw Exception("Respuesta vacía")
    }

    suspend fun desactivarParqueo(idParqueo: Long, token: String): Result<Unit> = runCatching {
        val response = api.desactivarParqueo(idParqueo, "Bearer $token")
        if (!response.isSuccessful) {
            throw Exception(response.errorBody()?.string() ?: "Error desactivando parqueo")
        }
    }
}

