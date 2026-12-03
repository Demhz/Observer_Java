package co.edu.udistrital.view;

import javax.swing.JPanel;
import javax.swing.JViewport;
import javax.swing.Scrollable;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GradientPaint;
import java.awt.RenderingHints;
import java.awt.Rectangle;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;

/** Fondo: cielo azul con nubes, como la intro de la serie. */
public class PanelNubes extends JPanel implements Scrollable {

    // x relativo, y relativo, escala
    private static final double[][] NUBES = {
            {0.05, 0.10, 1.0}, {0.36, 0.03, 0.8}, {0.60, 0.14, 1.2}, {0.86, 0.05, 0.9},
            {0.18, 0.52, 0.7}, {0.50, 0.62, 0.9}, {0.80, 0.55, 0.8}
    };

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth();
        int h = getHeight();
        g2.setPaint(new GradientPaint(0, 0, EstiloSimpson.CIELO_ARRIBA, 0, h, EstiloSimpson.CIELO_ABAJO));
        g2.fillRect(0, 0, w, h);
        for (double[] n : NUBES) {
            dibujarNube(g2, n[0] * w, n[1] * h, n[2]);
        }
        g2.dispose();
    }

    // ---- Scrollable: ocupa todo el ancho; si falta alto, aparece barra vertical ----

    @Override
    public Dimension getPreferredScrollableViewportSize() {
        return getPreferredSize();
    }

    @Override
    public int getScrollableUnitIncrement(Rectangle visible, int orientation, int direction) {
        return 20;
    }

    @Override
    public int getScrollableBlockIncrement(Rectangle visible, int orientation, int direction) {
        return orientation == SwingConstants.VERTICAL ? visible.height - 40 : visible.width;
    }

    @Override
    public boolean getScrollableTracksViewportWidth() {
        return true;
    }

    @Override
    public boolean getScrollableTracksViewportHeight() {
        // Si sobra espacio, se estira; si falta, mantiene su tamaño y se desplaza.
        return getParent() instanceof JViewport && getParent().getHeight() > getPreferredSize().height;
    }

    private void dibujarNube(Graphics2D g2, double x, double y, double e) {
        Area nube = new Area(new Ellipse2D.Double(x, y + 20 * e, 120 * e, 40 * e));
        nube.add(new Area(new Ellipse2D.Double(x + 15 * e, y + 5 * e, 50 * e, 50 * e)));
        nube.add(new Area(new Ellipse2D.Double(x + 45 * e, y, 60 * e, 60 * e)));
        nube.add(new Area(new Ellipse2D.Double(x + 80 * e, y + 15 * e, 45 * e, 40 * e)));
        g2.setColor(new Color(255, 255, 255, 235));
        g2.fill(nube);
    }
}