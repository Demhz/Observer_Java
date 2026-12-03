package co.edu.udistrital.view;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Paleta, tipografía y utilidades compartidas para dar el look "Los Simpsons" a toda la vista.
 */
public final class EstiloSimpson {

    public static final Color AMARILLO = new Color(0xFED90F);        // piel de los Simpson
    public static final Color AMARILLO_CLARO = new Color(0xFFF59D);
    public static final Color ROJO = new Color(0xD32F2F);
    public static final Color CIELO_ARRIBA = new Color(0x3FA9F5);
    public static final Color CIELO_ABAJO = new Color(0xBDE6FB);

    private static final Map<String, Image> CACHE_IMAGENES = new HashMap<>();
    private static String familiaFuente;

    private EstiloSimpson() {
    }

    /** Fuente tipo cómic: usa Comic Sans si el sistema la tiene; si no, SansSerif. */
    public static Font fuente(int estilo, int tamano) {
        if (familiaFuente == null) {
            Set<String> disponibles = new HashSet<>(Arrays.asList(
                    GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames()));
            familiaFuente = Font.SANS_SERIF;
            for (String candidata : new String[]{"Comic Sans MS", "Chalkboard SE", "Comic Neue", "Segoe Print"}) {
                if (disponibles.contains(candidata)) {
                    familiaFuente = candidata;
                    break;
                }
            }
        }
        return new Font(familiaFuente, estilo, tamano);
    }

    /**
     * Busca /imagenes/{clave}.png en el classpath (src/main/resources/imagenes).
     * Devuelve null si no existe; en ese caso el avatar se dibuja con Java2D.
     */
    public static Image cargarImagen(String clave) {
        if (!CACHE_IMAGENES.containsKey(clave)) {
            Image imagen = null;
            URL url = EstiloSimpson.class.getResource("/imagenes/" + clave + ".png");
            if (url != null) {
                try {
                    imagen = ImageIO.read(url);
                } catch (IOException e) {
                    imagen = null;
                }
            }
            CACHE_IMAGENES.put(clave, imagen);
        }
        return CACHE_IMAGENES.get(clave);
    }

    /** Mezcla el color con blanco (factor 0..1). */
    public static Color aclarar(Color c, double factor) {
        int r = (int) (c.getRed() + (255 - c.getRed()) * factor);
        int g = (int) (c.getGreen() + (255 - c.getGreen()) * factor);
        int b = (int) (c.getBlue() + (255 - c.getBlue()) * factor);
        return new Color(r, g, b);
    }
}
