package Dominio.Entidades;

import Dominio.ValueObjects.NumeroHabitantes;
import Dominio.Excepciones.ReglaDeMunicipioInvalida;
import java.util.UUID;

public class Municipio {
    private final UUID id;
    private String nombre;
    private String departamento;
    private String pais;
    private NumeroHabitantes numeroHabitantes;

    public Municipio(UUID id, String nombre, String departamento, String pais, NumeroHabitantes numeroHabitantes) {
        if (id == null) throw new ReglaDeMunicipioInvalida("El id es obligatorio");
        if (nombre == null || nombre.isBlank()) throw new ReglaDeMunicipioInvalida("El nombre es obligatorio");
        this.id = id;
        this.nombre = nombre;
        this.departamento = departamento;
        this.pais = pais;
        this.numeroHabitantes = numeroHabitantes;
    }

    public void actualizarNumeroHabitantes(NumeroHabitantes nuevo) {
        if (nuevo == null) throw new ReglaDeMunicipioInvalida("El número de habitantes no puede ser nulo");
        this.numeroHabitantes = nuevo;
    }

    public void cambiarNombre(String nuevoNombre) {
        if (nuevoNombre == null || nuevoNombre.isBlank())
            throw new ReglaDeMunicipioInvalida("El nombre no puede estar vacío");
        this.nombre = nuevoNombre;
    }

    // ✅ getter correcto
    public NumeroHabitantes getNumeroHabitantes() {
        return this.numeroHabitantes;
    }

    public String getNombre() {
        return this.nombre;
    }

    public UUID getId() {
        return this.id;
    }
}
