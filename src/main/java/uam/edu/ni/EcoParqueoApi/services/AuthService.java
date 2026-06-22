package uam.edu.ni.EcoParqueoApi.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uam.edu.ni.EcoParqueoApi.dtos.*;
import uam.edu.ni.EcoParqueoApi.entities.Admin;
import uam.edu.ni.EcoParqueoApi.entities.Estudiante;
import uam.edu.ni.EcoParqueoApi.entities.Rol;
import uam.edu.ni.EcoParqueoApi.entities.Seguridad;
import uam.edu.ni.EcoParqueoApi.entities.Usuario;
import uam.edu.ni.EcoParqueoApi.exceptions.BadRequestException;
import uam.edu.ni.EcoParqueoApi.repositories.AdminRepository;
import uam.edu.ni.EcoParqueoApi.repositories.EstudianteRepository;
import uam.edu.ni.EcoParqueoApi.repositories.SeguridadRepository;
import uam.edu.ni.EcoParqueoApi.repositories.UsuarioRepository;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final EstudianteRepository estudianteRepository;
    private final SeguridadRepository seguridadRepository;
    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UsuarioRepository usuarioRepository,
            EstudianteRepository estudianteRepository,
            SeguridadRepository seguridadRepository,
            AdminRepository adminRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.usuarioRepository = usuarioRepository;
        this.estudianteRepository = estudianteRepository;
        this.seguridadRepository = seguridadRepository;
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public AuthResponseDTO signupEstudiante(SignupEstudianteDTO dto) {
        String carnet = dto.carnet().trim().toUpperCase();
        if (estudianteRepository.existsByCarnetIgnoreCase(carnet)) {
            throw new BadRequestException("Ya existe un estudiante con el carnet: " + carnet);
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(dto.nombre().trim());
        usuario.setRol(Rol.ESTUDIANTE);
        usuario.setPasswordHash(passwordEncoder.encode(dto.password()));
        Usuario guardado = usuarioRepository.save(usuario);

        Estudiante estudiante = new Estudiante();
        estudiante.setCarnet(carnet);
        estudiante.setCarrera(dto.carrera().trim());
        estudiante.setUsuario(guardado);
        estudianteRepository.save(estudiante);

        String token = jwtService.generateToken(guardado);
        return new AuthResponseDTO(guardado.getId(), guardado.getRol().name(), carnet, guardado.getNombre(), "Registro exitoso", token);
    }

    @Transactional
    public AuthResponseDTO signupSeguridad(SignupSeguridadDTO dto) {
        String codigoEmpleado = dto.codigoEmpleado().trim().toUpperCase();
        if (seguridadRepository.existsByCodigoEmpleadoIgnoreCase(codigoEmpleado)) {
            throw new BadRequestException("Ya existe personal de seguridad con el codigo: " + codigoEmpleado);
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(dto.nombre().trim());
        usuario.setRol(Rol.SEGURIDAD);
        usuario.setPasswordHash(passwordEncoder.encode(dto.password()));
        Usuario guardado = usuarioRepository.save(usuario);

        Seguridad seguridad = new Seguridad();
        seguridad.setCodigoEmpleado(codigoEmpleado);
        seguridad.setUsuario(guardado);
        seguridadRepository.save(seguridad);

        String token = jwtService.generateToken(guardado);
        return new AuthResponseDTO(guardado.getId(), guardado.getRol().name(), codigoEmpleado, guardado.getNombre(), "Registro exitoso", token);
    }

    @Transactional(readOnly = true)
    public AuthResponseDTO loginEstudiante(LoginEstudianteDTO dto) {
        String carnet = dto.carnet().trim().toUpperCase();
        Estudiante estudiante = estudianteRepository.findByCarnetIgnoreCase(carnet)
                .orElseThrow(() -> new BadRequestException("Credenciales invalidas"));

        validarPassword(dto.password(), estudiante.getUsuario().getPasswordHash());
        Usuario usuario = estudiante.getUsuario();
        String token = jwtService.generateToken(usuario);
        return new AuthResponseDTO(usuario.getId(), usuario.getRol().name(), carnet, usuario.getNombre(), "Login exitoso", token);
    }

    @Transactional(readOnly = true)
    public AuthResponseDTO loginSeguridad(LoginSeguridadDTO dto) {
        String codigoEmpleado = dto.codigoEmpleado().trim().toUpperCase();
        Seguridad seguridad = seguridadRepository.findByCodigoEmpleadoIgnoreCase(codigoEmpleado)
                .orElseThrow(() -> new BadRequestException("Credenciales invalidas"));

        validarPassword(dto.password(), seguridad.getUsuario().getPasswordHash());
        Usuario usuario = seguridad.getUsuario();
        String token = jwtService.generateToken(usuario);
        return new AuthResponseDTO(usuario.getId(), usuario.getRol().name(), codigoEmpleado, usuario.getNombre(), "Login exitoso", token);
    }

    private void validarPassword(String plainPassword, String hash) {
        if (!passwordEncoder.matches(plainPassword, hash)) {
            throw new BadRequestException("Credenciales invalidas");
        }
    }

    @Transactional
    public AuthResponseDTO signupAdmin(SignupAdminDTO dto) {
        String codigoAdmin = dto.codigoAdmin().trim().toUpperCase();
        if (adminRepository.existsByCodigoAdminIgnoreCase(codigoAdmin)) {
            throw new BadRequestException("Ya existe administrador con el codigo: " + codigoAdmin);
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(dto.nombre().trim());
        usuario.setRol(Rol.ADMIN);
        usuario.setPasswordHash(passwordEncoder.encode(dto.password()));
        Usuario guardado = usuarioRepository.save(usuario);

        Admin admin = new Admin();
        admin.setCodigoAdmin(codigoAdmin);
        admin.setUsuario(guardado);
        adminRepository.save(admin);

        String token = jwtService.generateToken(guardado);
        return new AuthResponseDTO(guardado.getId(), guardado.getRol().name(), codigoAdmin, guardado.getNombre(), "Registro exitoso", token);
    }

    @Transactional(readOnly = true)
    public AuthResponseDTO loginAdmin(LoginAdminDTO dto) {
        String codigoAdmin = dto.codigoAdmin().trim().toUpperCase();
        Admin admin = adminRepository.findByCodigoAdminIgnoreCase(codigoAdmin)
                .orElseThrow(() -> new BadRequestException("Credenciales invalidas"));

        validarPassword(dto.password(), admin.getUsuario().getPasswordHash());
        Usuario usuario = admin.getUsuario();
        String token = jwtService.generateToken(usuario);
        return new AuthResponseDTO(usuario.getId(), usuario.getRol().name(), codigoAdmin, usuario.getNombre(), "Login exitoso", token);
    }
}


