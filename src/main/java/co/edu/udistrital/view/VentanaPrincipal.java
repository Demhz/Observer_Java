package co.edu.udistrital.view;

import co.edu.udistrital.model.Homero;
import co.edu.udistrital.model.Lisa;
import co.edu.udistrital.model.Moe;
import co.edu.udistrital.model.NedFlanders;
import co.edu.udistrital.model.Noticia;
import co.edu.udistrital.model.Noticiero;
import co.edu.udistrital.model.TipoNoticia;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

/**
 * Ventana principal. Arriba el Sujeto (noticiero), en el centro los 4 observadores
 * y abajo un registro que muestra lo que pasa por dentro del patrón.
 * Estética: cielo de Springfield, amarillo Simpson, contornos gruesos y tipografía de cómic.
 */
public class VentanaPrincipal extends JFrame {

    private final Noticiero noticiero = new Noticiero("Canal 6 - Noticiero con Kent Brockman");

    private final JTextArea registro = new JTextArea();
    private final JLabel lblSuscriptores = new JLabel();
    private final JLabel lblUltimoBoletin = new JLabel("Último boletín: (ninguno todavía)");
    private final JComboBox<TipoNoticia> comboNoticias = new JComboBox<>(TipoNoticia.values());
    private final List<PanelObservador> paneles = new ArrayList<>();

    public VentanaPrincipal() {
        super("Patrón Observer — Noticiero del Canal 6 (Los Simpsons)");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Fondo: cielo con nubes
        PanelNubes fondo = new PanelNubes();
        fondo.setLayout(new BorderLayout(14, 14));
        fondo.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        // El Sujeto escribe aquí lo que hace por dentro (suscribir, notificar, actualizar...)
        noticiero.setRegistro(mensaje -> {
            registro.append(mensaje + "\n");
            registro.setCaretPosition(registro.getDocument().getLength());
        });

        fondo.add(construirPanelSujeto(), BorderLayout.NORTH);
        fondo.add(construirPanelObservadores(), BorderLayout.CENTER);
        fondo.add(construirPanelRegistro(), BorderLayout.SOUTH);

        // Si la pantalla es baja, en vez de aplastar las tarjetas aparece una barra de desplazamiento
        JScrollPane scrollGeneral = new JScrollPane(fondo,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollGeneral.setBorder(null);
        scrollGeneral.getVerticalScrollBar().setUnitIncrement(20);
        add(scrollGeneral, BorderLayout.CENTER);

        actualizarContador();
        Rectangle pantalla = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        setSize(Math.min(1250, pantalla.width), Math.min(820, pantalla.height));
        setMinimumSize(new Dimension(900, 560));
        setLocationRelativeTo(null);
    }

    // ---------------- SUJETO (arriba) ----------------
    private JPanel construirPanelSujeto() {
        PanelRedondeado panel = new PanelRedondeado(EstiloSimpson.ROJO, Color.BLACK, 5, 36, 7, 0, 10);
        panel.setLayout(new BorderLayout(14, 6));

        panel.add(new AvatarPersonaje("kent", new Color(0x90CAF9), 110), BorderLayout.WEST);

        JPanel centro = new JPanel(new BorderLayout(4, 6));
        centro.setOpaque(false);

        // Título estilo logo de la serie
        TituloCaricatura titulo = new TituloCaricatura("CANAL 6 · NOTICIERO",
                EstiloSimpson.fuente(Font.BOLD, 30), EstiloSimpson.AMARILLO, Color.BLACK, 4);
        JLabel subtitulo = new JLabel("con Kent Brockman   (SUJETO)");
        subtitulo.setFont(EstiloSimpson.fuente(Font.BOLD, 16));
        subtitulo.setForeground(Color.WHITE);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setOpaque(false);
        textos.add(titulo);
        textos.add(subtitulo);
        centro.add(textos, BorderLayout.NORTH);

        // Controles
        JPanel controles = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        controles.setOpaque(false);

        JLabel lblBoletin = new JLabel("Boletín:");
        lblBoletin.setForeground(Color.WHITE);
        lblBoletin.setFont(EstiloSimpson.fuente(Font.BOLD, 16));

        estilizarCombo();

        BotonCaricatura btnEmitir = new BotonCaricatura("¡Emitir boletín!  (notificar)",
                EstiloSimpson.AMARILLO, Color.BLACK);
        btnEmitir.addActionListener(e -> emitirBoletin());

        controles.add(lblBoletin);
        controles.add(comboNoticias);
        controles.add(btnEmitir);
        centro.add(controles, BorderLayout.CENTER);

        // Información
        JPanel info = new JPanel(new GridLayout(2, 1));
        info.setOpaque(false);
        lblUltimoBoletin.setForeground(Color.WHITE);
        lblUltimoBoletin.setFont(EstiloSimpson.fuente(Font.BOLD, 15));
        lblSuscriptores.setForeground(EstiloSimpson.AMARILLO);
        lblSuscriptores.setFont(EstiloSimpson.fuente(Font.BOLD, 15));
        info.add(lblUltimoBoletin);
        info.add(lblSuscriptores);
        centro.add(info, BorderLayout.SOUTH);

        panel.add(centro, BorderLayout.CENTER);
        return panel;
    }

    private void estilizarCombo() {
        comboNoticias.setFont(EstiloSimpson.fuente(Font.PLAIN, 14));
        comboNoticias.setBackground(Color.WHITE);
        comboNoticias.setForeground(Color.BLACK);
        comboNoticias.setPreferredSize(new Dimension(540, 34));
        comboNoticias.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
        comboNoticias.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> lista, Object valor, int indice,
                                                          boolean seleccionado, boolean foco) {
                JLabel etiqueta = (JLabel) super.getListCellRendererComponent(
                        lista, valor, indice, seleccionado, foco);
                etiqueta.setFont(EstiloSimpson.fuente(Font.PLAIN, 14));
                etiqueta.setBackground(seleccionado ? EstiloSimpson.AMARILLO : Color.WHITE);
                etiqueta.setForeground(Color.BLACK);
                etiqueta.setBorder(BorderFactory.createEmptyBorder(3, 6, 3, 6));
                return etiqueta;
            }
        });
    }

    private void emitirBoletin() {
        TipoNoticia tipo = (TipoNoticia) comboNoticias.getSelectedItem();
        if (tipo == null) {
            return;
        }
        lblUltimoBoletin.setText("Último boletín: " + tipo.getTitular());
        // UNA sola llamada: el resto lo hace el patrón.
        noticiero.emitirBoletin(new Noticia(tipo));
    }

    // ---------------- OBSERVADORES (centro) ----------------
    private JPanel construirPanelObservadores() {
        JPanel panel = new JPanel(new GridLayout(1, 4, 16, 16));
        panel.setOpaque(false);

        paneles.add(new PanelObservador(noticiero, "Homero", "homero", new Color(0xF9A825),
                Homero::new, this::actualizarContador));
        paneles.add(new PanelObservador(noticiero, "Moe", "moe", new Color(0x8D6E63),
                Moe::new, this::actualizarContador));
        paneles.add(new PanelObservador(noticiero, "Ned Flanders", "ned", new Color(0x81C784),
                NedFlanders::new, this::actualizarContador));
        paneles.add(new PanelObservador(noticiero, "Lisa", "lisa", new Color(0xEF5350),
                Lisa::new, this::actualizarContador));

        for (PanelObservador p : paneles) {
            panel.add(p);
        }
        return panel;
    }

    // ---------------- REGISTRO (abajo) ----------------
    private JPanel construirPanelRegistro() {
        PanelRedondeado panel = new PanelRedondeado(new Color(0xFFF9C4), Color.BLACK, 5, 30, 6, 0, 8);
        panel.setLayout(new BorderLayout(6, 6));

        JLabel titulo = new JLabel("Registro del patrón (lo que pasa por dentro)");
        titulo.setFont(EstiloSimpson.fuente(Font.BOLD, 16));
        titulo.setForeground(new Color(0xB71C1C));

        BotonCaricatura btnLimpiar = new BotonCaricatura("Limpiar registros", Color.WHITE, Color.BLACK);
        btnLimpiar.addActionListener(e -> {
            registro.setText("");
            for (PanelObservador p : paneles) {
                p.limpiar();
            }
        });

        JPanel cabecera = new JPanel(new BorderLayout());
        cabecera.setOpaque(false);
        cabecera.add(titulo, BorderLayout.WEST);
        cabecera.add(btnLimpiar, BorderLayout.EAST);
        panel.add(cabecera, BorderLayout.NORTH);

        registro.setEditable(false);
        registro.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        registro.setBackground(new Color(0xFFFDE7));
        JScrollPane scroll = new JScrollPane(registro);
        scroll.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
        scroll.setPreferredSize(new Dimension(100, 110));
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private void actualizarContador() {
        lblSuscriptores.setText("Observadores suscritos ahora mismo: " + noticiero.getCantidadObservadores());
    }
}