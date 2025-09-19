package Test;
import Dominio.Entidades.Municipio;
import Dominio.ValueObjects.NumeroHabitantes;
import Dominio.Excepciones.ReglaDeMunicipioInvalida;
import java.util.UUID;

public class MunicipioTest {
    public static void main(String[] args) {
        // creación válida
        Municipio m = new Municipio(UUID.randomUUID(), "Cartagena", "Bolívar", "Colombia", new NumeroHabitantes(100));
        assert m.getNumeroHabitantes().getValor() == 100 : "Debe crear con habitantes";

        // invariante: nombre no vacío
        boolean lanzoNombre = false;
        try { new Municipio(UUID.randomUUID(), "  ", "Bolívar", "Colombia", new NumeroHabitantes(1)); }
        catch (ReglaDeMunicipioInvalida e) { lanzoNombre = true; }
        assert lanzoNombre : "Debe impedir nombre vacío";

        // actualizar habitantes (invariante delegada al VO)
        m.actualizarNumeroHabitantes(new NumeroHabitantes(150));
        assert m.getNumeroHabitantes().getValor() == 150 : "Debe actualizar habitantes";

        System.out.println("MunicipioTest OK");
    }
}
