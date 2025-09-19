package Dominio.Servicios;

import Dominio.ValueObjects.NumeroHabitantes;

public class PoliticaClasificacionPorHabitantes implements PoliticaClasificacion {

    @Override
    public String clasificar(NumeroHabitantes habitantes) {
        int valor = habitantes.getValor();

        if (valor < 50000) {
            return "Municipio pequeño";
        } else if (valor <= 500000) {
            return "Municipio mediano";
        } else {
            return "Municipio grande";
        }
    }
}
