package co.edu.udistrital.view;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RenderingHints;

/**
 * Panel de esquinas redondeadas con contorno grueso y sombra dura, estilo cómic.
 * Si {@code cola > 0} dibuja una colita arriba, como un globo de diálogo.
 */
public class PanelRedondeado extends JPanel {

    private final Color colorFondo;
    private final Color colorBorde;
    private final int grosor;
    private final int radio;
    private final int sombra;
    private final int cola;

    public PanelRedondeado(Color colorFondo, Color colorBorde, int grosor, int radio,
                           int sombra, int cola, int relleno) {
        this.colorFondo = colorFondo;
        this.colorBorde = colorBorde;
        this.grosor = grosor;
        this.radio = radio;
        this.sombra = sombra;
        this.cola = cola;
        setOpaque(false);
        int m = grosor + relleno;
        setBorder(BorderFactory.createEmptyBorder(m + cola, m, m + sombra, m + sombra));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth() - sombra;
        int h = getHeight() - sombra - cola;
        int y0 = cola;

        // Sombra
        g2.setColor(new Color(0, 0, 0, 90));
        g2.fillRoundRect(sombra, y0 + sombra, w, h, radio, radio);

        // Fondo
        g2.setColor(colorFondo);
        g2.fillRoundRect(0, y0, w, h, radio, radio);

        // Contorno
        g2.setColor(colorBorde);
        g2.setStroke(new BasicStroke(grosor, BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND));
        g2.drawRoundRect(grosor / 2, y0 + grosor / 2, w - grosor, h - grosor, radio, radio);

        // Colita del globo
        if (cola > 0) {
            int cx = w / 2;
            int base = y0 + grosor / 2;
            Polygon colita = new Polygon(
                    new int[]{cx - cola, cx, cx + cola},
                    new int[]{base, grosor, base}, 3);
            g2.setColor(colorFondo);
            g2.fillPolygon(colita);
            g2.setColor(colorBorde);
            g2.setStroke(new BasicStroke(grosor, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.drawPolygon(colita);
            // Borra el tramo de contorno que queda dentro de la colita
            g2.setColor(colorFondo);
            g2.setStroke(new BasicStroke(grosor + 1f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER));
            g2.drawLine(cx - cola + grosor + 1, base, cx + cola - grosor - 1, base);
        }
        g2.dispose();
    }
}
