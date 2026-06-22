package uam.edu.ni.EcoParqueoApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import uam.edu.ni.EcoParqueoApi.entities.Admin;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Long> {

    Optional<Admin> findByCodigoAdminIgnoreCase(String codigoAdmin);

    boolean existsByCodigoAdminIgnoreCase(String codigoAdmin);
}

