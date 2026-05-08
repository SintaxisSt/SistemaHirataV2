// ui/common/FondoPanel.java
package ui.common;

import java.awt.*;
import javax.swing.*;

public class FondoPanel extends JPanel {
    private Image imagen;
    private float opacidad = 1.0f;

    public FondoPanel(String rutaImagen) {
        try {
            imagen = new ImageIcon(rutaImagen).getImage();
        } catch (Exception e) {
            System.err.println("❌ No se pudo cargar la imagen: " + rutaImagen);
        }
    }

    public void setOpacidad(float opacidad) {
        this.opacidad = Math.max(0, Math.min(1, opacidad));
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (imagen != null) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, opacidad));
            g2d.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
        }
    }
}