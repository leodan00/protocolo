package Dominio.Servicios;

import Dominio.Entidades.Municipio;

public class MunicipioGrandeSpecification {
    public boolean esSatisfechoPor(Municipio municipio) {
        return municipio.getNumeroHabitantes(). getValor() > 500000;
    }
}
