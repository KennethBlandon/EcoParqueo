package uam.edu.ni.EcoParqueoApi.dtos;

import jakarta.validation.constraints.Positive;

public record RegistrarSalidaDTO(
        @Positive Long idRegistro,
        String placaVehiculo
) {
    public boolean tieneIdRegistro() {
        return idRegistro != null;
    }

    public boolean tienePlaca() {
        return placaVehiculo != null && !placaVehiculo.isBlank();
    }
}

