package uam.edu.ni.ecoparqueo.data.model

data class AuthResponse(
    val usuarioId: Long,
    val rol: String,
    val identificador: String,
    val nombre: String,
    val mensaje: String,
    val token: String
)

