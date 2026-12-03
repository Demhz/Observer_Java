package co.edu.udistrital.controller;

import co.edu.udistrital.view.VentanaPrincipal;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/** Punto de entrada con interfaz gráfica (esta es la que se muestra en el video). */
public class ObserverApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignorada) {
                // Si falla, se usa el aspecto por defecto de Swing.
            }
            new VentanaPrincipal().setVisible(true);
        });
    }
}
