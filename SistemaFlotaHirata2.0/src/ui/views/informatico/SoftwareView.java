// ui/views/informatico/SoftwareView.java
package ui.views.informatico;

import model.Equipo;
import model.Software;
import service.EquipoService;
import service.SoftwareService;
import ui.common.BasePanel;
import ui.common.FondoPanel;
import utils.Constants;
import utils.Validations;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class SoftwareView extends BasePanel {
    private DefaultTableModel modelo;
    private JTable tabla;
    private SoftwareService softwareService;
    private EquipoService equipoService;

    public SoftwareView() {
        softwareService = new SoftwareService();
        equipoService = new EquipoService();

        setLayout(new BorderLayout());

        FondoPanel fondo = new FondoPanel(Constants.IMG_CAMION_NEON);
        fondo.setLayout(new BorderLayout());
        add(fondo, BorderLayout.CENTER);

        // Tabla
        modelo = new DefaultTableModel(
                new String[]{"ID", "Nombre", "Versión", "Equipo", "Fecha Instalación"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setFont(Constants.FONT_REGULAR);
        tabla.setRowHeight(25);
        tabla.setBackground(Constants.COLOR_WHITE);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        fondo.add(scroll, BorderLayout.CENTER);

        // Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotones.setOpaque(false);

        JButton btnAgregar = crearBoton("➕ Agregar");
        JButton btnEditar = crearBoton("✏️ Editar");
        JButton btnEliminar = crearBoton("🗑️ Eliminar");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        fondo.add(panelBotones, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> agregarSoftware());
        btnEditar.addActionListener(e -> editarSoftware());
        btnEliminar.addActionListener(e -> eliminarSoftware());

        cargarSoftware();
    }

    private void cargarSoftware() {
        new Thread(() -> {
            try {
                List<Software> software = softwareService.obtenerTodosSoftware();
                List<Equipo> equipos = equipoService.obtenerTodosEquipos();

                SwingUtilities.invokeLater(() -> {
                    modelo.setRowCount(0);
                    for (Software s : software) {
                        String nombreEquipo = equipos.stream()
                                .filter(e -> e.getId() == s.getEquipoId())
                                .map(Equipo::getNombre)
                                .findFirst()
                                .orElse("Desconocido");

                        modelo.addRow(new Object[]{
                                s.getId(),
                                s.getNombre(),
                                s.getVersion(),
                                nombreEquipo,
                                s.getFechaInstalacion()
                        });
                    }
                });
            } catch (Exception e) {
                mostrarError("Error al cargar software: " + e.getMessage());
            }
        }).start();
    }

    private void agregarSoftware() {
        try {
            List<Equipo> equipos = equipoService.obtenerTodosEquipos();
            
            JComboBox<Equipo> comboEquipos = new JComboBox<>();
            for (Equipo e : equipos) {
                comboEquipos.addItem(e);
            }

            JTextField nombre = new JTextField();
            nombre.setPreferredSize(new Dimension(250, 30));
            
            JTextField version = new JTextField();
            version.setPreferredSize(new Dimension(250, 30));

            Object[] campos = {
                    "Equipo:", comboEquipos,
                    "Nombre:", nombre,
                    "Versión:", version
            };

            int opcion = JOptionPane.showConfirmDialog(this, campos, "Nuevo Software", JOptionPane.OK_CANCEL_OPTION);

            if (opcion == JOptionPane.OK_OPTION) {
                if (Validations.esVacio(nombre.getText()) || Validations.esVacio(version.getText())) {
                    mostrarError("Por favor completa todos los campos");
                    return;
                }

                Equipo equipo = (Equipo) comboEquipos.getSelectedItem();
                Software software = new Software(
                        equipo.getId(),
                        nombre.getText(),
                        version.getText()
                );

                softwareService.crearSoftware(software);
                mostrarExito("Software agregado correctamente");
                cargarSoftware();
            }
        } catch (Exception e) {
            mostrarError("Error: " + e.getMessage());
        }
    }

    private void editarSoftware() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            mostrarError("Selecciona un software para editar");
            return;
        }

        try {
            int id = (int) modelo.getValueAt(fila, 0);
            Software software = softwareService.obtenerSoftware(id);

            JTextField nombre = new JTextField(software.getNombre());
            nombre.setPreferredSize(new Dimension(250, 30));
            
            JTextField version = new JTextField(software.getVersion());
            version.setPreferredSize(new Dimension(250, 30));

            Object[] campos = {
                    "Nombre:", nombre,
                    "Versión:", version
            };

            int opcion = JOptionPane.showConfirmDialog(this, campos, "Editar Software", JOptionPane.OK_CANCEL_OPTION);

            if (opcion == JOptionPane.OK_OPTION) {
                software.setNombre(nombre.getText());
                software.setVersion(version.getText());

                softwareService.actualizarSoftware(software);
                mostrarExito("Software actualizado correctamente");
                cargarSoftware();
            }
        } catch (Exception ex) {
            mostrarError("Error: " + ex.getMessage());
        }
    }

    private void eliminarSoftware() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            mostrarError("Selecciona un software para eliminar");
            return;
        }

        int id = (int) modelo.getValueAt(fila, 0);
        int confirm = confirmar("¿Estás seguro de eliminar este software?");

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                softwareService.eliminarSoftware(id);
                mostrarExito("Software eliminado correctamente");
                cargarSoftware();
            } catch (Exception ex) {
                mostrarError("Error: " + ex.getMessage());
            }
        }
    }
}