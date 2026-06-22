package uam.edu.ni.EcoParqueoApi.controllers;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uam.edu.ni.EcoParqueoApi.dtos.RegistrarEntradaDTO;
import uam.edu.ni.EcoParqueoApi.dtos.RegistrarSalidaDTO;
import uam.edu.ni.EcoParqueoApi.dtos.RegistroResponseDTO;
import uam.edu.ni.EcoParqueoApi.services.RegistroService;

@RestController
@RequestMapping("/api/flujo")
public class FlujoController {

    private final RegistroService registroService;

    public FlujoController(RegistroService registroService) {
        this.registroService = registroService;
    }

    @PostMapping("/entrada")
    public ResponseEntity<RegistroResponseDTO> registrarEntrada(@Valid @RequestBody RegistrarEntradaDTO dto) {
        RegistroResponseDTO response = registroService.registrarEntrada(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/salida")
    public ResponseEntity<RegistroResponseDTO> registrarSalida(@Valid @RequestBody RegistrarSalidaDTO dto) {
        RegistroResponseDTO response = registroService.registrarSalida(dto);
        return ResponseEntity.ok(response);
    }
}

