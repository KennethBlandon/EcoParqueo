package uam.edu.ni.EcoParqueoApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import uam.edu.ni.EcoParqueoApi.entities.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

	boolean existsByNombreIgnoreCase(String nombre);
}

