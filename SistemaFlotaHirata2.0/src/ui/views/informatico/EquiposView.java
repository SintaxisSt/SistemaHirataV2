// ui/views/informatico/EquiposView.java
package ui.views.informatico;

import model.Equipo;
import service.EquipoService;
import ui.common.BasePanel;
import ui.common.FondoPanel;
import utils.Constants;
import utils.Validations;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EquiposView extends BasePanel {
    private DefaultTableModel modelo;
    private JTable tabla;
    private EquipoService equipoService;

    public EquiposView() {
        equipoService = new EquipoService();

        setLayout(new BorderLayout());

        FondoPanel fondo = new FondoPanel(Constants.IMG_CAMION_NEON);
        fondo.setLayout(new BorderLayout());
        add(fondo, BorderLayout.CENTER);

        // Tabla
        modelo = new DefaultTableModel(new String[]{"ID", "Nombre", "Tipo", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setFont(Constants.FONT_REGULAR);
        tabla.setRowHeight(30);
        tabla.setBackground(Constants.COLOR_WHITE);
        tabla.setForeground(Constants.COLOR_DARK);
        tabla.setGridColor(new Color(220, 220, 220));
        tabla.setSelectionBackground(Constants.COLOR_PRIMARY);
        tabla.setSelectionForeground(Constants.COLOR_WHITE);
        tabla.getTableHeader().setBackground(Constants.COLOR_DARK);
        tabla.getTableHeader().setForeground(Constants.COLOR_WHITE);
        tabla.getTableHeader().setFont(Constants.FONT_BOLD);
        tabla.getTableHeader().setPreferredSize(new Dimension(0, 35));

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));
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

        btnAgregar.addActionListener(e -> agregarEquipo());
        btnEditar.addActionListener(e -> editarEquipo());
        btnEliminar.addActionListener(e -> eliminarEquipo());

        cargarEquipos();
    }

    private void cargarEquipos() {
        new Thread(() -> {
            try {
                List<Equipo> equipos = equipoService.obtenerTodosEquipos();
                SwingUtilities.invokeLater(() -> {
                    modelo.setRowCount(0);
                    for (Equipo e : equipos) {
                        modelo.addRow(new Object[]{
                                e.getId(),
                                e.getNombre(),
                                e.getTipo(),
                                e.getEstado()
                        });
                    }
                });
            } catch (Exception e) {
                mostrarError("Error al cargar equipos: " + e.getMessage());
            }
        }).start();
    }

    private void agregarEquipo() {
        JTextField nombre = new JTextField();
        nombre.setPreferredSize(new Dimension(250, 30));
        
        JComboBox<String> tipo = new JComboBox<>(new String[]{"PC", "Impresora", "Router", "Switch", "Servidor"});
        
        JComboBox<String> estado = new JComboBox<>(new String[]{"Activo", "Inactivo", "Mantenimiento"});

        Object[] campos = {
                "Nombre:", nombre,
                "Tipo:", tipo,
                "Estado:", estado
        };

        int opcion = JOptionPane.showConfirmDialog(this, campos, "Nuevo Equipo", JOptionPane.OK_CANCEL_OPTION);

        if (opcion == JOptionPane.OK_OPTION) {
            try {
                if (Validations.esVacio(nombre.getText())) {
                    mostrarError("El nombre no puede estar vacío");
                    return;
                }

                Equipo equipo = new Equipo(
                        nombre.getText(),
                        (String) tipo.getSelectedItem(),
                        (String) estado.getSelectedItem()
                );

                equipoService.crearEquipo(equipo);
                mostrarExito("Equipo agregado correctamente");
                cargarEquipos();
            } catch (Exception ex) {
                mostrarError("Error: " + ex.getMessage());
            }
        }
    }

    private void editarEquipo() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            mostrarError("Selecciona un equipo para editar");
            return;
        }

        try {
            int id = (int) modelo.getValueAt(fila, 0);
            Equipo equipo = equipoService.obtenerEquipo(id);

            JTextField nombre = new JTextField(equipo.getNombre());
            nombre.setPreferredSize(new Dimension(250, 30));
            
            JComboBox<String> tipo = new JComboBox<>(new String[]{"PC", "Impresora", "Router", "Switch", "Servidor"});
            tipo.setSelectedItem(equipo.getTipo());
            
            JComboBox<String> estado = new JComboBox<>(new String[]{"Activo", "Inactivo", "Mantenimiento"});
            estado.setSelectedItem(equipo.getEstado());

            Object[] campos = {
                    "Nombre:", nombre,
                    "Tipo:", tipo,
                    "Estado:", estado
            };

            int opcion = JOptionPane.showConfirmDialog(this, campos, "Editar Equipo", JOptionPane.OK_CANCEL_OPTION);

            if (opcion == JOptionPane.OK_OPTION) {
                equipo.setNombre(nombre.getText());
                equipo.setTipo((String) tipo.getSelectedItem());
                equipo.setEstado((String) estado.getSelectedItem());

                equipoService.actualizarEquipo(equipo);
                mostrarExito("Equipo actualizado correctamente");
                cargarEquipos();
            }
        } catch (Exception ex) {
            mostrarError("Error: " + ex.getMessage());
        }
    }

    private void eliminarEquipo() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            mostrarError("Selecciona un equipo para eliminar");
            return;
        }

        int id = (int) modelo.getValueAt(fila, 0);
        int confirm = confirmar("¿Estás seguro de eliminar este equipo?");

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                equipoService.eliminarEquipo(id);
                mostrarExito("Equipo eliminado correctamente");
                cargarEquipos();
            } catch (Exception ex) {
                mostrarError("Error: " + ex.getMessage());
            }
        }
    }
}