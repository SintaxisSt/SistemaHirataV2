// ui/views/informatico/InformaticoDashboardView.java
package ui.views.informatico;

import service.EquipoService;
import service.MantenimientoEquipoService;
import service.PiezaService;
import service.SoftwareService;
import ui.common.BasePanel;
import ui.common.FondoPanel;
import utils.Constants;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class InformaticoDashboardView extends BasePanel {
    private JLabel lblEquipos, lblSoftware, lblInventario, lblMantenimientos;
    private EquipoService equipoService;
    private SoftwareService softwareService;
    private PiezaService piezaService;
    private MantenimientoEquipoService mantenimientoService;

    public InformaticoDashboardView() {
        equipoService = new EquipoService();
        softwareService = new SoftwareService();
        piezaService = new PiezaService();
        mantenimientoService = new MantenimientoEquipoService();

        setLayout(new BorderLayout());

        FondoPanel fondo = new FondoPanel(Constants.IMG_CAMION_NEON);
        fondo.setLayout(new BorderLayout());
        add(fondo, BorderLayout.CENTER);

        // Título
        JLabel titulo = new JLabel("Dashboard - Gestión de Equipos e Inventario", JLabel.CENTER);
        titulo.setFont(Constants.FONT_TITLE);
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(new EmptyBorder(25, 10, 25, 10));
        fondo.add(titulo, BorderLayout.NORTH);

        // Panel de tarjetas
        JPanel tarjetas = new JPanel(new GridLayout(2, 2, 20, 20));
        tarjetas.setBorder(new EmptyBorder(40, 40, 40, 40));
        tarjetas.setOpaque(false);

        lblEquipos = new JLabel("0");
        lblSoftware = new JLabel("0");
        lblInventario = new JLabel("0");
        lblMantenimientos = new JLabel("0");

        tarjetas.add(crearTarjeta("💻 Equipos Registrados", lblEquipos));
        tarjetas.add(crearTarjeta("📦 Software Instalados", lblSoftware));
        tarjetas.add(crearTarjeta("🔩 Piezas en Inventario", lblInventario));
        tarjetas.add(crearTarjeta("🔧 Mantenimientos Equipos", lblMantenimientos));

        fondo.add(tarjetas, BorderLayout.CENTER);

        // Panel inferior
        JPanel info = new JPanel(new GridLayout(1, 2, 30, 30));
        info.setBorder(new EmptyBorder(0, 40, 40, 40));
        info.setOpaque(false);

        info.add(crearPanelInfo("Última Actividad",
                "• Equipo actualizado hace 2 hrs\n" +
                "• Software instalado\n" +
                "• Mantenimiento completado"));

        info.add(crearPanelInfo("Estado del Área IT",
                "• Servidores operativos ✓\n" +
                "• Licencias activas ✓\n" +
                "• Inventario completo ✓"));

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
                int equipos = equipoService.obtenerCantidadEquipos();
                int software = softwareService.obtenerCantidadSoftware();
                int piezas = piezaService.obtenerCantidadPiezas();
                int mantenimientos = mantenimientoService.obtenerCantidadMantenimientos();

                SwingUtilities.invokeLater(() -> {
                    lblEquipos.setText(String.valueOf(equipos));
                    lblSoftware.setText(String.valueOf(software));
                    lblInventario.setText(String.valueOf(piezas));
                    lblMantenimientos.setText(String.valueOf(mantenimientos));
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }
}