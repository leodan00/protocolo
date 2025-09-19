package Dominio.Excepciones;

public class ReglaDeMunicipioInvalida extends RuntimeException {
    public ReglaDeMunicipioInvalida(String mensaje) {
        super(mensaje);
    }
}

