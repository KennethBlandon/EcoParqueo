package uam.edu.ni.ecoparqueo.data.model

data class LoginEstudianteDTO(
    val carnet: String,
    val password: String
)

data class SignupEstudianteDTO(
    val nombre: String,
    val carnet: String,
    val carrera: String,
    val password: String
)

data class LoginSeguridadDTO(
    val codigoEmpleado: String,
    val password: String
)

data class SignupSeguridadDTO(
    val nombre: String,
    val codigoEmpleado: String,
    val password: String
)

data class LoginAdminDTO(
    val codigoAdmin: String,
    val password: String
)

data class SignupAdminDTO(
    val nombre: String,
    val codigoAdmin: String,
    val password: String
)

