package utilitario;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import javax.swing.JDesktopPane;

/**
 * Escritorio personalizado basado en la plantilla del curso.
 */
public class EscritorioPersonalizado extends JDesktopPane {

    private BufferedImage img;

    public EscritorioPersonalizado() {
        try {
            img = ImageIO.read(getClass().getResourceAsStream("/imagenes/fondoBiblioteca.jpg"));
        } catch (Exception e) {
            img = null;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (img != null) {
            g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
        } else {
            g.setColor(new Color(235, 240, 248));
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}
