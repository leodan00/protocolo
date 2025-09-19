package Dominio.Eventos;

import java.time.Instant;
import java.util.UUID;

public class NumeroHabitantesActualizado {
    private final UUID idMunicipio;
    private final int valorAnterior;
    private final int valorNuevo;
    private final Instant ocurridoEn;

    public NumeroHabitantesActualizado(UUID idMunicipio, int valorAnterior, int valorNuevo) {
        this.idMunicipio = idMunicipio;
        this.valorAnterior = valorAnterior;
        this.valorNuevo = valorNuevo;
        this.ocurridoEn = Instant.now();
    }

    public UUID getIdMunicipio() { return idMunicipio; }
    public int getValorAnterior() { return valorAnterior; }
    public int getValorNuevo() { return valorNuevo; }
    public Instant getOcurridoEn() { return ocurridoEn; }
}
