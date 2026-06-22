package uam.edu.ni.EcoParqueoApi.dtos;

public record EstadoParqueoDTO(
        Long idParqueo,
        String zona,
        Integer disponibles,
        boolean lleno
) {
}

