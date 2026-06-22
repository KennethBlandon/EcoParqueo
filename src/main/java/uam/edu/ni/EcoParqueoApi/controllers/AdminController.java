package uam.edu.ni.EcoParqueoApi.controllers;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uam.edu.ni.EcoParqueoApi.dtos.*;
import uam.edu.ni.EcoParqueoApi.services.AuthService;
import uam.edu.ni.EcoParqueoApi.services.ParqueoAdminService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AuthService authService;
    private final ParqueoAdminService parqueoAdminService;

    public AdminController(AuthService authService, ParqueoAdminService parqueoAdminService) {
        this.authService = authService;
        this.parqueoAdminService = parqueoAdminService;
    }

    @PostMapping("/auth/signup")
    public ResponseEntity<AuthResponseDTO> signup(@Valid @RequestBody SignupAdminDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.signupAdmin(dto));
    }

    @PostMapping("/auth/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginAdminDTO dto) {
        return ResponseEntity.ok(authService.loginAdmin(dto));
    }

    @PostMapping("/parqueos")
    public ResponseEntity<EstadoParqueoDTO> crearParqueo(@Valid @RequestBody CrearParqueoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(parqueoAdminService.crearParqueo(dto));
    }

    @PutMapping("/parqueos/{id}")
    public ResponseEntity<EstadoParqueoDTO> actualizarCapacidad(
            @PathVariable Long id,
            @Valid @RequestBody ActualizarParqueoDTO dto
    ) {
        return ResponseEntity.ok(parqueoAdminService.actualizarCapacidad(id, dto));
    }

    @DeleteMapping("/parqueos/{id}")
    public ResponseEntity<Void> desactivarParqueo(@PathVariable Long id) {
        parqueoAdminService.desactivarParqueo(id);
        return ResponseEntity.noContent().build();
    }
}



