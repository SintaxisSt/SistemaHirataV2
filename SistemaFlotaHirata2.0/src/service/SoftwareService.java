// service/SoftwareService.java
package service;

import dao.SoftwareDAO;
import model.Software;
import java.util.List;

public class SoftwareService {
    private SoftwareDAO softwareDAO = new SoftwareDAO();

    public void crearSoftware(Software software) throws Exception {
        if (software.getNombre() == null || software.getNombre().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        softwareDAO.agregar(software);
    }

    public List<Software> obtenerTodosSoftware() throws Exception {
        return softwareDAO.listarTodos();
    }

    public List<Software> obtenerSoftwarePorEquipo(int equipoId) throws Exception {
        return softwareDAO.listarPorEquipo(equipoId);
    }

    public Software obtenerSoftware(int id) throws Exception {
        return softwareDAO.obtenerPorId(id);
    }

    public void actualizarSoftware(Software software) throws Exception {
        softwareDAO.actualizar(software);
    }

    public void eliminarSoftware(int id) throws Exception {
        softwareDAO.eliminar(id);
    }

    public int obtenerCantidadSoftware() throws Exception {
        return softwareDAO.obtenerCantidadSoftware();
    }
}