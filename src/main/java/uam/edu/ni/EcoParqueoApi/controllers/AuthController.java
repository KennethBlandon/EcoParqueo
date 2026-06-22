package uam.edu.ni.EcoParqueoApi.controllers;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uam.edu.ni.EcoParqueoApi.dtos.*;
import uam.edu.ni.EcoParqueoApi.services.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup/estudiantes")
    public ResponseEntity<AuthResponseDTO> signupEstudiante(@Valid @RequestBody SignupEstudianteDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.signupEstudiante(dto));
    }

    @PostMapping("/signup/seguridad")
    public ResponseEntity<AuthResponseDTO> signupSeguridad(@Valid @RequestBody SignupSeguridadDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.signupSeguridad(dto));
    }

    @PostMapping("/login/estudiantes")
    public ResponseEntity<AuthResponseDTO> loginEstudiante(@Valid @RequestBody LoginEstudianteDTO dto) {
        return ResponseEntity.ok(authService.loginEstudiante(dto));
    }

    @PostMapping("/login/seguridad")
    public ResponseEntity<AuthResponseDTO> loginSeguridad(@Valid @RequestBody LoginSeguridadDTO dto) {
        return ResponseEntity.ok(authService.loginSeguridad(dto));
    }
}

