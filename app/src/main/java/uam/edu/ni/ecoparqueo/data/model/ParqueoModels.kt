package uam.edu.ni.ecoparqueo.data.model

data class EstadoParqueoDTO(
    val idParqueo: Long,
    val zona: String,
    val disponibles: Int,
    val lleno: Boolean
)

data class CrearParqueoDTO(
    val zona: String,
    val capacidadTotal: Int
)

data class ActualizarParqueoDTO(
    val capacidadTotal: Int
)

