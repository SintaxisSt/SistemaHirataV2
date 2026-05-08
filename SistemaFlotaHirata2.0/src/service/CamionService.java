// service/CamionService.java
package service;

import dao.CamionDAO;
import model.Camion;
import java.util.List;

public class CamionService {
    private CamionDAO camionDAO = new CamionDAO();

    public void crearCamion(Camion camion) throws Exception {
        if (camion.getPatente() == null || camion.getPatente().isEmpty()) {
            throw new IllegalArgumentException("La patente no puede estar vacía");
        }
        if (camion.getKilometraje() < 0) {
            throw new IllegalArgumentException("El kilometraje no puede ser negativo");
        }
        camionDAO.agregar(camion);
    }

    public List<Camion> obtenerTodosCamiones() throws Exception {
        return camionDAO.listarTodos();
    }

    public Camion obtenerCamion(int id) throws Exception {
        Camion camion = camionDAO.obtenerPorId(id);
        if (camion == null) {
            throw new IllegalArgumentException("Camión no encontrado");
        }
        return camion;
    }

    public void actualizarCamion(Camion camion) throws Exception {
        if (camion.getId() <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        camionDAO.actualizar(camion);
    }

    public void eliminarCamion(int id) throws Exception {
        camionDAO.eliminar(id);
    }

    public int obtenerKilometrajeTotalCamiones() throws Exception {
        return camionDAO.obtenerKilometrajeTotalCamiones();
    }

    public int obtenerCantidadCamiones() throws Exception {
        return camionDAO.obtenerCantidadCamiones();
    }
}