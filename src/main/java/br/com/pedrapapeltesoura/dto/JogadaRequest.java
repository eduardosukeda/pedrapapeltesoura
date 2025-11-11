package br.com.pedrapapeltesoura.dto;

import br.com.pedrapapeltesoura.enums.Gesto;
import jakarta.annotation.Nonnull;

public class JogadaRequest {

    @Nonnull
    private Gesto gesto;

    public JogadaRequest(@Nonnull Gesto gesto) {
        this.gesto = gesto;
    }

    @Nonnull
    public Gesto getGesto() {
        return gesto;
    }

    public void setGesto(@Nonnull Gesto gesto) {
        this.gesto = gesto;
    }
}
