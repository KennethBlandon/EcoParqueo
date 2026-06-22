package uam.edu.ni.EcoParqueoApi;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import uam.edu.ni.EcoParqueoApi.entities.Parqueo;
import uam.edu.ni.EcoParqueoApi.entities.Rol;
import uam.edu.ni.EcoParqueoApi.entities.Seguridad;
import uam.edu.ni.EcoParqueoApi.entities.Usuario;
import uam.edu.ni.EcoParqueoApi.repositories.*;

import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class EcoParqueoApiApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Autowired
	private ParqueoRepository parqueoRepository;

	@Autowired
	private SeguridadRepository seguridadRepository;

	@Autowired
	private UsuarioRepository usuarioRepository;

	@Autowired
	private RegistroRepository registroRepository;

	@Autowired
	private VehiculoRepository vehiculoRepository;

	@Autowired
	private EstudianteRepository estudianteRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private AdminRepository adminRepository;

	@Test
	void flujoEntradaYSalidaDebeActualizarDisponibilidad() throws Exception {
		SeedData seed = prepararDatos();
		String tokenSeguridad = obtenerTokenSeguridad("TEST-001", "seguridad123");

		Map<String, Object> entrada = Map.of(
				"placaVehiculo", "M12345",
				"idParqueo", seed.parqueoId,
				"idSeguridad", seed.seguridadId
		);

		String entradaResponse = mockMvc.perform(post("/api/flujo/entrada")
						.header("Authorization", "Bearer " + tokenSeguridad)
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(entrada)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.placaVehiculo").value("M12345"))
				.andReturn()
				.getResponse()
				.getContentAsString();

		Long idRegistro = objectMapper.readTree(entradaResponse).get("idRegistro").asLong();

		mockMvc.perform(get("/api/parqueos/{id}/estado", seed.parqueoId)
						.header("Authorization", "Bearer " + tokenSeguridad))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.disponibles").value(0))
				.andExpect(jsonPath("$.lleno").value(true));

		Map<String, Object> salida = Map.of("idRegistro", idRegistro);

		mockMvc.perform(put("/api/flujo/salida")
						.header("Authorization", "Bearer " + tokenSeguridad)
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(salida)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.fechaSalida").exists());

		mockMvc.perform(get("/api/parqueos/{id}/estado", seed.parqueoId)
						.header("Authorization", "Bearer " + tokenSeguridad))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.disponibles").value(1))
				.andExpect(jsonPath("$.lleno").value(false));
	}

	@Test
	void contextLoads() {
	}

	@Test
	void authSignupYLoginDebeFuncionarParaEstudianteYSeguridad() throws Exception {
		limpiarDatos();

		Map<String, Object> signupEstudiante = Map.of(
				"nombre", "Ana Lopez",
				"carnet", "2022-0001U",
				"carrera", "Ingenieria en Sistemas",
				"password", "clave123"
		);

		mockMvc.perform(post("/api/auth/signup/estudiantes")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(signupEstudiante)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.rol").value("ESTUDIANTE"))
				.andExpect(jsonPath("$.token").isNotEmpty());

		Map<String, Object> loginEstudiante = Map.of(
				"carnet", "2022-0001U",
				"password", "clave123"
		);

		mockMvc.perform(post("/api/auth/login/estudiantes")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(loginEstudiante)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.mensaje").value("Login exitoso"))
				.andExpect(jsonPath("$.token").isNotEmpty());

		Map<String, Object> signupSeguridad = Map.of(
				"nombre", "Carlos Ruiz",
				"codigoEmpleado", "SEC-777",
				"password", "seguro123"
		);

		mockMvc.perform(post("/api/auth/signup/seguridad")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(signupSeguridad)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.rol").value("SEGURIDAD"))
				.andExpect(jsonPath("$.token").isNotEmpty());

		Map<String, Object> loginSeguridad = Map.of(
				"codigoEmpleado", "SEC-777",
				"password", "seguro123"
		);

		mockMvc.perform(post("/api/auth/login/seguridad")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(loginSeguridad)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.mensaje").value("Login exitoso"))
				.andExpect(jsonPath("$.token").isNotEmpty());
	}

	@Test
	void estudianteNoDebePoderRegistrarEntrada() throws Exception {
		SeedData seed = prepararDatos();

		Map<String, Object> signupEstudiante = Map.of(
				"nombre", "Ana Lopez",
				"carnet", "2022-0002U",
				"carrera", "Ingenieria en Sistemas",
				"password", "clave123"
		);

		String signupResponse = mockMvc.perform(post("/api/auth/signup/estudiantes")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(signupEstudiante)))
				.andExpect(status().isCreated())
				.andReturn()
				.getResponse()
				.getContentAsString();

		String tokenEstudiante = objectMapper.readTree(signupResponse).get("token").asText();

		Map<String, Object> entrada = Map.of(
				"placaVehiculo", "M99999",
				"idParqueo", seed.parqueoId,
				"idSeguridad", seed.seguridadId
		);

		mockMvc.perform(post("/api/flujo/entrada")
						.header("Authorization", "Bearer " + tokenEstudiante)
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(entrada)))
				.andExpect(status().isForbidden());
	}

	private SeedData prepararDatos() {
		limpiarDatos();

		Usuario usuario = new Usuario();
		usuario.setNombre("Guardia Test");
		usuario.setRol(Rol.SEGURIDAD);
		usuario.setPasswordHash(passwordEncoder.encode("seguridad123"));
		Usuario usuarioGuardia = usuarioRepository.save(usuario);

		Seguridad seguridad = new Seguridad();
		seguridad.setCodigoEmpleado("TEST-001");
		seguridad.setUsuario(usuarioGuardia);
		Seguridad seguridadGuardada = seguridadRepository.save(seguridad);

		Parqueo parqueo = new Parqueo();
		parqueo.setZona("Test Zona");
		parqueo.setCapacidadTotal(1);
		parqueo.setEspaciosDisponibles(1);
		Parqueo parqueoGuardado = parqueoRepository.save(parqueo);

		return new SeedData(parqueoGuardado.getId(), seguridadGuardada.getId());
	}

	private void limpiarDatos() {
		registroRepository.deleteAll();
		vehiculoRepository.deleteAll();
		estudianteRepository.deleteAll();
		seguridadRepository.deleteAll();
		adminRepository.deleteAll();
		parqueoRepository.deleteAll();
		usuarioRepository.deleteAll();
	}

	private String obtenerTokenSeguridad(String codigoEmpleado, String password) throws Exception {
		Map<String, Object> loginSeguridad = Map.of(
				"codigoEmpleado", codigoEmpleado,
				"password", password
		);

		String loginResponse = mockMvc.perform(post("/api/auth/login/seguridad")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(loginSeguridad)))
				.andExpect(status().isOk())
				.andReturn()
				.getResponse()
				.getContentAsString();

		return objectMapper.readTree(loginResponse).get("token").asText();
	}

	private record SeedData(Long parqueoId, Long seguridadId) {
	}

}
