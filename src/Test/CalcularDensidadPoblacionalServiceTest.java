package Test;

import Dominio.Servicios.CalcularDensidadPoblacionalService;
import Dominio.ValueObjects.NumeroHabitantes;

public class CalcularDensidadPoblacionalServiceTest {
    public static void main(String[] args) {
        CalcularDensidadPoblacionalService s = new CalcularDensidadPoblacionalService();

        double densidad = s.calcular(new NumeroHabitantes(1000000), 600.0);
        assert Math.abs(densidad - 1666.6666) < 0.01 : "Densidad esperada ~1666.67";

        boolean lanzo = false;
        try { s.calcular(new NumeroHabitantes(10), 0.0); }
        catch (IllegalArgumentException e) { lanzo = true; }
        assert lanzo : "Debe fallar si el área no es > 0";

        System.out.println("Calcular Densidad poblaciona lService Test OK");
    }
}
