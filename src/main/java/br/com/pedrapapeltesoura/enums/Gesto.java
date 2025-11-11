package br.com.pedrapapeltesoura.enums;

import java.util.Random;

public enum Gesto {
    PEDRA,
    PAPEL,
    TESOURA;

    public boolean jogada(Gesto gesto) {
        switch (this) {
            case PEDRA:
                return gesto == TESOURA;
            case PAPEL:
                return gesto == PEDRA;
            case TESOURA:
                return gesto == PAPEL;
            default:
                return false;
        }
    }

    public static Gesto jogadaComputador() {
        Gesto[] gestos = values();
        return gestos[new Random().nextInt(gestos.length)];
    }
}
