package co.edu.udistrital.model;

import java.util.function.Consumer;

/** Observador concreto: Ned Flanders, el vecino. */
public class NedFlanders implements Observador {

    private final Consumer<String> salida;

    public NedFlanders(Consumer<String> salida) {
        this.salida = salida;
    }

    @Override
    public void actualizar(Noticia noticia) {
        salida.accept(reaccion(noticia));
    }

    private String reaccion(Noticia noticia) {
        switch (noticia.getTipo()) {
            case SE_ACABO_DUFF:
                return "Sonríe tranquilo y sigue con su rutina porque no bebe alcohol.";
            case NUEVO_IMPUESTO:
                return "Dice \"¡Okily dokily!\" y sigue podando el jardín: no le afecta.";
            case DONAS_GRATIS:
                return "Anota la fecha: llevará donas a la iglesia para compartir con los vecinos.";
            case APAGON_PLANTA:
                return "Ofrece velas y linternas a todos los vecinos del barrio.";
            default:
                return "Sigue con su día, vecinito.";
        }
    }

    @Override
    public String getNombre() {
        return "Ned Flanders";
    }
}
