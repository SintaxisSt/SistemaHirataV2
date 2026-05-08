// ui/views/informatico/MantenimientosEquiposView.java
package ui.views.informatico;

import model.Equipo;
import model.MantenimientoEquipo;
import service.EquipoService;
import service.MantenimientoEquipoService;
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

public class MantenimientosEquiposView extends BasePanel {
    private DefaultTableModel modelo;
    private JTable tabla;
    private MantenimientoEquipoService mantenimientoService;
    private EquipoService equipoService;

    public MantenimientosEquiposView() {
        mantenimientoService = new MantenimientoEquipoService();
        equipoService = new EquipoService();

        setLayout(new BorderLayout());

        FondoPanel fondo = new FondoPanel(Constants.IMG_CAMION_NEON);
        fondo.setLayout(new BorderLayout());
        add(fondo, BorderLayout.CENTER);

        // Tabla
        modelo = new DefaultTableModel(
                new String[]{"ID", "Equipo", "Tipo", "Descripción", "Fecha", "Estado"}, 0) {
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

        btnAgregar.addActionListener(e -> agregarMantenimiento());
        btnEditar.addActionListener(e -> editarMantenimiento());
        btnEliminar.addActionListener(e -> eliminarMantenimiento());

        cargarMantenimientos();
    }

    private void cargarMantenimientos() {
        new Thread(() -> {
            try {
                List<MantenimientoEquipo> mantenimientos = mantenimientoService.obtenerTodosMantenimientos();
                Map<Integer, String> mapaEquipos = obtenerMapaEquipos();

                SwingUtilities.invokeLater(() -> {
                    modelo.setRowCount(0);
                    for (MantenimientoEquipo m : mantenimientos) {
                        String nombreEquipo = mapaEquipos.getOrDefault(m.getEquipoId(), "Desconocido");
                        modelo.addRow(new Object[]{
                                m.getId(),
                                nombreEquipo,
                                m.getTipo(),
                                m.getDescripcion(),
                                m.getFecha(),
                                m.getEstado()
                        });
                    }
                });
            } catch (Exception e) {
                mostrarError("Error al cargar mantenimientos: " + e.getMessage());
            }
        }).start();
    }

    private Map<Integer, String> obtenerMapaEquipos() throws Exception {
        Map<Integer, String> mapa = new HashMap<>();
        List<Equipo> equipos = equipoService.obtenerTodosEquipos();
        for (Equipo e : equipos) {
            mapa.put(e.getId(), e.getNombre());
        }
        return mapa;
    }

    private void agregarMantenimiento() {
        try {
            List<Equipo> equipos = equipoService.obtenerTodosEquipos();
            
            JComboBox<Equipo> comboEquipos = new JComboBox<>();
            for (Equipo e : equipos) {
                comboEquipos.addItem(e);
            }

            JComboBox<String> tipo = new JComboBox<>(new String[]{"Preventivo", "Correctivo", "Preventivo-Correctivo"});
            
            JTextField descripcion = new JTextField();
            descripcion.setPreferredSize(new Dimension(250, 30));
            
            JTextField fecha = new JTextField(LocalDate.now().toString());
            fecha.setPreferredSize(new Dimension(250, 30));
            
            JComboBox<String> estado = new JComboBox<>(new String[]{"Pendiente", "En Proceso", "Completado"});

            Object[] campos = {
                    "Equipo:", comboEquipos,
                    "Tipo:", tipo,
                    "Descripción:", descripcion,
                    "Fecha (YYYY-MM-DD):", fecha,
                    "Estado:", estado
            };

            int opcion = JOptionPane.showConfirmDialog(this, campos,
                    "Registrar Mantenimiento", JOptionPane.OK_CANCEL_OPTION);

            if (opcion == JOptionPane.OK_OPTION) {
                if (Validations.esVacio(descripcion.getText())) {
                    mostrarError("Por favor completa la descripción");
                    return;
                }
                if (!Validations.esFechaValida(fecha.getText())) {
                    mostrarError("Fecha inválida. Usa formato YYYY-MM-DD");
                    return;
                }

                Equipo equipo = (Equipo) comboEquipos.getSelectedItem();
                MantenimientoEquipo m = new MantenimientoEquipo(
                        equipo.getId(),
                        (String) tipo.getSelectedItem(),
                        descripcion.getText(),
                        LocalDate.parse(fecha.getText())
                );
                m.setEstado((String) estado.getSelectedItem());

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
            MantenimientoEquipo m = mantenimientoService.obtenerMantenimiento(id);

            JComboBox<String> tipo = new JComboBox<>(new String[]{"Preventivo", "Correctivo", "Preventivo-Correctivo"});
            tipo.setSelectedItem(m.getTipo());
            
            JTextField descripcion = new JTextField(m.getDescripcion());
            descripcion.setPreferredSize(new Dimension(250, 30));
            
            JComboBox<String> estado = new JComboBox<>(new String[]{"Pendiente", "En Proceso", "Completado"});
            estado.setSelectedItem(m.getEstado());

            Object[] campos = {
                    "Tipo:", tipo,
                    "Descripción:", descripcion,
                    "Estado:", estado
            };

            int opcion = JOptionPane.showConfirmDialog(this, campos,
                    "Editar Mantenimiento", JOptionPane.OK_CANCEL_OPTION);

            if (opcion == JOptionPane.OK_OPTION) {
                m.setTipo((String) tipo.getSelectedItem());
                m.setDescripcion(descripcion.getText());
                m.setEstado((String) estado.getSelectedItem());

                mantenimientoService.actualizarMantenimiento(m);
                mostrarExito("Mantenimiento actualizado correctamente");
                cargarMantenimientos();
            }
        } catch (Exception ex) {
            mostrarError("Error: " + ex.getMessage());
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
            } catch (Exception ex) {
                mostrarError("Error: " + ex.getMessage());
            }
        }
    }
}