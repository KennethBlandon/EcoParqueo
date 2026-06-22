package uam.edu.ni.EcoParqueoApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import uam.edu.ni.EcoParqueoApi.entities.Estudiante;

import java.util.Optional;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

    Optional<Estudiante> findByCarnetIgnoreCase(String carnet);

    boolean existsByCarnetIgnoreCase(String carnet);
}

