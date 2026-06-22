package uam.edu.ni.EcoParqueoApi.factories;

import uam.edu.ni.EcoParqueoApi.entities.Parqueo;
import uam.edu.ni.EcoParqueoApi.entities.Registro;
import uam.edu.ni.EcoParqueoApi.entities.Seguridad;
import uam.edu.ni.EcoParqueoApi.entities.Vehiculo;

public interface RegistroFactory {

    Registro crearEntrada(Vehiculo vehiculo, Seguridad seguridad, Parqueo parqueo);
}

