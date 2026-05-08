// ui/views/MainView.java
package ui.views;

import model.Usuario;
import ui.views.admin.*;
import ui.views.informatico.*;

import javax.swing.*;
import utils.Constants;

public class MainView extends JFrame {
    private Usuario usuario;

    public MainView(Usuario usuario) {
        this.usuario = usuario;

        setTitle("Sistema Gestión Hirata - " + usuario.getRol().toUpperCase());
        setSize(Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        inicializarUI();
        setVisible(true);
    }

    private void inicializarUI() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(Constants.FONT_REGULAR);

        if (usuario.getRol().equalsIgnoreCase("admin")) {
            tabs.addTab("📊 Inicio", new AdminDashboardView());
            tabs.addTab("🚛 Camiones", new CamionesView());
            tabs.addTab("⛽ Kilometraje", new KilometrajeView());
            tabs.addTab("🔧 Mantenimientos", new MantenimientosView());
        } else if (usuario.getRol().equalsIgnoreCase("informatico")) {
            tabs.addTab("📊 Inicio", new InformaticoDashboardView());
            tabs.addTab("💻 Equipos", new EquiposView());
            tabs.addTab("📦 Software", new SoftwareView());
            tabs.addTab("🔩 Inventario", new InventarioView());
            tabs.addTab("🔧 Mantenimientos", new MantenimientosEquiposView());
        }

        add(tabs);
    }
}