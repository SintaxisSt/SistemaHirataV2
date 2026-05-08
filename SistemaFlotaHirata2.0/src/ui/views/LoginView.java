// ui/views/LoginView.java
package ui.views;

import java.awt.*;
import javax.swing.*;
import model.Usuario;
import service.UsuarioService;
import ui.common.FondoPanel;
import utils.Constants;

public class LoginView extends JFrame {

    private final JTextField txtUsuario;
    private final JPasswordField txtPassword;
    private final JButton btnLogin;
    private final JButton btnVerPassword;

    private boolean mostrarPassword = false;

    private final UsuarioService usuarioService;

    public LoginView() {

        usuarioService = new UsuarioService();

        setTitle("HIRATA - Sistema de Gestión de Flota");

        setSize(1200, 700);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setResizable(false);

        setLayout(new GridLayout(1, 2, 0, 0));

        Image icono = new ImageIcon(Constants.IMG_CAMION).getImage();

        setIconImage(icono);

        // =========================================
        // PANEL IZQUIERDO
        // =========================================

        FondoPanel panelImagen = new FondoPanel(Constants.IMG_CAMION_NEON);

        panelImagen.setLayout(new BorderLayout());

        panelImagen.setOpacidad(0.9f);

        add(panelImagen);

        // =========================================
        // PANEL DERECHO
        // =========================================

        JPanel panelForm = new JPanel();

        panelForm.setBackground(Constants.COLOR_WHITE);

        panelForm.setLayout(new BoxLayout(panelForm, BoxLayout.Y_AXIS));

        panelForm.setBorder(
                BorderFactory.createEmptyBorder(80, 100, 80, 100)
        );

        // =========================================
        // TITULOS
        // =========================================

        JLabel titulo = new JLabel("Bienvenido");

        titulo.setFont(Constants.FONT_TITLE);

        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        titulo.setForeground(Constants.COLOR_DARK);

        JLabel subtitulo = new JLabel(
                "Sistema de Gestión de Flota Hirata 2.0"
        );

        subtitulo.setForeground(Constants.COLOR_GRAY);

        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        subtitulo.setFont(Constants.FONT_LABEL);

        JLabel lblDescripcion = new JLabel(
                "Inicia sesión para continuar"
        );

        lblDescripcion.setForeground(new Color(150, 150, 150));

        lblDescripcion.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblDescripcion.setFont(Constants.FONT_SMALL);

        // =========================================
        // PANEL ENTRADA
        // =========================================

        JPanel panelEntrada = new JPanel();

        panelEntrada.setLayout(
                new BoxLayout(panelEntrada, BoxLayout.Y_AXIS)
        );

        panelEntrada.setOpaque(false);

        panelEntrada.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelEntrada.setMaximumSize(new Dimension(350, 180));

        // =========================================
        // CAMPO USUARIO
        // =========================================

        JPanel panelUsuarioLabel = crearPanelCampo("👤 Usuario");

        JPanel panelUsuario = new JPanel(new BorderLayout());

        panelUsuario.setBackground(Constants.COLOR_LIGHT);

        panelUsuario.setMaximumSize(new Dimension(350, 50));

        panelUsuario.setPreferredSize(new Dimension(350, 50));

        panelUsuario.setBorder(
                BorderFactory.createEmptyBorder(0, 15, 0, 15)
        );

        txtUsuario = new JTextField();

        txtUsuario.setFont(Constants.FONT_REGULAR);

        txtUsuario.setForeground(Color.BLACK);

        txtUsuario.setBackground(Constants.COLOR_LIGHT);

        txtUsuario.setBorder(null);

        txtUsuario.setCaretColor(Color.BLACK);

        panelUsuario.add(txtUsuario, BorderLayout.CENTER);

        // =========================================
        // CAMPO PASSWORD
        // =========================================

        JPanel panelPasswordLabel = crearPanelCampo("🔒 Contraseña");

        JPanel panelPassword = new JPanel(new BorderLayout());

        panelPassword.setBackground(Constants.COLOR_LIGHT);

        panelPassword.setMaximumSize(new Dimension(350, 50));

        panelPassword.setPreferredSize(new Dimension(350, 50));

        panelPassword.setBorder(
                BorderFactory.createEmptyBorder(0, 15, 0, 15)
        );

        txtPassword = new JPasswordField();

        txtPassword.setEchoChar('•');

        txtPassword.setFont(Constants.FONT_REGULAR);

        txtPassword.setBorder(null);

        txtPassword.setBackground(Constants.COLOR_LIGHT);

        txtPassword.setCaretColor(Color.BLACK);

        btnVerPassword = new JButton("👁");

        btnVerPassword.setFocusPainted(false);

        btnVerPassword.setBorder(null);

        btnVerPassword.setBackground(Constants.COLOR_LIGHT);

        btnVerPassword.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        btnVerPassword.setFont(Constants.FONT_REGULAR);

        btnVerPassword.setContentAreaFilled(false);

        btnVerPassword.addActionListener(e -> togglePassword());

        panelPassword.add(txtPassword, BorderLayout.CENTER);

        panelPassword.add(btnVerPassword, BorderLayout.EAST);

        // =========================================
        // BOTON LOGIN
        // =========================================

        btnLogin = new JButton("INICIAR SESIÓN");

        btnLogin.setMaximumSize(new Dimension(350, 55));

        btnLogin.setPreferredSize(new Dimension(350, 55));

        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnLogin.setBackground(Constants.COLOR_PRIMARY);

        btnLogin.setForeground(Constants.COLOR_WHITE);

        btnLogin.setFont(Constants.FONT_BOLD);

        btnLogin.setFocusPainted(false);

        btnLogin.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        btnLogin.setBorder(
                BorderFactory.createEmptyBorder(0, 0, 0, 0)
        );

        btnLogin.setOpaque(true);

        btnLogin.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {

                btnLogin.setBackground(new Color(255, 153, 0));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {

                btnLogin.setBackground(Constants.COLOR_PRIMARY);
            }
        });

        btnLogin.addActionListener(e -> validarLogin());

        txtPassword.addActionListener(e -> validarLogin());

        // =========================================
        // ARMADO FORMULARIO
        // =========================================

        panelEntrada.add(panelUsuarioLabel);

        panelEntrada.add(Box.createVerticalStrut(5));

        panelEntrada.add(panelUsuario);

        panelEntrada.add(Box.createVerticalStrut(15));

        panelEntrada.add(panelPasswordLabel);

        panelEntrada.add(Box.createVerticalStrut(5));

        panelEntrada.add(panelPassword);

        panelForm.add(Box.createVerticalGlue());

        panelForm.add(titulo);

        panelForm.add(Box.createVerticalStrut(8));

        panelForm.add(subtitulo);

        panelForm.add(Box.createVerticalStrut(5));

        panelForm.add(lblDescripcion);

        panelForm.add(Box.createVerticalStrut(50));

        panelForm.add(panelEntrada);

        panelForm.add(Box.createVerticalStrut(30));

        panelForm.add(btnLogin);

        panelForm.add(Box.createVerticalGlue());

        add(panelForm);

        setVisible(true);
    }

    // =========================================
    // PANEL LABELS
    // =========================================

    private JPanel crearPanelCampo(String etiqueta) {

        JPanel panel = new JPanel();

        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));

        panel.setOpaque(false);

        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.setMaximumSize(new Dimension(350, 25));

        JLabel lbl = new JLabel(etiqueta);

        lbl.setFont(Constants.FONT_SMALL);

        lbl.setForeground(Constants.COLOR_DARK);

        panel.add(lbl);

        panel.add(Box.createHorizontalGlue());

        return panel;
    }

    // =========================================
    // MOSTRAR / OCULTAR PASSWORD
    // =========================================

    private void togglePassword() {

        mostrarPassword = !mostrarPassword;

        if (mostrarPassword) {

            txtPassword.setEchoChar((char) 0);

            btnVerPassword.setText("🙈");

        } else {

            txtPassword.setEchoChar('•');

            btnVerPassword.setText("👁");
        }
    }

    // =========================================
    // LOGIN
    // =========================================

    private void validarLogin() {

        String usuario = txtUsuario.getText().trim();

        String password = new String(
                txtPassword.getPassword()
        ).trim();

        if (usuario.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Por favor ingresa tu usuario",
                    "Validación",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Por favor ingresa tu contraseña",
                    "Validación",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        btnLogin.setEnabled(false);

        btnLogin.setText("Verificando...");

        new Thread(() -> {

            try {

                Usuario usuarioAutenticado =
                        usuarioService.autenticar(
                                usuario,
                                password
                        );

                if (usuarioAutenticado != null) {

                    SwingUtilities.invokeLater(() -> {

                        new MainView(usuarioAutenticado);

                        dispose();
                    });

                } else {

                    SwingUtilities.invokeLater(() -> {

                        JOptionPane.showMessageDialog(
                                this,
                                "Usuario o contraseña incorrectos",
                                "Error de Autenticación",
                                JOptionPane.ERROR_MESSAGE
                        );

                        btnLogin.setEnabled(true);

                        btnLogin.setText("INICIAR SESIÓN");
                    });
                }

            } catch (Exception e) {

                SwingUtilities.invokeLater(() -> {

                    JOptionPane.showMessageDialog(
                            this,
                            "Error: " + e.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );

                    btnLogin.setEnabled(true);

                    btnLogin.setText("INICIAR SESIÓN");
                });
            }

        }).start();
    }
}