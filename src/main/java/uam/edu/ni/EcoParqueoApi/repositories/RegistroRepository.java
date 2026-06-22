package uam.edu.ni.EcoParqueoApi.repositories;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import uam.edu.ni.EcoParqueoApi.entities.Registro;

import java.util.Optional;

public interface RegistroRepository extends JpaRepository<Registro, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select r from Registro r where r.id = :id")
    Optional<Registro> findByIdForUpdate(@Param("id") Long id);

    Optional<Registro> findFirstByVehiculoPlacaIgnoreCaseAndFechaSalidaIsNullOrderByFechaEntradaDesc(String placa);
}


