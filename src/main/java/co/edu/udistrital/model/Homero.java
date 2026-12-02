package co.edu.udistrital.model;

import java.util.function.Consumer;

/** Observador concreto: Homero Simpson. */
public class Homero implements Observador {

    private final Consumer<String> salida;

    public Homero(Consumer<String> salida) {
        this.salida = salida;
    }

    @Override
    public void actualizar(Noticia noticia) {
        salida.accept(reaccion(noticia));
    }

    private String reaccion(Noticia noticia) {
        switch (noticia.getTipo()) {
            case SE_ACABO_DUFF:
                return "Entra en pánico y sale corriendo hacia el Kwik-E-Mart.";
            case NUEVO_IMPUESTO:
                return "Grita \"¡Duff-pocalipsis!\" y empieza a esconder cervezas debajo del sofá.";
            case DONAS_GRATIS:
                return "Babea, suelta un \"mmm... donas\" y sale disparado hacia el centro.";
            case APAGON_PLANTA:
                return "Dice \"¡Doh!\": es SU planta. Se rasca la panza y espera que alguien lo arregle.";
            default:
                return "No entiende la noticia.";
        }
    }

    @Override
    public String getNombre() {
        return "Homero";
    }
}
