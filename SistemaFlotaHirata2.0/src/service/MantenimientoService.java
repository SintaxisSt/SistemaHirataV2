// service/MantenimientoService.java
package service;

import dao.MantenimientoDAO;
import model.Mantenimiento;
import java.util.List;

public class MantenimientoService {
    private MantenimientoDAO mantenimientoDAO = new MantenimientoDAO();

    public void registrarMantenimiento(Mantenimiento mantenimiento) throws Exception {
        if (mantenimiento.getCamionId() <= 0) {
            throw new IllegalArgumentException("ID de camión inválido");
        }
        mantenimientoDAO.agregar(mantenimiento);
    }

    public List<Mantenimiento> obtenerTodosMantenimientos() throws Exception {
        return mantenimientoDAO.listarTodos();
    }

    public List<Mantenimiento> obtenerMantenimientosPorCamion(int camionId) throws Exception {
        return mantenimientoDAO.listarPorCamion(camionId);
    }

    public Mantenimiento obtenerMantenimiento(int id) throws Exception {
        return mantenimientoDAO.obtenerPorId(id);
    }

    public void actualizarMantenimiento(Mantenimiento mantenimiento) throws Exception {
        mantenimientoDAO.actualizar(mantenimiento);
    }

    public void eliminarMantenimiento(int id) throws Exception {
        mantenimientoDAO.eliminar(id);
    }

    public int obtenerCantidadMantenimientos() throws Exception {
        return mantenimientoDAO.obtenerCantidadMantenimientos();
    }
}