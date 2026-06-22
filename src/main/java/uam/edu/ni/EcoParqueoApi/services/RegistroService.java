package uam.edu.ni.EcoParqueoApi.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uam.edu.ni.EcoParqueoApi.dtos.RegistrarEntradaDTO;
import uam.edu.ni.EcoParqueoApi.dtos.RegistrarSalidaDTO;
import uam.edu.ni.EcoParqueoApi.dtos.RegistroResponseDTO;
import uam.edu.ni.EcoParqueoApi.entities.Parqueo;
import uam.edu.ni.EcoParqueoApi.entities.Registro;
import uam.edu.ni.EcoParqueoApi.entities.Seguridad;
import uam.edu.ni.EcoParqueoApi.entities.Vehiculo;
import uam.edu.ni.EcoParqueoApi.exceptions.BadRequestException;
import uam.edu.ni.EcoParqueoApi.exceptions.ParqueoLlenoException;
import uam.edu.ni.EcoParqueoApi.exceptions.ResourceNotFoundException;
import uam.edu.ni.EcoParqueoApi.factories.RegistroFactory;
import uam.edu.ni.EcoParqueoApi.repositories.ParqueoRepository;
import uam.edu.ni.EcoParqueoApi.repositories.RegistroRepository;
import uam.edu.ni.EcoParqueoApi.repositories.SeguridadRepository;
import uam.edu.ni.EcoParqueoApi.repositories.VehiculoRepository;

import java.time.LocalDateTime;

@Service
public class RegistroService {

    private final RegistroRepository registroRepository;
    private final VehiculoRepository vehiculoRepository;
    private final SeguridadRepository seguridadRepository;
    private final ParqueoRepository parqueoRepository;
    private final RegistroFactory registroFactory;

    public RegistroService(
            RegistroRepository registroRepository,
            VehiculoRepository vehiculoRepository,
            SeguridadRepository seguridadRepository,
            ParqueoRepository parqueoRepository,
            RegistroFactory registroFactory
    ) {
        this.registroRepository = registroRepository;
        this.vehiculoRepository = vehiculoRepository;
        this.seguridadRepository = seguridadRepository;
        this.parqueoRepository = parqueoRepository;
        this.registroFactory = registroFactory;
    }

    @Transactional
    public RegistroResponseDTO registrarEntrada(RegistrarEntradaDTO dto) {
        Parqueo parqueo = parqueoRepository.findByIdForUpdate(dto.idParqueo())
                .orElseThrow(() -> new ResourceNotFoundException("Parqueo no encontrado: " + dto.idParqueo()));

        if (parqueo.getEspaciosDisponibles() <= 0) {
            throw new ParqueoLlenoException("El parqueo seleccionado esta lleno");
        }

        Seguridad seguridad = seguridadRepository.findById(dto.idSeguridad())
                .orElseThrow(() -> new ResourceNotFoundException("Seguridad no encontrado: " + dto.idSeguridad()));

        Vehiculo vehiculo = vehiculoRepository.findByPlacaIgnoreCase(dto.placaVehiculo())
                .orElseGet(() -> crearVehiculoBasico(dto.placaVehiculo()));

        parqueo.setEspaciosDisponibles(parqueo.getEspaciosDisponibles() - 1);
        parqueoRepository.save(parqueo);

        Registro registro = registroFactory.crearEntrada(vehiculo, seguridad, parqueo);
        Registro guardado = registroRepository.save(registro);

        return mapToResponse(guardado);
    }

    @Transactional
    public RegistroResponseDTO registrarSalida(RegistrarSalidaDTO dto) {
        Registro registro = obtenerRegistroAbierto(dto);

        if (registro.getFechaSalida() != null) {
            throw new BadRequestException("El registro ya tiene salida");
        }

        Parqueo parqueo = parqueoRepository.findByIdForUpdate(registro.getParqueo().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Parqueo no encontrado para el registro"));

        int nuevosDisponibles = parqueo.getEspaciosDisponibles() + 1;
        if (nuevosDisponibles > parqueo.getCapacidadTotal()) {
            throw new BadRequestException("No se puede superar la capacidad total del parqueo");
        }

        parqueo.setEspaciosDisponibles(nuevosDisponibles);
        parqueoRepository.save(parqueo);

        registro.setFechaSalida(LocalDateTime.now());
        Registro actualizado = registroRepository.save(registro);

        return mapToResponse(actualizado);
    }

    private Vehiculo crearVehiculoBasico(String placa) {
        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setPlaca(placa.trim().toUpperCase());
        vehiculo.setTipo("NO_DEFINIDO");
        return vehiculoRepository.save(vehiculo);
    }

    private Registro obtenerRegistroAbierto(RegistrarSalidaDTO dto) {
        if (dto.tieneIdRegistro()) {
            return registroRepository.findByIdForUpdate(dto.idRegistro())
                    .orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + dto.idRegistro()));
        }

        if (dto.tienePlaca()) {
            return registroRepository.findFirstByVehiculoPlacaIgnoreCaseAndFechaSalidaIsNullOrderByFechaEntradaDesc(dto.placaVehiculo())
                    .orElseThrow(() -> new ResourceNotFoundException("No hay registro abierto para la placa: " + dto.placaVehiculo()));
        }

        throw new BadRequestException("Debe enviar idRegistro o placaVehiculo para registrar salida");
    }

    private RegistroResponseDTO mapToResponse(Registro registro) {
        return new RegistroResponseDTO(
                registro.getId(),
                registro.getVehiculo().getPlaca(),
                registro.getParqueo().getId(),
                registro.getParqueo().getZona(),
                registro.getSeguridad().getId(),
                registro.getFechaEntrada(),
                registro.getFechaSalida()
        );
    }
}

