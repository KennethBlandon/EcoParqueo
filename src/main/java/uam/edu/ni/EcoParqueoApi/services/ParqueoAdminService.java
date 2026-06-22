package uam.edu.ni.EcoParqueoApi.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uam.edu.ni.EcoParqueoApi.dtos.ActualizarParqueoDTO;
import uam.edu.ni.EcoParqueoApi.dtos.CrearParqueoDTO;
import uam.edu.ni.EcoParqueoApi.dtos.EstadoParqueoDTO;
import uam.edu.ni.EcoParqueoApi.entities.Parqueo;
import uam.edu.ni.EcoParqueoApi.exceptions.BadRequestException;
import uam.edu.ni.EcoParqueoApi.exceptions.ResourceNotFoundException;
import uam.edu.ni.EcoParqueoApi.repositories.ParqueoRepository;

@Service
public class ParqueoAdminService {

    private final ParqueoRepository parqueoRepository;

    public ParqueoAdminService(ParqueoRepository parqueoRepository) {
        this.parqueoRepository = parqueoRepository;
    }

    @Transactional
    public EstadoParqueoDTO crearParqueo(CrearParqueoDTO dto) {
        Parqueo parqueo = new Parqueo();
        parqueo.setZona(dto.zona().trim());
        parqueo.setCapacidadTotal(dto.capacidadTotal());
        parqueo.setEspaciosDisponibles(dto.capacidadTotal());
        Parqueo guardado = parqueoRepository.save(parqueo);
        return mapToEstado(guardado);
    }

    @Transactional
    public EstadoParqueoDTO actualizarCapacidad(Long idParqueo, ActualizarParqueoDTO dto) {
        Parqueo parqueo = parqueoRepository.findById(idParqueo)
                .orElseThrow(() -> new ResourceNotFoundException("Parqueo no encontrado: " + idParqueo));

        int ocupados = parqueo.getCapacidadTotal() - parqueo.getEspaciosDisponibles();
        if (dto.capacidadTotal() < ocupados) {
            throw new BadRequestException("No se puede reducir capacidad por debajo de espacios ocupados: " + ocupados);
        }

        int nuevoDisponible = parqueo.getEspaciosDisponibles() + (dto.capacidadTotal() - parqueo.getCapacidadTotal());
        parqueo.setCapacidadTotal(dto.capacidadTotal());
        parqueo.setEspaciosDisponibles(nuevoDisponible);
        Parqueo actualizado = parqueoRepository.save(parqueo);
        return mapToEstado(actualizado);
    }

    @Transactional
    public void desactivarParqueo(Long idParqueo) {
        Parqueo parqueo = parqueoRepository.findById(idParqueo)
                .orElseThrow(() -> new ResourceNotFoundException("Parqueo no encontrado: " + idParqueo));

        if (parqueo.getEspaciosDisponibles() < parqueo.getCapacidadTotal()) {
            throw new BadRequestException("No se puede desactivar parqueo con espacios ocupados");
        }

        parqueoRepository.deleteById(idParqueo);
    }

    private EstadoParqueoDTO mapToEstado(Parqueo parqueo) {
        boolean lleno = parqueo.getEspaciosDisponibles() <= 0;
        return new EstadoParqueoDTO(parqueo.getId(), parqueo.getZona(), parqueo.getEspaciosDisponibles(), lleno);
    }
}

