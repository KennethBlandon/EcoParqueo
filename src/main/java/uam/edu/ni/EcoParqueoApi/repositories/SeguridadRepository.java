package uam.edu.ni.EcoParqueoApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import uam.edu.ni.EcoParqueoApi.entities.Seguridad;

import java.util.Optional;

public interface SeguridadRepository extends JpaRepository<Seguridad, Long> {

	Optional<Seguridad> findByCodigoEmpleadoIgnoreCase(String codigoEmpleado);

	boolean existsByCodigoEmpleadoIgnoreCase(String codigoEmpleado);
}

