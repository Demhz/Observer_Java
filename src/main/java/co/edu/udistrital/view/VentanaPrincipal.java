package co.edu.udistrital.view;

import co.edu.udistrital.model.Homero;
import co.edu.udistrital.model.Lisa;
import co.edu.udistrital.model.Moe;
import co.edu.udistrital.model.NedFlanders;
import co.edu.udistrital.model.Noticia;
import co.edu.udistrital.model.Noticiero;
import co.edu.udistrital.model.TipoNoticia;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

/**
 * Ventana principal. Arriba el Sujeto (noticiero), en el centro los 4 observadores
 * y abajo un registro que muestra lo que pasa por dentro del patrón.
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
        setLayout(new BorderLayout(10, 10));

        // El Sujeto escribe aquí lo que hace por dentro (suscribir, notificar, actualizar...)
        noticiero.setRegistro(mensaje -> {
            registro.append(mensaje + "\n");
            registro.setCaretPosition(registro.getDocument().getLength());
        });

        add(construirPanelSujeto(), BorderLayout.NORTH);
        add(construirPanelObservadores(), BorderLayout.CENTER);
        add(construirPanelRegistro(), BorderLayout.SOUTH);

        actualizarContador();
        setSize(1200, 760);
        setMinimumSize(new Dimension(1000, 640));
        setLocationRelativeTo(null);
    }

    // ---------------- SUJETO (arriba) ----------------
    private JPanel construirPanelSujeto() {
        JPanel panel = new JPanel(new BorderLayout(6, 6));
        panel.setBackground(new Color(0xB71C1C));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));

        JLabel titulo = new JLabel("CANAL 6 · NOTICIERO con Kent Brockman   (SUJETO)");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        titulo.setForeground(Color.WHITE);
        panel.add(titulo, BorderLayout.NORTH);

        JPanel controles = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        controles.setOpaque(false);

        JLabel lblBoletin = new JLabel("Boletín:");
        lblBoletin.setForeground(Color.WHITE);
        lblBoletin.setFont(new Font("SansSerif", Font.BOLD, 15));

        comboNoticias.setFont(new Font("SansSerif", Font.PLAIN, 14));
        comboNoticias.setPreferredSize(new Dimension(620, 32));

        JButton btnEmitir = new JButton("Emitir boletín  (notificar)");
        btnEmitir.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnEmitir.addActionListener(e -> emitirBoletin());

        controles.add(lblBoletin);
        controles.add(comboNoticias);
        controles.add(btnEmitir);
        panel.add(controles, BorderLayout.CENTER);

        JPanel info = new JPanel(new GridLayout(2, 1));
        info.setOpaque(false);
        lblUltimoBoletin.setForeground(Color.WHITE);
        lblUltimoBoletin.setFont(new Font("SansSerif", Font.ITALIC, 15));
        lblSuscriptores.setForeground(Color.WHITE);
        lblSuscriptores.setFont(new Font("SansSerif", Font.BOLD, 15));
        info.add(lblUltimoBoletin);
        info.add(lblSuscriptores);
        panel.add(info, BorderLayout.SOUTH);

        return panel;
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
        JPanel panel = new JPanel(new GridLayout(1, 4, 12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));

        paneles.add(new PanelObservador(noticiero, "Homero", new Color(0xF9A825),
                Homero::new, this::actualizarContador));
        paneles.add(new PanelObservador(noticiero, "Moe", new Color(0x6D4C41),
                Moe::new, this::actualizarContador));
        paneles.add(new PanelObservador(noticiero, "Ned Flanders", new Color(0x2E7D32),
                NedFlanders::new, this::actualizarContador));
        paneles.add(new PanelObservador(noticiero, "Lisa", new Color(0xD84315),
                Lisa::new, this::actualizarContador));

        for (PanelObservador p : paneles) {
            panel.add(p);
        }
        return panel;
    }

    // ---------------- REGISTRO (abajo) ----------------
    private JPanel construirPanelRegistro() {
        JPanel panel = new JPanel(new BorderLayout(6, 6));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(0, 12, 12, 12),
                BorderFactory.createTitledBorder("Registro del patrón (lo que pasa por dentro)")));

        registro.setEditable(false);
        registro.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(registro);
        scroll.setPreferredSize(new Dimension(100, 170));
        panel.add(scroll, BorderLayout.CENTER);

        JButton btnLimpiar = new JButton("Limpiar registros");
        btnLimpiar.addActionListener(e -> {
            registro.setText("");
            for (PanelObservador p : paneles) {
                p.limpiar();
            }
        });
        JPanel abajo = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        abajo.add(btnLimpiar);
        panel.add(abajo, BorderLayout.SOUTH);

        return panel;
    }

    private void actualizarContador() {
        lblSuscriptores.setText("Observadores suscritos ahora mismo: " + noticiero.getCantidadObservadores());
    }
}
