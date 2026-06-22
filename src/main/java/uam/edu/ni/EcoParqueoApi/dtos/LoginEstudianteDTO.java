package uam.edu.ni.EcoParqueoApi.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginEstudianteDTO(
        @NotBlank @Size(max = 30) String carnet,
        @NotBlank @Size(min = 6, max = 72) String password
) {
}

