package Package_Clases;

import java.awt.AlphaComposite;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JDesktopPane;

public class DesktopConFondo extends JDesktopPane {

    private Image fondo;
    private Image logo;

    public DesktopConFondo() {
        fondo = new ImageIcon(
                getClass().getResource("/imagenes/fondo_2.png"))
                .getImage();

        logo = new ImageIcon(
                getClass().getResource("/imagenes/Logo_Posta_2.png")
        ).getImage();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        
        // 1. Guardar el composite original (el pincel normal)
        java.awt.Composite originalComposite = g2.getComposite();

        // Fondo
        g2.drawImage(fondo, 0, 0, getWidth(), getHeight(), this);

        // Logo transparente
        g2.setComposite(AlphaComposite.getInstance(
                AlphaComposite.SRC_OVER, 0.12f));

        int ancho = 700;
        int alto = 550;

        int x = (getWidth() - ancho) / 2;
        int y = (getHeight() - alto) / 2;

        g2.drawImage(logo, x, y, ancho, alto, this);
        
        // 2. ¡EL TRUCO CLAVE! Restaurar el composite original para los hijos (Internal Frames)
        g2.setComposite(originalComposite);
    }
}
