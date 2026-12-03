package co.edu.udistrital.model;

/**
 * Sujeto CONCRETO: el noticiero del Canal 6 (Kent Brockman).
 * No sabe quién lo está viendo ni qué hará cada uno con la noticia: solo emite la señal.
 */
public class Noticiero extends Sujeto {

    private final String nombre;

    public Noticiero(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    /** Kent lanza un boletín urgente: cambia el estado y, por herencia, se notifica a todos. */
    public void emitirBoletin(Noticia noticia) {
        setEstado(noticia);
    }
}
