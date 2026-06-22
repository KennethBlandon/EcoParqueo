package uam.edu.ni.EcoParqueoApi.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SignupEstudianteDTO(
        @NotBlank @Size(max = 120) String nombre,
        @NotBlank @Size(max = 30) String carnet,
        @NotBlank @Size(max = 120) String carrera,
        @NotBlank @Size(min = 6, max = 72) String password
) {
}

