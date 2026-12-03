package co.edu.udistrital.model;

import java.util.function.Consumer;

/** Observador concreto: Moe Szyslak, dueño de la taberna. */
public class Moe implements Observador {

    private final Consumer<String> salida;

    public Moe(Consumer<String> salida) {
        this.salida = salida;
    }

    @Override
    public void actualizar(Noticia noticia) {
        salida.accept(reaccion(noticia));
    }

    private String reaccion(Noticia noticia) {
        switch (noticia.getTipo()) {
            case SE_ACABO_DUFF:
                return "Sube de inmediato el precio de las últimas botellas en su taberna.";
            case NUEVO_IMPUESTO:
                return "Sonríe con malicia: aprovecha el impuesto para subir todos los precios.";
            case DONAS_GRATIS:
                return "Gruñe: nadie vendrá a la taberna... así que pone una promoción de 2x1.";
            case APAGON_PLANTA:
                return "Enciende velas y cobra entrada por \"ambiente romántico\".";
            default:
                return "Sigue limpiando la barra.";
        }
    }

    @Override
    public String getNombre() {
        return "Moe";
    }
}
