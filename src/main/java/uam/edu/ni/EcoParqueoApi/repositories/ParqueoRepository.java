package uam.edu.ni.EcoParqueoApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import uam.edu.ni.EcoParqueoApi.entities.Parqueo;

import jakarta.persistence.LockModeType;
import java.util.Optional;

public interface ParqueoRepository extends JpaRepository<Parqueo, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select p from Parqueo p where p.id = :id")
    Optional<Parqueo> findByIdForUpdate(@Param("id") Long id);
}


