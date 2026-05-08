package ui.views.admin;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Camion;
import service.CamionService;
import ui.common.BasePanel;
import ui.common.FondoPanel;
import utils.Constants;
import utils.Validations;

public class CamionesView extends BasePanel {

    private DefaultTableModel modeloTabla;
    private JTable tabla;
    private CamionService camionService;

    public CamionesView() {

        camionService = new CamionService();

        setLayout(new BorderLayout());

        FondoPanel fondo = new FondoPanel(Constants.IMG_CAMION_NEON);
        fondo.setLayout(new BorderLayout());

        add(fondo, BorderLayout.CENTER);

        // =========================
        // TABLA
        // =========================

        modeloTabla = new DefaultTableModel(
                new String[]{"ID", "Patente", "Marca", "Modelo", "Kilometraje"},
                0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modeloTabla);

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

        // =========================
        // BOTONES
        // =========================

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelBotones.setOpaque(false);

        JButton btnAgregar = crearBoton("➕ Agregar Camión");
        JButton btnEditar = crearBoton("✏️  Editar");
        JButton btnEliminar = crearBoton("🗑️  Eliminar");

        btnAgregar.setMaximumSize(new Dimension(150, 50));
        btnEditar.setMaximumSize(new Dimension(120, 50));
        btnEliminar.setMaximumSize(new Dimension(120, 50));

        panelBotones.add(btnAgregar);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);

        fondo.add(panelBotones, BorderLayout.SOUTH);

        // =========================
        // EVENTOS
        // =========================

        btnAgregar.addActionListener(e -> agregarCamion());
        btnEditar.addActionListener(e -> editarCamion());
        btnEliminar.addActionListener(e -> eliminarCamion());

        cargarCamiones();
    }

    // =====================================
    // CARGAR CAMIONES
    // =====================================

    private void cargarCamiones() {

        new Thread(() -> {

            try {

                List<Camion> camiones = camionService.obtenerTodosCamiones();

                SwingUtilities.invokeLater(() -> {

                    modeloTabla.setRowCount(0);

                    for (Camion camion : camiones) {

                        modeloTabla.addRow(new Object[]{
                                camion.getId(),
                                camion.getPatente(),
                                camion.getMarca(),
                                camion.getModelo(),
                                camion.getKilometraje()
                        });
                    }
                });

            } catch (Exception e) {

                mostrarError("Error al cargar camiones: " + e.getMessage());
            }

        }).start();
    }

    // =====================================
    // AGREGAR CAMION
    // =====================================

    private void agregarCamion() {

        JTextField patenteTxt = crearTextField("ABC1234");
        JTextField marcaTxt = crearTextField("Toyota");
        JTextField modeloTxt = crearTextField("Hiace");
        JTextField kilometrajeTxt = crearTextField("0");

        Object[] campos = {
                "Patente:", patenteTxt,
                "Marca:", marcaTxt,
                "Modelo:", modeloTxt,
                "Kilometraje:", kilometrajeTxt
        };

        int opcion = JOptionPane.showConfirmDialog(
                this,
                campos,
                "Nuevo Camión",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (opcion == JOptionPane.OK_OPTION) {

            try {

                if (
                        Validations.esVacio(patenteTxt.getText()) ||
                        Validations.esVacio(marcaTxt.getText()) ||
                        Validations.esVacio(modeloTxt.getText())
                ) {

                    mostrarError("Por favor completa todos los campos");
                    return;
                }

                if (!Validations.esNumeroNoNegativo(kilometrajeTxt.getText())) {

                    mostrarError("El kilometraje debe ser un número válido");
                    return;
                }

                Camion camion = new Camion(
                        patenteTxt.getText().trim().toUpperCase(),
                        marcaTxt.getText().trim(),
                        modeloTxt.getText().trim(),
                        Integer.parseInt(kilometrajeTxt.getText().trim())
                );

                camionService.crearCamion(camion);

                mostrarExito("Camión agregado correctamente");

                cargarCamiones();

            } catch (Exception ex) {

                mostrarError("Error: " + ex.getMessage());
            }
        }
    }

    // =====================================
    // EDITAR CAMION
    // =====================================

    private void editarCamion() {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {

            mostrarError("Selecciona un camión para editar");
            return;
        }

        try {

            int id = (int) modeloTabla.getValueAt(fila, 0);

            Camion camion = camionService.obtenerCamion(id);

            JTextField patenteTxt = crearTextField(camion.getPatente());
            JTextField marcaTxt = crearTextField(camion.getMarca());
            JTextField modeloTxt = crearTextField(camion.getModelo());
            JTextField kilometrajeTxt = crearTextField(
                    String.valueOf(camion.getKilometraje())
            );

            Object[] campos = {
                    "Patente:", patenteTxt,
                    "Marca:", marcaTxt,
                    "Modelo:", modeloTxt,
                    "Kilometraje:", kilometrajeTxt
            };

            int opcion = JOptionPane.showConfirmDialog(
                    this,
                    campos,
                    "Editar Camión",
                    JOptionPane.OK_CANCEL_OPTION
            );

            if (opcion == JOptionPane.OK_OPTION) {

                if (
                        Validations.esVacio(patenteTxt.getText()) ||
                        Validations.esVacio(marcaTxt.getText()) ||
                        Validations.esVacio(modeloTxt.getText())
                ) {

                    mostrarError("Por favor completa todos los campos");
                    return;
                }

                if (!Validations.esNumeroNoNegativo(kilometrajeTxt.getText())) {

                    mostrarError("El kilometraje debe ser válido");
                    return;
                }

                camion.setPatente(
                        patenteTxt.getText().trim().toUpperCase()
                );

                camion.setMarca(
                        marcaTxt.getText().trim()
                );

                camion.setModelo(
                        modeloTxt.getText().trim()
                );

                camion.setKilometraje(
                        Integer.parseInt(kilometrajeTxt.getText().trim())
                );

                camionService.actualizarCamion(camion);

                mostrarExito("Camión actualizado correctamente");

                cargarCamiones();
            }

        } catch (Exception ex) {

            mostrarError("Error: " + ex.getMessage());
        }
    }

    // =====================================
    // ELIMINAR CAMION
    // =====================================

    private void eliminarCamion() {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {

            mostrarError("Selecciona un camión para eliminar");
            return;
        }

        int id = (int) modeloTabla.getValueAt(fila, 0);

        int confirmacion = confirmar(
                "¿Estás seguro de eliminar este camión?"
        );

        if (confirmacion == JOptionPane.YES_OPTION) {

            try {

                camionService.eliminarCamion(id);

                mostrarExito("Camión eliminado correctamente");

                cargarCamiones();

            } catch (Exception ex) {

                mostrarError("Error al eliminar: " + ex.getMessage());
            }
        }
    }

    // =====================================
    // TEXTFIELD PERSONALIZADO
    // =====================================

    @Override
    protected JTextField crearTextField(String valor) {

        JTextField txt = new JTextField(valor);

        txt.setPreferredSize(new Dimension(250, 30));

        txt.setFont(Constants.FONT_REGULAR);

        return txt;
    }
}