package uam.edu.ni.EcoParqueoApi.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import uam.edu.ni.EcoParqueoApi.entities.Admin;
import uam.edu.ni.EcoParqueoApi.entities.Parqueo;
import uam.edu.ni.EcoParqueoApi.entities.Rol;
import uam.edu.ni.EcoParqueoApi.entities.Seguridad;
import uam.edu.ni.EcoParqueoApi.entities.Usuario;
import uam.edu.ni.EcoParqueoApi.repositories.AdminRepository;
import uam.edu.ni.EcoParqueoApi.repositories.ParqueoRepository;
import uam.edu.ni.EcoParqueoApi.repositories.SeguridadRepository;
import uam.edu.ni.EcoParqueoApi.repositories.UsuarioRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedData(
            ParqueoRepository parqueoRepository,
            UsuarioRepository usuarioRepository,
            SeguridadRepository seguridadRepository,
            AdminRepository adminRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            if (parqueoRepository.count() == 0) {
                Parqueo p1 = new Parqueo();
                p1.setZona("Zona A");
                p1.setCapacidadTotal(25);
                p1.setEspaciosDisponibles(25);
                parqueoRepository.save(p1);

                Parqueo p2 = new Parqueo();
                p2.setZona("Zona B");
                p2.setCapacidadTotal(15);
                p2.setEspaciosDisponibles(15);
                parqueoRepository.save(p2);
            }

            if (seguridadRepository.count() == 0) {
                Usuario usuario = new Usuario();
                usuario.setNombre("Guardia Demo");
                usuario.setRol(Rol.SEGURIDAD);
                usuario.setPasswordHash(passwordEncoder.encode("seguridad123"));
                Usuario guardia = usuarioRepository.save(usuario);

                Seguridad seguridad = new Seguridad();
                seguridad.setCodigoEmpleado("SEC-001");
                seguridad.setUsuario(guardia);
                seguridadRepository.save(seguridad);
            }

            if (adminRepository.count() == 0) {
                Usuario usuario = new Usuario();
                usuario.setNombre("Admin Demo");
                usuario.setRol(Rol.ADMIN);
                usuario.setPasswordHash(passwordEncoder.encode("admin123"));
                Usuario admin = usuarioRepository.save(usuario);

                Admin adminObj = new Admin();
                adminObj.setCodigoAdmin("ADMIN-001");
                adminObj.setUsuario(admin);
                adminRepository.save(adminObj);
            }
        };
    }
}

