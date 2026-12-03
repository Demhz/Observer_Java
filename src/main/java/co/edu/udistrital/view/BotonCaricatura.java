package co.edu.udistrital.view;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/** Botón redondeado con contorno negro y sombra; se "hunde" al presionarlo. */
public class BotonCaricatura extends JButton {

    private static final int SOMBRA = 4;
    private static final int RADIO = 26;

    private final Color colorBase;

    public BotonCaricatura(String texto, Color colorBase, Color colorTexto) {
        super(texto);
        this.colorBase = colorBase;
        setFont(EstiloSimpson.fuente(Font.BOLD, 15));
        setForeground(colorTexto);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setOpaque(false);
        setRolloverEnabled(true);
        setBorder(BorderFactory.createEmptyBorder(8, 18, 8 + SOMBRA, 18 + SOMBRA));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth() - SOMBRA;
        int h = getHeight() - SOMBRA;

        g2.setColor(new Color(0, 0, 0, 120));
        g2.fillRoundRect(SOMBRA, SOMBRA, w, h, RADIO, RADIO);

        int desplazar = getModel().isPressed() ? 2 : 0;
        g2.translate(desplazar, desplazar);

        Color fondo = getModel().isRollover() ? EstiloSimpson.aclarar(colorBase, 0.35) : colorBase;
        g2.setColor(fondo);
        g2.fillRoundRect(0, 0, w, h, RADIO, RADIO);
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(3f));
        g2.drawRoundRect(1, 1, w - 3, h - 3, RADIO, RADIO);

        super.paintComponent(g2);   // dibuja el texto
        g2.dispose();
    }
}
