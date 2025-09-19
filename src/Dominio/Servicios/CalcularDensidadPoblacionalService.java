package Dominio.Servicios;

import Dominio.ValueObjects.NumeroHabitantes;

public class CalcularDensidadPoblacionalService {

    // Método que calcula la densidad poblacional
    public double calcular(NumeroHabitantes habitantes, double area) {
        if (area <= 0) {
            throw new IllegalArgumentException("El área debe ser mayor a cero");
        }
        return (double) habitantes.getValor() / area;
    }
}
