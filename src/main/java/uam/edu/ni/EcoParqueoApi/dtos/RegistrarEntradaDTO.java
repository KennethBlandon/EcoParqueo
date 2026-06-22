package uam.edu.ni.EcoParqueoApi.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record RegistrarEntradaDTO(
        @NotBlank String placaVehiculo,
        @NotNull @Positive Long idParqueo,
        @NotNull @Positive Long idSeguridad
) {
}

