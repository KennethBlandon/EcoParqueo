package uam.edu.ni.EcoParqueoApi.dtos;

import jakarta.validation.constraints.Positive;

public record ActualizarParqueoDTO(
        @Positive Integer capacidadTotal
) {
}

