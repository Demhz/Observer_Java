package co.edu.udistrital.view;

import co.edu.udistrital.model.Noticiero;
import co.edu.udistrital.model.Observador;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Tarjeta visual de un observador: retrato del personaje, casilla para suscribirse / desuscribirse
 * y un globo de diálogo donde aparece cómo reacciona a cada boletín.
 */
public class PanelObservador extends PanelRedondeado {

    private static final Color COLOR_FLASH = new Color(0xFFF59D);
    private static final Color COLOR_ACTIVO = new Color(0x1B5E20);
    private static final Color COLOR_INACTIVO = new Color(0x4E4E4E);

    private final Noticiero sujeto;
    private final Observador observador;
    private final AvatarPersonaje avatar;
    private final JCheckBox chkSuscrito = new JCheckBox("Suscrito (TV encendida)", true);
    private final JLabel lblEstado = new JLabel();
    private final JTextArea reacciones = new JTextArea();
    private final Timer temporizadorFlash;

    /**
     * @param claveImagen homero, moe, ned, lisa... (busca /imagenes/{clave}.png; si no existe lo dibuja)
     * @param fabrica     crea el observador concreto recibiendo el "canal de salida" donde escribe su reacción
     *                    (ej.: Homero::new). Así la clase Homero no depende de Swing.
     */
    public PanelObservador(Noticiero sujeto,
                           String titulo,
                           String claveImagen,
                           Color colorPersonaje,
                           Function<Consumer<String>, Observador> fabrica,
                           Runnable alCambiarSuscripcion) {
        super(EstiloSimpson.AMARILLO, Color.BLACK, 5, 34, 7, 0, 8);
        this.sujeto = sujeto;
        this.avatar = new AvatarPersonaje(claveImagen, colorPersonaje, 100);
        this.observador = fabrica.apply(this::mostrarReaccion);

        setLayout(new BorderLayout(6, 8));

        // Parte superior: nombre + retrato + casilla de suscripción + estado
        TituloCaricatura nombre = new TituloCaricatura(
                titulo, EstiloSimpson.fuente(Font.BOLD, 22), Color.WHITE, Color.BLACK, 3);

        chkSuscrito.setFont(EstiloSimpson.fuente(Font.BOLD, 14));
        chkSuscrito.setOpaque(false);
        chkSuscrito.setFocusPainted(false);
        chkSuscrito.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        lblEstado.setFont(EstiloSimpson.fuente(Font.BOLD, 13));

        JPanel arriba = new JPanel();
        arriba.setLayout(new BoxLayout(arriba, BoxLayout.Y_AXIS));
        arriba.setOpaque(false);
        JComponent[] piezas = {nombre, avatar, chkSuscrito, lblEstado};
        for (JComponent c : piezas) {
            c.setAlignmentX(CENTER_ALIGNMENT);
            arriba.add(c);
            arriba.add(Box.createVerticalStrut(3));
        }
        add(arriba, BorderLayout.NORTH);

        // Centro: globo de diálogo con las reacciones
        reacciones.setEditable(false);
        reacciones.setLineWrap(true);
        reacciones.setWrapStyleWord(true);
        reacciones.setFont(EstiloSimpson.fuente(Font.PLAIN, 14));
        reacciones.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(reacciones);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.setPreferredSize(new Dimension(100, 110));   // alto mínimo garantizado para el globo

        PanelRedondeado globo = new PanelRedondeado(Color.WHITE, Color.BLACK, 3, 24, 4, 14, 6);
        globo.setLayout(new BorderLayout());
        globo.add(scroll, BorderLayout.CENTER);
        add(globo, BorderLayout.CENTER);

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
        boolean suscrito = chkSuscrito.isSelected();
        if (suscrito) {
            lblEstado.setText("Estado: ESCUCHANDO el Canal 6");
            lblEstado.setForeground(COLOR_ACTIVO);
        } else {
            lblEstado.setText("Estado: SIN SEÑAL (desuscrito)");
            lblEstado.setForeground(COLOR_INACTIVO);
        }
        avatar.setActivo(suscrito);
        repaint();
    }

    /** Este método es el "canal de salida" que recibe el observador concreto. */
    private void mostrarReaccion(String texto) {
        reacciones.append("» " + texto + "\n\n");
        reacciones.setCaretPosition(reacciones.getDocument().getLength());
        reacciones.setBackground(COLOR_FLASH);
        temporizadorFlash.restart();
        avatar.saltar();
    }

    public void limpiar() {
        reacciones.setText("");
    }
}