package co.edu.udistrital.model;

/**
 * El estado que guarda el Sujeto: el último boletín emitido.
 */
public class Noticia {
    private final TipoNoticia tipo;

    public Noticia(TipoNoticia tipo) {
        this.tipo = tipo;
    }

    public TipoNoticia getTipo() {
        return tipo;
    }

    public String getTitular() {
        return tipo.getTitular();
    }
}
