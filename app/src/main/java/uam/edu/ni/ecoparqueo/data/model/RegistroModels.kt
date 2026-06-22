package uam.edu.ni.ecoparqueo.data.model

data class RegistrarEntradaDTO(
    val placaVehiculo: String,
    val idParqueo: Long,
    val idSeguridad: Long
)

data class RegistrarSalidaDTO(
    val idRegistro: Long? = null,
    val placaVehiculo: String? = null
)

data class RegistroResponseDTO(
    val idRegistro: Long,
    val placaVehiculo: String,
    val idParqueo: Long,
    val zona: String,
    val idSeguridad: Long,
    val fechaEntrada: String,
    val fechaSalida: String?
)

