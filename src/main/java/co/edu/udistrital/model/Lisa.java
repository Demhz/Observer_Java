package co.edu.udistrital.model;

import java.util.function.Consumer;

/** Observador concreto: Lisa Simpson. */
public class Lisa implements Observador {

    private final Consumer<String> salida;

    public Lisa(Consumer<String> salida) {
        this.salida = salida;
    }

    @Override
    public void actualizar(Noticia noticia) {
        salida.accept(reaccion(noticia));
    }

    private String reaccion(Noticia noticia) {
        switch (noticia.getTipo()) {
            case SE_ACABO_DUFF:
                return "Aprovecha el momento para redactar un discurso sobre salud pública.";
            case NUEVO_IMPUESTO:
                return "Prepara una carta al alcalde apoyando la medida, con estadísticas.";
            case DONAS_GRATIS:
                return "Hace un cartel advirtiendo sobre el exceso de azúcar.";
            case APAGON_PLANTA:
                return "Propone un plan de energías renovables para Springfield.";
            default:
                return "Toma notas en su cuaderno.";
        }
    }

    @Override
    public String getNombre() {
        return "Lisa";
    }
}
