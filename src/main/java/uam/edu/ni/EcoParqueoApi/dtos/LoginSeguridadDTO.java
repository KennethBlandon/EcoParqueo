package uam.edu.ni.EcoParqueoApi.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginSeguridadDTO(
        @NotBlank @Size(max = 30) String codigoEmpleado,
        @NotBlank @Size(min = 6, max = 72) String password
) {
}

