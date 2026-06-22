package uam.edu.ni.EcoParqueoApi.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uam.edu.ni.EcoParqueoApi.dtos.EstadoParqueoDTO;
import uam.edu.ni.EcoParqueoApi.services.ParqueoService;

import java.util.List;

@RestController
@RequestMapping("/api/parqueos")
public class ParqueoController {

    private final ParqueoService parqueoService;

    public ParqueoController(ParqueoService parqueoService) {
        this.parqueoService = parqueoService;
    }

    @GetMapping("/disponibilidad")
    public ResponseEntity<List<EstadoParqueoDTO>> obtenerDisponibilidad() {
        return ResponseEntity.ok(parqueoService.obtenerTodos());
    }

    @GetMapping("/{idParqueo}/estado")
    public ResponseEntity<EstadoParqueoDTO> obtenerEstado(@PathVariable Long idParqueo) {
        return ResponseEntity.ok(parqueoService.obtenerEstado(idParqueo));
    }
}

