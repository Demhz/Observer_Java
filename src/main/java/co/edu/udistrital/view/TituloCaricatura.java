package co.edu.udistrital.view;

import javax.swing.JComponent;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.font.GlyphVector;
import java.awt.geom.AffineTransform;

/** Texto con contorno grueso y sombra, al estilo del logo de Los Simpson. */
public class TituloCaricatura extends JComponent {

    private final String texto;
    private final Font fuente;
    private final Color relleno;
    private final Color contorno;
    private final int grosor;

    public TituloCaricatura(String texto, Font fuente, Color relleno, Color contorno, int grosor) {
        this.texto = texto;
        this.fuente = fuente;
        this.relleno = relleno;
        this.contorno = contorno;
        this.grosor = grosor;
        setOpaque(false);
    }

    @Override
    public Dimension getPreferredSize() {
        FontMetrics fm = getFontMetrics(fuente);
        return new Dimension(fm.stringWidth(texto) + grosor * 2 + 8, fm.getHeight() + grosor * 2 + 4);
    }

    @Override
    public Dimension getMaximumSize() {
        return getPreferredSize();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        FontMetrics fm = g2.getFontMetrics(fuente);
        GlyphVector gv = fuente.createGlyphVector(g2.getFontRenderContext(), texto);
        Shape forma = gv.getOutline(grosor + 2, grosor + fm.getAscent());

        BasicStroke trazo = new BasicStroke(grosor * 2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND);

        // Sombra
        g2.setColor(new Color(0, 0, 0, 90));
        Shape sombra = AffineTransform.getTranslateInstance(3, 3).createTransformedShape(forma);
        g2.setStroke(trazo);
        g2.draw(sombra);
        g2.fill(sombra);

        // Contorno + relleno
        g2.setColor(contorno);
        g2.draw(forma);
        g2.setColor(relleno);
        g2.fill(forma);
        g2.dispose();
    }
}
