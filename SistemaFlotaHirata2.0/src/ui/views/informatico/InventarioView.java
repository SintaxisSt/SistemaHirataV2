// ui/views/informatico/InventarioView.java
package ui.views.informatico;

import model.Pieza;
import service.PiezaService;
import ui.common.BasePanel;
import ui.common.FondoPanel;
import utils.Constants;
import utils.Validations;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class InventarioView extends BasePanel {
    private DefaultTableModel modelo;
    private JTable tabla;
    private PiezaService piezaService;

    public InventarioView() {
        piezaService = new PiezaService();

        setLayout(new BorderLayout());

        FondoPanel fondo = new FondoPanel(Constants.IMG_CAMION_NEON);
        fondo.setLayout(new BorderLayout());
        add(fondo, BorderLayout.CENTER);

        // Tabla
        modelo = new DefaultTableModel(new String[]{"ID", "Nombre", "Cantidad", "Ubicación"}, 0) {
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

        btnAgregar.addActionListener(e -> agregarPieza());
        btnEditar.addActionListener(e -> editarPieza());
        btnEliminar.addActionListener(e -> eliminarPieza());

        cargarPiezas();
    }

    private void cargarPiezas() {
        new Thread(() -> {
            try {
                List<Pieza> piezas = piezaService.obtenerTodasPiezas();
                SwingUtilities.invokeLater(() -> {
                    modelo.setRowCount(0);
                    for (Pieza p : piezas) {
                        modelo.addRow(new Object[]{
                                p.getId(),
                                p.getNombre(),
                                p.getCantidad(),
                                p.getUbicacion()
                        });
                    }
                });
            } catch (Exception e) {
                mostrarError("Error al cargar piezas: " + e.getMessage());
            }
        }).start();
    }

    private void agregarPieza() {
        JTextField nombre = new JTextField();
        nombre.setPreferredSize(new Dimension(250, 30));
        
        JTextField cantidad = new JTextField();
        cantidad.setPreferredSize(new Dimension(250, 30));
        
        JTextField ubicacion = new JTextField();
        ubicacion.setPreferredSize(new Dimension(250, 30));

        Object[] campos = {
                "Nombre:", nombre,
                "Cantidad:", cantidad,
                "Ubicación:", ubicacion
        };

        int opcion = JOptionPane.showConfirmDialog(this, campos, "Nueva Pieza", JOptionPane.OK_CANCEL_OPTION);

        if (opcion == JOptionPane.OK_OPTION) {
            try {
                if (Validations.esVacio(nombre.getText()) || Validations.esVacio(ubicacion.getText())) {
                    mostrarError("Por favor completa todos los campos");
                    return;
                }
                if (!Validations.esNumeroNoNegativo(cantidad.getText())) {
                    mostrarError("La cantidad debe ser un número válido");
                    return;
                }

                Pieza pieza = new Pieza(
                        nombre.getText(),
                        Integer.parseInt(cantidad.getText()),
                        ubicacion.getText()
                );

                piezaService.crearPieza(pieza);
                mostrarExito("Pieza agregada correctamente");
                cargarPiezas();
            } catch (Exception ex) {
                mostrarError("Error: " + ex.getMessage());
            }
        }
    }

    private void editarPieza() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            mostrarError("Selecciona una pieza para editar");
            return;
        }

        try {
            int id = (int) modelo.getValueAt(fila, 0);
            Pieza pieza = piezaService.obtenerPieza(id);

            JTextField nombre = new JTextField(pieza.getNombre());
            nombre.setPreferredSize(new Dimension(250, 30));
            
            JTextField cantidad = new JTextField(String.valueOf(pieza.getCantidad()));
            cantidad.setPreferredSize(new Dimension(250, 30));
            
            JTextField ubicacion = new JTextField(pieza.getUbicacion());
            ubicacion.setPreferredSize(new Dimension(250, 30));

            Object[] campos = {
                    "Nombre:", nombre,
                    "Cantidad:", cantidad,
                    "Ubicación:", ubicacion
            };

            int opcion = JOptionPane.showConfirmDialog(this, campos, "Editar Pieza", JOptionPane.OK_CANCEL_OPTION);

            if (opcion == JOptionPane.OK_OPTION) {
                pieza.setNombre(nombre.getText());
                pieza.setCantidad(Integer.parseInt(cantidad.getText()));
                pieza.setUbicacion(ubicacion.getText());

                piezaService.actualizarPieza(pieza);
                mostrarExito("Pieza actualizada correctamente");
                cargarPiezas();
            }
        } catch (Exception ex) {
            mostrarError("Error: " + ex.getMessage());
        }
    }

    private void eliminarPieza() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            mostrarError("Selecciona una pieza para eliminar");
            return;
        }

        int id = (int) modelo.getValueAt(fila, 0);
        int confirm = confirmar("¿Estás seguro de eliminar esta pieza?");

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                piezaService.eliminarPieza(id);
                mostrarExito("Pieza eliminada correctamente");
                cargarPiezas();
            } catch (Exception ex) {
                mostrarError("Error: " + ex.getMessage());
            }
        }
    }
}