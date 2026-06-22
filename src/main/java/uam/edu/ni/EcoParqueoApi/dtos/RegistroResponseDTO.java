package uam.edu.ni.EcoParqueoApi.dtos;

import java.time.LocalDateTime;

public record RegistroResponseDTO(
        Long idRegistro,
        String placaVehiculo,
        Long idParqueo,
        String zona,
        Long idSeguridad,
        LocalDateTime fechaEntrada,
        LocalDateTime fechaSalida
) {
}

