package uam.edu.ni.EcoParqueoApi.factories;

import org.springframework.stereotype.Component;
import uam.edu.ni.EcoParqueoApi.entities.Parqueo;
import uam.edu.ni.EcoParqueoApi.entities.Registro;
import uam.edu.ni.EcoParqueoApi.entities.Seguridad;
import uam.edu.ni.EcoParqueoApi.entities.Vehiculo;

import java.time.LocalDateTime;

@Component
public class RegistroEntradaFactory implements RegistroFactory {

    @Override
    public Registro crearEntrada(Vehiculo vehiculo, Seguridad seguridad, Parqueo parqueo) {
        Registro registro = new Registro();
        registro.setVehiculo(vehiculo);
        registro.setSeguridad(seguridad);
        registro.setParqueo(parqueo);
        registro.setFechaEntrada(LocalDateTime.now());
        return registro;
    }
}

