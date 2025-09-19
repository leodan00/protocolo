package Dominio.Servicios;

import Dominio.ValueObjects.NumeroHabitantes;

public interface PoliticaClasificacion {
    String clasificar(NumeroHabitantes habitantes);
}
