// ui/views/admin/AdminDashboardView.java
package ui.views.admin;

import service.CamionService;
import service.MantenimientoService;
import ui.common.BasePanel;
import ui.common.FondoPanel;
import utils.Constants;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AdminDashboardView extends BasePanel {
    private JLabel lblCamiones, lblKm, lblMantenimientos;
    private CamionService camionService;
    private MantenimientoService mantenimientoService;

    public AdminDashboardView() {
        camionService = new CamionService();
        mantenimientoService = new MantenimientoService();

        setLayout(new BorderLayout());

        FondoPanel fondo = new FondoPanel(Constants.IMG_CAMION_LARGO);
        fondo.setLayout(new BorderLayout());
        add(fondo, BorderLayout.CENTER);

        // Título
        JLabel titulo = new JLabel("Dashboard - Sistema Gestión de Flota Hirata", JLabel.CENTER);
        titulo.setFont(Constants.FONT_TITLE);
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(new EmptyBorder(25, 10, 25, 10));
        fondo.add(titulo, BorderLayout.NORTH);

        // Panel de tarjetas
        JPanel tarjetas = new JPanel(new GridLayout(1, 3, 30, 30));
        tarjetas.setBorder(new EmptyBorder(40, 40, 40, 40));
        tarjetas.setOpaque(false);

        lblCamiones = new JLabel("0");
        lblKm = new JLabel("0 km");
        lblMantenimientos = new JLabel("0");

        tarjetas.add(crearTarjeta("🚛 Camiones Activos", lblCamiones));
        tarjetas.add(crearTarjeta("⛽ Kilómetros Totales", lblKm));
        tarjetas.add(crearTarjeta("🔧 Mantenimientos", lblMantenimientos));

        fondo.add(tarjetas, BorderLayout.CENTER);

        // Panel inferior
        JPanel info = new JPanel(new GridLayout(1, 2, 30, 30));
        info.setBorder(new EmptyBorder(0, 40, 40, 40));
        info.setOpaque(false);

        info.add(crearPanelInfo("Actividad Reciente",
                "• Última actualización: Hace 5 min\n" +
                "• Sistema operativo\n" +
                "• Revisiones en curso"));

        info.add(crearPanelInfo("Estado del Sistema",
                "• Flota operativa ✓\n" +
                "• Base de datos activa ✓\n" +
                "• Conexión estable ✓"));

        fondo.add(info, BorderLayout.SOUTH);

        cargarDatos();

        new Timer(5000, e -> cargarDatos()).start();
    }

    private JPanel crearTarjeta(String titulo, JLabel valor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Constants.COLOR_BACKGROUND_SEMI);
        card.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setForeground(Color.LIGHT_GRAY);
        lblTitulo.setFont(Constants.FONT_LABEL);

        valor.setForeground(Constants.COLOR_BLUE);
        valor.setFont(Constants.FONT_TITLE);

        card.add(lblTitulo, BorderLayout.NORTH);
        card.add(valor, BorderLayout.CENTER);

        return card;
    }

    private JPanel crearPanelInfo(String titulo, String texto) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Constants.COLOR_BACKGROUND_SEMI);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(Constants.FONT_LABEL);
        lblTitulo.setForeground(Color.WHITE);

        JTextArea area = new JTextArea(texto);
        area.setEditable(false);
        area.setOpaque(false);
        area.setForeground(Color.LIGHT_GRAY);
        area.setFont(Constants.FONT_REGULAR);

        panel.add(lblTitulo, BorderLayout.NORTH);
        panel.add(area, BorderLayout.CENTER);

        return panel;
    }

    private void cargarDatos() {
        new Thread(() -> {
            try {
                int camiones = camionService.obtenerCantidadCamiones();
                int km = camionService.obtenerKilometrajeTotalCamiones();
                int mantenimientos = mantenimientoService.obtenerCantidadMantenimientos();

                SwingUtilities.invokeLater(() -> {
                    lblCamiones.setText(String.valueOf(camiones));
                    lblKm.setText(km + " km");
                    lblMantenimientos.setText(String.valueOf(mantenimientos));
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }
}