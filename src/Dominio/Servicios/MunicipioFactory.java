package Dominio.Servicios;

import Dominio.Entidades.Municipio;
import Dominio.ValueObjects.NumeroHabitantes;
import java.util.UUID;

public class MunicipioFactory {
    public static Municipio crearMunicipio(UUID id, String nombre, String departamento, String pais, int habitantes) {
        return new Municipio(id, nombre, departamento, pais, new NumeroHabitantes(habitantes));
    }
}
