package co.edu.udistrital.view;

import javax.swing.JComponent;
import javax.swing.Timer;
import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.Stroke;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.QuadCurve2D;
import java.awt.geom.RoundRectangle2D;

/**
 * Retrato circular del personaje.
 * <ul>
 *   <li>Si existe /imagenes/{clave}.png en el classpath, usa esa imagen.</li>
 *   <li>Si no, dibuja al personaje con Java2D (no necesita archivos externos).</li>
 * </ul>
 * Claves: homero, moe, ned, lisa, kent.
 * Salta cuando reacciona a un boletín y se desvanece cuando está desuscrito.
 */
public class AvatarPersonaje extends JComponent {

    private static final Color AMARILLO = EstiloSimpson.AMARILLO;
    private static final Color BARBA = new Color(0xC9B08A);
    private static final Color PELO_MOE = new Color(0x2B2B2B);
    private static final Color PELO_NED = new Color(0x4E342E);
    private static final Color PELO_LISA = new Color(0xF5821F);
    private static final Color PELO_KENT = new Color(0xCFD8DC);

    private final String clave;
    private final Color colorFondo;
    private final Image imagen;
    private final Timer temporizadorSalto;
    private boolean activo = true;
    private double fase = 1.0;   // 0..1 durante el salto; 1 = quieto

    public AvatarPersonaje(String clave, Color colorFondo, int tamano) {
        this.clave = clave;
        this.colorFondo = colorFondo;
        this.imagen = EstiloSimpson.cargarImagen(clave);
        Dimension d = new Dimension(tamano, tamano);
        setPreferredSize(d);
        setMinimumSize(d);
        setMaximumSize(d);
        setOpaque(false);

        temporizadorSalto = new Timer(16, e -> {
            fase += 0.07;
            if (fase >= 1.0) {
                fase = 1.0;
                ((Timer) e.getSource()).stop();
            }
            repaint();
        });
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
        repaint();
    }

    /** Pequeño saltito de caricatura. */
    public void saltar() {
        fase = 0;
        temporizadorSalto.restart();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);

        int w = getWidth();
        int h = getHeight();
        int d = Math.min(w, h) - 18;
        int x = (w - d) / 2;
        int y = h - d - 4;

        g2.translate(0, -Math.sin(fase * Math.PI) * 12);
        if (!activo) {
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.35f));
        }

        Ellipse2D disco = new Ellipse2D.Double(x, y, d, d);
        g2.setColor(colorFondo);
        g2.fill(disco);

        Shape clipPrevio = g2.getClip();
        g2.clip(disco);
        if (imagen != null) {
            g2.drawImage(imagen, x, y, d, d, this);
        } else {
            Graphics2D gp = (Graphics2D) g2.create();
            gp.translate(x, y);
            gp.scale(d / 100.0, d / 100.0);
            gp.setStroke(new BasicStroke(2.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            dibujarPersonaje(gp);
            gp.dispose();
        }
        g2.setClip(clipPrevio);

        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(4f));
        g2.draw(disco);
        g2.dispose();
    }

    // ------------------------------------------------------------------
    // Dibujo vectorial (lienzo virtual de 100 x 100)
    // ------------------------------------------------------------------

    private void dibujarPersonaje(Graphics2D g) {
        switch (clave) {
            case "homero":
                dibujarHomero(g);
                break;
            case "moe":
                dibujarMoe(g);
                break;
            case "ned":
                dibujarNed(g);
                break;
            case "lisa":
                dibujarLisa(g);
                break;
            case "kent":
                dibujarKent(g);
                break;
            default:
                forma(g, new Ellipse2D.Double(16, 20, 68, 66), AMARILLO);
                ojos(g, 40, 58, 46, 9);
                nariz(g, 50, 50);
                break;
        }
    }

    private void dibujarHomero(Graphics2D g) {
        cuerpo(g, Color.WHITE);
        orejas(g, 46);
        Ellipse2D cabeza = new Ellipse2D.Double(16, 18, 68, 68);
        forma(g, cabeza, AMARILLO);

        // Barba de varios días (recortada a la cabeza)
        Shape clipPrevio = g.getClip();
        g.clip(cabeza);
        g.setColor(BARBA);
        g.fill(new Ellipse2D.Double(22, 56, 56, 46));
        g.setClip(clipPrevio);
        g.setColor(Color.BLACK);
        g.draw(cabeza);

        // Los dos pelos
        g.draw(new QuadCurve2D.Double(44, 20, 50, 5, 58, 13));
        g.draw(new QuadCurve2D.Double(50, 19, 60, 8, 69, 17));

        ojos(g, 40, 58, 42, 9);
        nariz(g, 50, 46);
        Stroke base = g.getStroke();
        g.setStroke(new BasicStroke(3.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(Color.BLACK);
        g.draw(new Arc2D.Double(36, 60, 32, 16, 180, 180, Arc2D.OPEN));
        g.setStroke(base);
    }

    private void dibujarMoe(Graphics2D g) {
        cuerpo(g, new Color(0xB0BEC5));
        orejas(g, 44);
        forma(g, new Ellipse2D.Double(14, 20, 72, 66), AMARILLO);
        forma(g, new Ellipse2D.Double(13, 30, 11, 22), PELO_MOE);
        forma(g, new Ellipse2D.Double(76, 30, 11, 22), PELO_MOE);

        ojos(g, 41, 59, 46, 8);
        Stroke base = g.getStroke();
        g.setStroke(new BasicStroke(4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.draw(new Line2D.Double(31, 33, 45, 38));
        g.draw(new Line2D.Double(55, 38, 69, 33));
        g.setStroke(base);
        nariz(g, 50, 50);
        g.draw(new Arc2D.Double(36, 70, 30, 14, 0, 180, Arc2D.OPEN));   // boca hacia abajo
        g.draw(new Line2D.Double(66, 56, 73, 65));                       // cicatriz
    }

    private void dibujarNed(Graphics2D g) {
        cuerpo(g, new Color(0x66BB6A));
        orejas(g, 48);
        forma(g, new Ellipse2D.Double(16, 20, 68, 66), AMARILLO);
        forma(g, new Arc2D.Double(14, 12, 72, 52, 0, 180, Arc2D.CHORD), PELO_NED);

        ojos(g, 40, 60, 46, 8);
        Stroke base = g.getStroke();
        g.setStroke(new BasicStroke(2f));
        g.draw(new Ellipse2D.Double(29, 35, 22, 22));      // lentes
        g.draw(new Ellipse2D.Double(49, 35, 22, 22));
        g.setStroke(base);
        nariz(g, 49, 50);
        forma(g, new Ellipse2D.Double(36, 64, 28, 9), PELO_NED);          // bigote
        g.draw(new Arc2D.Double(40, 70, 20, 12, 180, 180, Arc2D.OPEN));
    }

    private void dibujarLisa(Graphics2D g) {
        cuerpo(g, new Color(0xE53935));

        // Pelo en picos de estrella
        Path2D.Double pelo = new Path2D.Double();
        int picos = 12;
        for (int k = 0; k <= picos; k++) {
            double ang = Math.PI - k * Math.PI / picos;
            double r = (k % 2 == 0) ? 44 : 33;
            double px = 50 + r * Math.cos(ang);
            double py = 50 - r * Math.sin(ang);
            if (k == 0) {
                pelo.moveTo(px, py);
            } else {
                pelo.lineTo(px, py);
            }
        }
        pelo.closePath();
        forma(g, pelo, PELO_LISA);

        forma(g, new Ellipse2D.Double(20, 30, 60, 56), AMARILLO);
        ojos(g, 40, 59, 54, 8.5);
        nariz(g, 49, 57);
        g.draw(new Arc2D.Double(38, 68, 24, 12, 180, 180, Arc2D.OPEN));

        // Collar de perlas
        Stroke base = g.getStroke();
        g.setStroke(new BasicStroke(1.4f));
        for (int i = 0; i < 5; i++) {
            double px = 36 + i * 7;
            double py = 86 + 3 * Math.sin(Math.PI * i / 4);
            forma(g, new Ellipse2D.Double(px - 3.2, py - 3.2, 6.4, 6.4), Color.WHITE);
        }
        g.setStroke(base);
    }

    private void dibujarKent(Graphics2D g) {
        cuerpo(g, new Color(0x1565C0));
        orejas(g, 46);
        forma(g, new Ellipse2D.Double(16, 18, 68, 68), AMARILLO);
        forma(g, new Arc2D.Double(14, 10, 72, 50, 0, 180, Arc2D.CHORD), PELO_KENT);

        ojos(g, 40, 58, 44, 8);
        nariz(g, 50, 48);
        g.draw(new Arc2D.Double(38, 66, 26, 12, 180, 180, Arc2D.OPEN));

        // Corbata roja
        Path2D.Double corbata = new Path2D.Double();
        corbata.moveTo(50, 86);
        corbata.lineTo(45, 94);
        corbata.lineTo(50, 108);
        corbata.lineTo(55, 94);
        corbata.closePath();
        forma(g, corbata, new Color(0xC62828));
    }

    // ---- piezas comunes ----

    private void forma(Graphics2D g, Shape s, Color relleno) {
        g.setColor(relleno);
        g.fill(s);
        g.setColor(Color.BLACK);
        g.draw(s);
    }

    private void ojos(Graphics2D g, double x1, double x2, double y, double r) {
        for (double x : new double[]{x1, x2}) {
            forma(g, new Ellipse2D.Double(x - r, y - r, 2 * r, 2 * r), Color.WHITE);
            g.setColor(Color.BLACK);
            g.fill(new Ellipse2D.Double(x - 1.8, y - 1.8, 3.6, 3.6));
        }
    }

    private void nariz(Graphics2D g, double x, double y) {
        forma(g, new Ellipse2D.Double(x, y, 13, 10), AMARILLO);
    }

    private void orejas(Graphics2D g, double y) {
        forma(g, new Ellipse2D.Double(9, y, 14, 15), AMARILLO);
        forma(g, new Ellipse2D.Double(77, y, 14, 15), AMARILLO);
    }

    private void cuerpo(Graphics2D g, Color camisa) {
        forma(g, new RoundRectangle2D.Double(18, 82, 64, 40, 24, 24), camisa);
    }
}
