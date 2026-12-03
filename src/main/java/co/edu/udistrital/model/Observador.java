package co.edu.udistrital.model;

/**
 * OBSERVER (interfaz).
 * Solo promete un método: actualizar(). Quien lo implemente puede ser notificado.
 * El Sujeto SOLO conoce esta interfaz, nunca las clases concretas.
 */
public interface Observador {

    /** Lo llama el Sujeto cuando su estado cambia. */
    void actualizar(Noticia noticia);

    /** Solo se usa para mostrar el nombre en la interfaz y en el registro. */
    String getNombre();
}
