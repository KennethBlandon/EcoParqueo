package uam.edu.ni.EcoParqueoApi.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record CrearParqueoDTO(
        @NotBlank String zona,
        @Positive Integer capacidadTotal
) {
}

