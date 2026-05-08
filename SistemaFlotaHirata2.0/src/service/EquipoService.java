// service/EquipoService.java
package service;

import dao.EquipoDAO;
import model.Equipo;
import java.util.List;

public class EquipoService {
    private EquipoDAO equipoDAO = new EquipoDAO();

    public void crearEquipo(Equipo equipo) throws Exception {
        if (equipo.getNombre() == null || equipo.getNombre().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        equipoDAO.agregar(equipo);
    }

    public List<Equipo> obtenerTodosEquipos() throws Exception {
        return equipoDAO.listarTodos();
    }

    public Equipo obtenerEquipo(int id) throws Exception {
        Equipo equipo = equipoDAO.obtenerPorId(id);
        if (equipo == null) {
            throw new IllegalArgumentException("Equipo no encontrado");
        }
        return equipo;
    }

    public void actualizarEquipo(Equipo equipo) throws Exception {
        equipoDAO.actualizar(equipo);
    }

    public void eliminarEquipo(int id) throws Exception {
        equipoDAO.eliminar(id);
    }

    public int obtenerCantidadEquipos() throws Exception {
        return equipoDAO.obtenerCantidadEquipos();
    }
}