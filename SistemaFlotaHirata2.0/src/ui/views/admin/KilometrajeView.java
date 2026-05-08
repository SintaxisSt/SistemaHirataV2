// ui/views/admin/KilometrajeView.java
package ui.views.admin;

import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Camion;
import service.CamionService;
import ui.common.BasePanel;
import ui.common.FondoPanel;
import utils.Constants;
import utils.Validations;

public class KilometrajeView extends BasePanel {
    private DefaultTableModel modelo;
    private JTable tabla;
    private CamionService camionService;

    public KilometrajeView() {
        camionService = new CamionService();

        setLayout(new BorderLayout());

        FondoPanel fondo = new FondoPanel(Constants.IMG_CAMION_NEON);
        fondo.setLayout(new BorderLayout());
        add(fondo, BorderLayout.CENTER);

        // Tabla
        modelo = new DefaultTableModel(
                new String[]{"ID", "Camión", "Patente", "Km Agregados", "Km Total", "Fecha"}, 0) {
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

        JButton btnAgregar = crearBoton("➕ Registrar Km");
        JButton btnEliminar = crearBoton("🗑️ Eliminar");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnEliminar);
        fondo.add(panelBotones, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> registrarKilometraje());
        btnEliminar.addActionListener(e -> eliminarRegistro());

        cargarHistorial();
    }

    private void cargarHistorial() {
        new Thread(() -> {
            try {
                List<Camion> camiones = camionService.obtenerTodosCamiones();
                SwingUtilities.invokeLater(() -> {
                    modelo.setRowCount(0);
                    int contador = 1;
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
                    for (Camion c : camiones) {
                        modelo.addRow(new Object[]{
                                contador++,
                                c.getMarca() + " " + c.getModelo(),
                                c.getPatente(),
                                0,
                                c.getKilometraje(),
                                LocalDateTime.now().format(formatter)
                        });
                    }
                });
            } catch (Exception e) {
                mostrarError("Error al cargar historial: " + e.getMessage());
            }
        }).start();
    }

    private void registrarKilometraje() {
        try {
            List<Camion> camiones = camionService.obtenerTodosCamiones();
            
            JComboBox<Camion> comboCamiones = new JComboBox<>();
            for (Camion c : camiones) {
                comboCamiones.addItem(c);
            }

            JTextField kmAgregados = new JTextField();
            kmAgregados.setPreferredSize(new Dimension(250, 30));

            Object[] campos = {
                    "Camión:", comboCamiones,
                    "Km a registrar:", kmAgregados
            };

            int opcion = JOptionPane.showConfirmDialog(this, campos, 
                    "Registrar Kilometraje", JOptionPane.OK_CANCEL_OPTION);

            if (opcion == JOptionPane.OK_OPTION) {
                if (Validations.esVacio(kmAgregados.getText())) {
                    mostrarError("Ingresa los kilómetros a registrar");
                    return;
                }
                if (!Validations.esNumeroPositivo(kmAgregados.getText())) {
                    mostrarError("Los kilómetros deben ser un número positivo");
                    return;
                }

                Camion camion = (Camion) comboCamiones.getSelectedItem();
                int kmNuevos = Integer.parseInt(kmAgregados.getText());
                
                camion.setKilometraje(camion.getKilometraje() + kmNuevos);
                camionService.actualizarCamion(camion);

                // Verificar si necesita mantenimiento
                if (camion.getKilometraje() > 5000) {
                    JOptionPane.showMessageDialog(this,
                            "⚠️ ALERTA: El camión " + camion.getPatente() + 
                            " supera 5000 km.\nProgramar mantenimiento es recomendado.",
                            "Alerta de Mantenimiento",
                            JOptionPane.WARNING_MESSAGE);
                }

                mostrarExito("Kilometraje registrado correctamente");
                cargarHistorial();
            }
        } catch (Exception e) {
            mostrarError("Error: " + e.getMessage());
        }
    }

    private void eliminarRegistro() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            mostrarError("Selecciona un registro para eliminar");
            return;
        }

        int confirm = confirmar("¿Estás seguro de eliminar este registro?");
        if (confirm == JOptionPane.YES_OPTION) {
            modelo.removeRow(fila);
            mostrarExito("Registro eliminado");
        }
    }
}