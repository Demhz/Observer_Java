package co.edu.udistrital.model;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * SUBJECT (Sujeto).
 * Guarda el estado y la lista de observadores.
 * Métodos del patrón: suscribir(), desuscribir() y notificar().
 */
public class Sujeto {

    private final List<Observador> observadores = new ArrayList<>();
    private Noticia estado;

    // Solo para mostrar en pantalla lo que pasa por dentro (no es parte del patrón).
    private Consumer<String> registro = mensaje -> { };

    public void setRegistro(Consumer<String> registro) {
        this.registro = registro;
    }

    private void log(String mensaje) {
        System.out.println(mensaje);
        registro.accept(mensaje);
    }

    /** Agrega un observador a la lista (encender el televisor en el Canal 6). */
    public void suscribir(Observador observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
            log("suscribir(" + observador.getNombre() + ")  -> observadores: " + observadores.size());
        }
    }

    /** Quita un observador de la lista (cambiar de canal o apagar la tele). */
    public void desuscribir(Observador observador) {
        if (observadores.remove(observador)) {
            log("desuscribir(" + observador.getNombre() + ")  -> observadores: " + observadores.size());
        }
    }

    /** Recorre la lista y llama actualizar() a cada observador. */
    public void notificar() {
        log("notificar()  -> avisando a " + observadores.size() + " observador(es)");
        // Se copia la lista por si un observador se desuscribe mientras se le avisa.
        for (Observador observador : new ArrayList<>(observadores)) {
            log("   actualizar() en " + observador.getNombre());
            observador.actualizar(estado);
        }
    }

    /** Cada cambio de estado dispara la notificación automáticamente. Nadie pregunta (no hay polling). */
    public void setEstado(Noticia nuevoEstado) {
        this.estado = nuevoEstado;
        log("setEstado(\"" + nuevoEstado.getTitular() + "\")");
        notificar();
    }

    public Noticia getEstado() {
        return estado;
    }

    public int getCantidadObservadores() {
        return observadores.size();
    }
}
