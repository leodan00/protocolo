package Dominio.ValueObjects;

import Dominio.Excepciones.ReglaDeMunicipioInvalida;

public class NumeroHabitantes {
    private final int valor;

    public NumeroHabitantes(int valor) {
        if (valor < 0) {
            throw new ReglaDeMunicipioInvalida("El número de habitantes no puede ser negativo");
        }
        this.valor = valor;
    }

    public int getValor() {
         return valor; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof NumeroHabitantes)) return false;
        NumeroHabitantes otro = (NumeroHabitantes) obj;
        return this.valor == otro.valor;
    }

    @Override
    public int hashCode() { return Integer.hashCode(valor); }

    @Override
    public String toString() { return "Habitantes: " + valor; }
}

