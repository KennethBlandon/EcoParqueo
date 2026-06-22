package uam.edu.ni.ecoparqueo.data.repository

import uam.edu.ni.ecoparqueo.data.model.RegistrarEntradaDTO
import uam.edu.ni.ecoparqueo.data.model.RegistrarSalidaDTO
import uam.edu.ni.ecoparqueo.data.model.RegistroResponseDTO
import uam.edu.ni.ecoparqueo.data.remote.EcoParqueoApi

class FlujoRepository(private val api: EcoParqueoApi) {
    suspend fun registrarEntrada(
        placaVehiculo: String,
        idParqueo: Long,
        idSeguridad: Long,
        token: String
    ): Result<RegistroResponseDTO> = runCatching {
        val response = api.registrarEntrada(
            RegistrarEntradaDTO(placaVehiculo, idParqueo, idSeguridad),
            "Bearer $token"
        )
        if (!response.isSuccessful) {
            throw Exception(response.errorBody()?.string() ?: "Error registrando entrada")
        }
        response.body() ?: throw Exception("Respuesta vacía")
    }

    suspend fun registrarSalida(
        idRegistro: Long? = null,
        placaVehiculo: String? = null,
        token: String
    ): Result<RegistroResponseDTO> = runCatching {
        val response = api.registrarSalida(
            RegistrarSalidaDTO(idRegistro, placaVehiculo),
            "Bearer $token"
        )
        if (!response.isSuccessful) {
            throw Exception(response.errorBody()?.string() ?: "Error registrando salida")
        }
        response.body() ?: throw Exception("Respuesta vacía")
    }
}

