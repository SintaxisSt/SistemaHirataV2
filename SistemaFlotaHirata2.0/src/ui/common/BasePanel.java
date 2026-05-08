// ui/common/BasePanel.java
package ui.common;

import java.awt.*;
import javax.swing.*;
import utils.Constants;

public class BasePanel extends JPanel {
    
    public BasePanel() {
        setBackground(Constants.COLOR_LIGHT);
        setLayout(new BorderLayout());
    }
    
    protected JLabel crearTitulo(String texto) {
        JLabel titulo = new JLabel(texto);
        titulo.setFont(Constants.FONT_TITLE);
        titulo.setForeground(Color.WHITE);
        return titulo;
    }
    
    protected JLabel crearSubtitulo(String texto) {
        JLabel subtitulo = new JLabel(texto);
        subtitulo.setFont(Constants.FONT_SUBTITLE);
        subtitulo.setForeground(Color.GRAY);
        return subtitulo;
    }
    
    protected JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setPreferredSize(new Dimension(Constants.BUTTON_WIDTH, Constants.BUTTON_HEIGHT));
        boton.setBackground(Constants.COLOR_PRIMARY);
        boton.setForeground(Color.WHITE);
        boton.setFont(Constants.FONT_BOLD);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        boton.setOpaque(true);
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                boton.setBackground(new Color(255, 153, 0));
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                boton.setBackground(Constants.COLOR_PRIMARY);
            }
        });
        return boton;
    }
    
    protected JButton crearBotoSecundario(String texto) {
        JButton boton = crearBoton(texto);
        boton.setBackground(Constants.COLOR_DARK);
        return boton;
    }
    
    protected JTextField crearTextField(String placeholder) {
        JTextField txt = new JTextField();
        txt.setPreferredSize(new Dimension(Constants.TEXT_FIELD_WIDTH, Constants.TEXT_FIELD_HEIGHT));
        txt.setFont(Constants.FONT_REGULAR);
        txt.setText(placeholder);
        txt.setForeground(Color.GRAY);
        txt.setBackground(new Color(245, 245, 245));
        txt.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        
        txt.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (txt.getText().equals(placeholder)) {
                    txt.setText("");
                    txt.setForeground(Color.BLACK);
                }
            }
            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (txt.getText().isEmpty()) {
                    txt.setText(placeholder);
                    txt.setForeground(Color.GRAY);
                }
            }
        });
        return txt;
    }
    
    protected JPanel crearTarjeta(String titulo, String valor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Constants.COLOR_CARD_BG);
        card.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230), 1));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setForeground(Constants.COLOR_GRAY);
        lblTitulo.setFont(Constants.FONT_SMALL);
        lblTitulo.setText("📊 " + titulo);
        
        JLabel lblValor = new JLabel(valor);
        lblValor.setForeground(Constants.COLOR_PRIMARY);
        lblValor.setFont(Constants.FONT_TITLE);
        
        JPanel panelNorth = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelNorth.setBackground(Constants.COLOR_CARD_BG);
        panelNorth.add(lblTitulo);
        
        JPanel panelCenter = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelCenter.setBackground(Constants.COLOR_CARD_BG);
        panelCenter.add(lblValor);
        
        card.add(panelNorth, BorderLayout.NORTH);
        card.add(panelCenter, BorderLayout.CENTER);
        
        return card;
    }
    
    protected void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    protected void mostrarExito(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
    
    protected int confirmar(String mensaje) {
        return JOptionPane.showConfirmDialog(this, mensaje, "Confirmación", JOptionPane.YES_NO_OPTION);
    }
}