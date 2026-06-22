package uam.edu.ni.EcoParqueoApi.dtos;

public record AuthResponseDTO(
        Long usuarioId,
        String rol,
        String identificador,
        String nombre,
        String mensaje,
        String token
) {
}


