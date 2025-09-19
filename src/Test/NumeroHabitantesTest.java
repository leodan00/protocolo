package Test;

import Dominio.ValueObjects.NumeroHabitantes;
import Dominio.Excepciones.ReglaDeMunicipioInvalida;

public class NumeroHabitantesTest {
    public static void main(String[] args) {
        // crea válido
        NumeroHabitantes a = new NumeroHabitantes(1000);
        assert a.getValor() == 1000 : "Debe guardar el valor";

        // igualdad por valor
        NumeroHabitantes b = new NumeroHabitantes(1000);
        assert a.equals(b) : "Dos VO con el mismo valor deben ser iguales";

        // no acepta negativos
        boolean lanzo = false;
        try { new NumeroHabitantes(-1); }
        catch (ReglaDeMunicipioInvalida e) { lanzo = true; }
        assert lanzo : "Debe lanzar excepción para negativos";

        System.out.println("Numero de Habitantes Test OKey");
    }
}
