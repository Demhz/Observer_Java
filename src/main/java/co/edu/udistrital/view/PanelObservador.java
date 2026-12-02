package co.edu.udistrital.view;

import co.edu.udistrital.model.Noticiero;
import co.edu.udistrital.model.Observador;

import javax.swing.BorderFactory;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.Timer;
import javax.swing.border.TitledBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Tarjeta visual de un observador: casilla para suscribirse / desuscribirse
 * y un área donde aparece cómo reacciona a cada boletín.
 */
public class PanelObservador extends JPanel {

    private static final Color COLOR_FLASH = new Color(0xFFF59D);
    private static final Color COLOR_ACTIVO = new Color(0x2E7D32);
    private static final Color COLOR_INACTIVO = new Color(0x757575);

    private final Noticiero sujeto;
    private final Observador observador;
    private final Color colorPersonaje;
    private final JCheckBox chkSuscrito = new JCheckBox("Suscrito (TV encendida)", true);
    private final JLabel lblEstado = new JLabel();
    private final JTextArea reacciones = new JTextArea();
    private final Timer temporizadorFlash;
    private final TitledBorder borde;

    /**
     * @param fabrica crea el observador concreto recibiendo el "canal de salida" donde escribe su reacción
     *                (ej.: Homero::new). Así la clase Homero no depende de Swing.
     */
    public PanelObservador(Noticiero sujeto,
                           String titulo,
                           Color colorPersonaje,
                           Function<Consumer<String>, Observador> fabrica,
                           Runnable alCambiarSuscripcion) {
        this.sujeto = sujeto;
        this.colorPersonaje = colorPersonaje;
        this.observador = fabrica.apply(this::mostrarReaccion);

        setLayout(new BorderLayout(6, 6));
        borde = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(colorPersonaje, 3), titulo);
        borde.setTitleFont(new Font("SansSerif", Font.BOLD, 18));
        setBorder(BorderFactory.createCompoundBorder(borde, BorderFactory.createEmptyBorder(6, 8, 8, 8)));

        // Parte superior: casilla de suscripción + estado
        JPanel arriba = new JPanel(new BorderLayout());
        chkSuscrito.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblEstado.setFont(new Font("SansSerif", Font.ITALIC, 13));
        arriba.add(chkSuscrito, BorderLayout.NORTH);
        arriba.add(lblEstado, BorderLayout.SOUTH);
        add(arriba, BorderLayout.NORTH);

        // Centro: reacciones
        reacciones.setEditable(false);
        reacciones.setLineWrap(true);
        reacciones.setWrapStyleWord(true);
        reacciones.setFont(new Font("SansSerif", Font.PLAIN, 15));
        add(new JScrollPane(reacciones), BorderLayout.CENTER);

        temporizadorFlash = new Timer(900, e -> reacciones.setBackground(Color.WHITE));
        temporizadorFlash.setRepeats(false);

        // Suscribir / desuscribir según la casilla
        chkSuscrito.addActionListener(e -> {
            if (chkSuscrito.isSelected()) {
                this.sujeto.suscribir(observador);
            } else {
                this.sujeto.desuscribir(observador);
            }
            refrescarEstado();
            alCambiarSuscripcion.run();
        });

        // Estado inicial: suscrito
        sujeto.suscribir(observador);
        refrescarEstado();
    }

    private void refrescarEstado() {
        if (chkSuscrito.isSelected()) {
            lblEstado.setText("Estado: ESCUCHANDO el Canal 6");
            lblEstado.setForeground(COLOR_ACTIVO);
            borde.setTitleColor(colorPersonaje.darker());
        } else {
            lblEstado.setText("Estado: SIN SEÑAL (desuscrito)");
            lblEstado.setForeground(COLOR_INACTIVO);
            borde.setTitleColor(COLOR_INACTIVO);
        }
        repaint();
    }

    /** Este método es el "canal de salida" que recibe el observador concreto. */
    private void mostrarReaccion(String texto) {
        reacciones.append("» " + texto + "\n\n");
        reacciones.setCaretPosition(reacciones.getDocument().getLength());
        reacciones.setBackground(COLOR_FLASH);
        temporizadorFlash.restart();
    }

    public void limpiar() {
        reacciones.setText("");
    }
}
