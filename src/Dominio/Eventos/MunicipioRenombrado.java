package Dominio.Eventos;

import java.time.Instant;
import java.util.UUID;

public class MunicipioRenombrado {
    private final UUID idMunicipio;
    private final String nombreAnterior;
    private final String nombreNuevo;
    private final Instant ocurridoEn;

    public MunicipioRenombrado(UUID idMunicipio, String nombreAnterior, String nombreNuevo) {
        this.idMunicipio = idMunicipio;
        this.nombreAnterior = nombreAnterior;
        this.nombreNuevo = nombreNuevo;
        this.ocurridoEn = Instant.now();
    }

    public UUID getIdMunicipio() { return idMunicipio; }
    public String getNombreAnterior() { return nombreAnterior; }
    public String getNombreNuevo() { return nombreNuevo; }
    public Instant getOcurridoEn() { return ocurridoEn; }
}
