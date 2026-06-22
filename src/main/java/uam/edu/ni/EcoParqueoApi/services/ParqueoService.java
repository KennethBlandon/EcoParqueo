package uam.edu.ni.EcoParqueoApi.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uam.edu.ni.EcoParqueoApi.dtos.EstadoParqueoDTO;
import uam.edu.ni.EcoParqueoApi.entities.Parqueo;
import uam.edu.ni.EcoParqueoApi.exceptions.BadRequestException;
import uam.edu.ni.EcoParqueoApi.exceptions.ResourceNotFoundException;
import uam.edu.ni.EcoParqueoApi.repositories.ParqueoRepository;

import java.util.List;

@Service
public class ParqueoService {

    private final ParqueoRepository parqueoRepository;

    public ParqueoService(ParqueoRepository parqueoRepository) {
        this.parqueoRepository = parqueoRepository;
    }

    @Transactional(readOnly = true)
    public boolean verificarDisponibilidad(Long idParqueo) {
        Parqueo parqueo = parqueoRepository.findById(idParqueo)
                .orElseThrow(() -> new ResourceNotFoundException("Parqueo no encontrado: " + idParqueo));
        return parqueo.getEspaciosDisponibles() > 0;
    }

    @Transactional(readOnly = true)
    public List<EstadoParqueoDTO> obtenerTodos() {
        return parqueoRepository.findAll().stream().map(this::mapToEstado).toList();
    }

    @Transactional(readOnly = true)
    public EstadoParqueoDTO obtenerEstado(Long idParqueo) {
        Parqueo parqueo = parqueoRepository.findById(idParqueo)
                .orElseThrow(() -> new ResourceNotFoundException("Parqueo no encontrado: " + idParqueo));
        return mapToEstado(parqueo);
    }

    @Transactional
    public void actualizarEspacios(Long idParqueo, int delta) {
        Parqueo parqueo = parqueoRepository.findByIdForUpdate(idParqueo)
                .orElseThrow(() -> new ResourceNotFoundException("Parqueo no encontrado: " + idParqueo));

        int nuevoValor = parqueo.getEspaciosDisponibles() + delta;
        if (nuevoValor < 0 || nuevoValor > parqueo.getCapacidadTotal()) {
            throw new BadRequestException("Actualizacion de cupos invalida para el parqueo " + idParqueo);
        }

        parqueo.setEspaciosDisponibles(nuevoValor);
        parqueoRepository.save(parqueo);
    }

    private EstadoParqueoDTO mapToEstado(Parqueo parqueo) {
        boolean lleno = parqueo.getEspaciosDisponibles() <= 0;
        return new EstadoParqueoDTO(parqueo.getId(), parqueo.getZona(), parqueo.getEspaciosDisponibles(), lleno);
    }
}

