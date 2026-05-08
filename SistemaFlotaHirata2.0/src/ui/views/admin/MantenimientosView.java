// ui/views/admin/MantenimientosView.java
package ui.views.admin;

import model.Camion;
import model.Mantenimiento;
import service.CamionService;
import service.MantenimientoService;
import ui.common.BasePanel;
import ui.common.FondoPanel;
import utils.Constants;
import utils.Validations;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MantenimientosView extends BasePanel {
    private DefaultTableModel modelo;
    private JTable tabla;
    private CamionService camionService;
    private MantenimientoService mantenimientoService;

    public MantenimientosView() {
        camionService = new CamionService();
        mantenimientoService = new MantenimientoService();

        setLayout(new BorderLayout());

        FondoPanel fondo = new FondoPanel(Constants.IMG_CAMION_NEON);
        fondo.setLayout(new BorderLayout());
        add(fondo, BorderLayout.CENTER);

        // Tabla
        modelo = new DefaultTableModel(
                new String[]{"ID", "Camión", "Tipo", "Descripción", "Fecha"}, 0) {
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

        JButton btnAgregar = crearBoton("➕ Registrar");
        JButton btnEditar = crearBoton("✏️ Editar");
        JButton btnEliminar = crearBoton("🗑️ Eliminar");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        fondo.add(panelBotones, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> registrarMantenimiento());
        btnEditar.addActionListener(e -> editarMantenimiento());
        btnEliminar.addActionListener(e -> eliminarMantenimiento());

        cargarMantenimientos();
    }

    private void cargarMantenimientos() {
        new Thread(() -> {
            try {
                List<Mantenimiento> mantenimientos = mantenimientoService.obtenerTodosMantenimientos();
                Map<Integer, String> mapaCamiones = obtenerMapaCamiones();

                SwingUtilities.invokeLater(() -> {
                    modelo.setRowCount(0);
                    for (Mantenimiento m : mantenimientos) {
                        String patente = mapaCamiones.getOrDefault(m.getCamionId(), "Desconocido");
                        modelo.addRow(new Object[]{
                                m.getId(),
                                patente,
                                m.getTipo(),
                                m.getDescripcion(),
                                m.getFecha()
                        });
                    }
                });
            } catch (Exception e) {
                mostrarError("Error al cargar mantenimientos: " + e.getMessage());
            }
        }).start();
    }

    private Map<Integer, String> obtenerMapaCamiones() throws Exception {
        Map<Integer, String> mapa = new HashMap<>();
        List<Camion> camiones = camionService.obtenerTodosCamiones();
        for (Camion c : camiones) {
            mapa.put(c.getId(), c.getPatente());
        }
        return mapa;
    }

    private void registrarMantenimiento() {
        try {
            List<Camion> camiones = camionService.obtenerTodosCamiones();
            
            JComboBox<Camion> comboCamiones = new JComboBox<>();
            for (Camion c : camiones) {
                comboCamiones.addItem(c);
            }

            JTextField tipo = new JTextField();
            tipo.setPreferredSize(new Dimension(250, 30));
            
            JTextField descripcion = new JTextField();
            descripcion.setPreferredSize(new Dimension(250, 30));

            Object[] campos = {
                    "Camión:", comboCamiones,
                    "Tipo (Preventivo/Correctivo):", tipo,
                    "Descripción:", descripcion
            };

            int opcion = JOptionPane.showConfirmDialog(this, campos,
                    "Registrar Mantenimiento", JOptionPane.OK_CANCEL_OPTION);

            if (opcion == JOptionPane.OK_OPTION) {
                if (Validations.esVacio(tipo.getText()) || Validations.esVacio(descripcion.getText())) {
                    mostrarError("Por favor completa todos los campos");
                    return;
                }

                Camion camion = (Camion) comboCamiones.getSelectedItem();
                Mantenimiento m = new Mantenimiento(
                        camion.getId(),
                        tipo.getText(),
                        descripcion.getText()
                );

                mantenimientoService.registrarMantenimiento(m);
                mostrarExito("Mantenimiento registrado correctamente");
                cargarMantenimientos();
            }
        } catch (Exception e) {
            mostrarError("Error: " + e.getMessage());
        }
    }

    private void editarMantenimiento() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            mostrarError("Selecciona un mantenimiento para editar");
            return;
        }

        try {
            int id = (int) modelo.getValueAt(fila, 0);
            Mantenimiento m = mantenimientoService.obtenerMantenimiento(id);

            JTextField tipo = new JTextField(m.getTipo());
            tipo.setPreferredSize(new Dimension(250, 30));
            
            JTextField descripcion = new JTextField(m.getDescripcion());
            descripcion.setPreferredSize(new Dimension(250, 30));

            Object[] campos = {
                    "Tipo:", tipo,
                    "Descripción:", descripcion
            };

            int opcion = JOptionPane.showConfirmDialog(this, campos,
                    "Editar Mantenimiento", JOptionPane.OK_CANCEL_OPTION);

            if (opcion == JOptionPane.OK_OPTION) {
                m.setTipo(tipo.getText());
                m.setDescripcion(descripcion.getText());
                mantenimientoService.actualizarMantenimiento(m);
                mostrarExito("Mantenimiento actualizado correctamente");
                cargarMantenimientos();
            }
        } catch (Exception e) {
            mostrarError("Error: " + e.getMessage());
        }
    }

    private void eliminarMantenimiento() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            mostrarError("Selecciona un mantenimiento para eliminar");
            return;
        }

        int id = (int) modelo.getValueAt(fila, 0);
        int confirm = confirmar("¿Estás seguro de eliminar este mantenimiento?");

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                mantenimientoService.eliminarMantenimiento(id);
                mostrarExito("Mantenimiento eliminado correctamente");
                cargarMantenimientos();
            } catch (Exception e) {
                mostrarError("Error: " + e.getMessage());
            }
        }
    }
}