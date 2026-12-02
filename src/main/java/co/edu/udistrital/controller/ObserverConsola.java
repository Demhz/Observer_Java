package co.edu.udistrital.controller;

import co.edu.udistrital.model.Homero;
import co.edu.udistrital.model.Lisa;
import co.edu.udistrital.model.Moe;
import co.edu.udistrital.model.NedFlanders;
import co.edu.udistrital.model.Noticia;
import co.edu.udistrital.model.Noticiero;
import co.edu.udistrital.model.Observador;
import co.edu.udistrital.model.TipoNoticia;

/**
 * Versión SIN interfaz: muestra el patrón solo en la consola.
 * Útil para explicar el flujo en el video antes de mostrar la interfaz.
 */
public class ObserverConsola {
    public static void main(String[] args) {
        Noticiero canal6 = new Noticiero("Canal 6 - Kent Brockman");

        Observador homero = new Homero(r -> System.out.println("      Homero: " + r));
        Observador moe = new Moe(r -> System.out.println("      Moe: " + r));
        Observador ned = new NedFlanders(r -> System.out.println("      Ned: " + r));
        Observador lisa = new Lisa(r -> System.out.println("      Lisa: " + r));

        System.out.println("=== 1) Todos encienden el televisor (suscribir) ===");
        canal6.suscribir(homero);
        canal6.suscribir(moe);
        canal6.suscribir(ned);
        canal6.suscribir(lisa);

        System.out.println("\n=== 2) Kent emite un boletín: UN cambio de estado, 4 reacciones ===");
        canal6.emitirBoletin(new Noticia(TipoNoticia.SE_ACABO_DUFF));

        System.out.println("\n=== 3) Moe apaga la tele (desuscribir) ===");
        canal6.desuscribir(moe);

        System.out.println("\n=== 4) Nuevo boletín: Moe ya no se entera ===");
        canal6.emitirBoletin(new Noticia(TipoNoticia.DONAS_GRATIS));

        System.out.println("\n=== 5) Moe vuelve a suscribirse ===");
        canal6.suscribir(moe);
        canal6.emitirBoletin(new Noticia(TipoNoticia.APAGON_PLANTA));
    }
}
