package uam.edu.ni.ecoparqueo.data.remote

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import uam.edu.ni.ecoparqueo.data.model.ActualizarParqueoDTO
import uam.edu.ni.ecoparqueo.data.model.AuthResponse
import uam.edu.ni.ecoparqueo.data.model.CrearParqueoDTO
import uam.edu.ni.ecoparqueo.data.model.EstadoParqueoDTO
import uam.edu.ni.ecoparqueo.data.model.LoginAdminDTO
import uam.edu.ni.ecoparqueo.data.model.LoginEstudianteDTO
import uam.edu.ni.ecoparqueo.data.model.LoginSeguridadDTO
import uam.edu.ni.ecoparqueo.data.model.RegistrarEntradaDTO
import uam.edu.ni.ecoparqueo.data.model.RegistrarSalidaDTO
import uam.edu.ni.ecoparqueo.data.model.RegistroResponseDTO
import uam.edu.ni.ecoparqueo.data.model.SignupAdminDTO
import uam.edu.ni.ecoparqueo.data.model.SignupEstudianteDTO
import uam.edu.ni.ecoparqueo.data.model.SignupSeguridadDTO

interface EcoParqueoApi {
    // Auth Endpoints - Estudiante
    @POST("api/auth/signup/estudiantes")
    suspend fun signupEstudiante(@Body request: SignupEstudianteDTO): Response<AuthResponse>

    @POST("api/auth/login/estudiantes")
    suspend fun loginEstudiante(@Body request: LoginEstudianteDTO): Response<AuthResponse>

    // Auth Endpoints - Seguridad
    @POST("api/auth/signup/seguridad")
    suspend fun signupSeguridad(@Body request: SignupSeguridadDTO): Response<AuthResponse>

    @POST("api/auth/login/seguridad")
    suspend fun loginSeguridad(@Body request: LoginSeguridadDTO): Response<AuthResponse>

    // Auth Endpoints - Admin
    @POST("api/admin/auth/signup")
    suspend fun signupAdmin(@Body request: SignupAdminDTO): Response<AuthResponse>

    @POST("api/admin/auth/login")
    suspend fun loginAdmin(@Body request: LoginAdminDTO): Response<AuthResponse>

    // Parqueo Endpoints
    @GET("api/parqueos/disponibilidad")
    suspend fun obtenerDisponibilidad(
        @Header("Authorization") token: String
    ): Response<List<EstadoParqueoDTO>>

    @GET("api/parqueos/{idParqueo}/estado")
    suspend fun obtenerEstadoParqueo(
        @Path("idParqueo") idParqueo: Long,
        @Header("Authorization") token: String
    ): Response<EstadoParqueoDTO>

    // Admin - Parqueo Management
    @POST("api/admin/parqueos")
    suspend fun crearParqueo(
        @Body request: CrearParqueoDTO,
        @Header("Authorization") token: String
    ): Response<EstadoParqueoDTO>

    @PUT("api/admin/parqueos/{id}")
    suspend fun actualizarParqueo(
        @Path("id") id: Long,
        @Body request: ActualizarParqueoDTO,
        @Header("Authorization") token: String
    ): Response<EstadoParqueoDTO>

    @DELETE("api/admin/parqueos/{id}")
    suspend fun desactivarParqueo(
        @Path("id") id: Long,
        @Header("Authorization") token: String
    ): Response<Unit>

    // Flujo Endpoints
    @POST("api/flujo/entrada")
    suspend fun registrarEntrada(
        @Body request: RegistrarEntradaDTO,
        @Header("Authorization") token: String
    ): Response<RegistroResponseDTO>

    @PUT("api/flujo/salida")
    suspend fun registrarSalida(
        @Body request: RegistrarSalidaDTO,
        @Header("Authorization") token: String
    ): Response<RegistroResponseDTO>
}

