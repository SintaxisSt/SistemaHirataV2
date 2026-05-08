// service/MantenimientoEquipoService.java
package service;

import dao.MantenimientoEquipoDAO;
import model.MantenimientoEquipo;
import java.util.List;

public class MantenimientoEquipoService {
    private MantenimientoEquipoDAO mantenimientoDAO = new MantenimientoEquipoDAO();

    public void registrarMantenimiento(MantenimientoEquipo mantenimiento) throws Exception {
        if (mantenimiento.getEquipoId() <= 0) {
            throw new IllegalArgumentException("ID de equipo inválido");
        }
        mantenimientoDAO.agregar(mantenimiento);
    }

    public List<MantenimientoEquipo> obtenerTodosMantenimientos() throws Exception {
        return mantenimientoDAO.listarTodos();
    }

    public List<MantenimientoEquipo> obtenerMantenimientosPorEquipo(int equipoId) throws Exception {
        return mantenimientoDAO.listarPorEquipo(equipoId);
    }

    public MantenimientoEquipo obtenerMantenimiento(int id) throws Exception {
        return mantenimientoDAO.obtenerPorId(id);
    }

    public void actualizarMantenimiento(MantenimientoEquipo mantenimiento) throws Exception {
        mantenimientoDAO.actualizar(mantenimiento);
    }

    public void eliminarMantenimiento(int id) throws Exception {
        mantenimientoDAO.eliminar(id);
    }

    public int obtenerCantidadMantenimientos() throws Exception {
        return mantenimientoDAO.obtenerCantidadMantenimientos();
    }
}