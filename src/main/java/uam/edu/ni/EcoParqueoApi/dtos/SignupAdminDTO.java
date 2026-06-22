package uam.edu.ni.EcoParqueoApi.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SignupAdminDTO(
        @NotBlank @Size(max = 120) String nombre,
        @NotBlank @Size(max = 30) String codigoAdmin,
        @NotBlank @Size(min = 6, max = 72) String password
) {
}

