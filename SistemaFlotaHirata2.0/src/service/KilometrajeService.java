// service/KilometrajeService.java
package service;

import dao.KilometrajeDAO;
import model.Kilometraje;
import java.util.List;

public class KilometrajeService {
    private KilometrajeDAO kilometrajeDAO = new KilometrajeDAO();

    public void registrarKilometraje(Kilometraje kilometraje) throws Exception {
        if (kilometraje.getCamionId() <= 0) {
            throw new IllegalArgumentException("ID de camión inválido");
        }
        if (kilometraje.getKmAgregados() <= 0) {
            throw new IllegalArgumentException("Los km agregados deben ser mayor a 0");
        }
        kilometrajeDAO.agregar(kilometraje);
    }

    public List<Kilometraje> obtenerTodoKilometraje() throws Exception {
        return kilometrajeDAO.listarTodos();
    }

    public List<Kilometraje> obtenerKilometrajePorCamion(int camionId) throws Exception {
        return kilometrajeDAO.listarPorCamion(camionId);
    }

    public Kilometraje obtenerKilometraje(int id) throws Exception {
        return kilometrajeDAO.obtenerPorId(id);
    }

    public void eliminarKilometraje(int id) throws Exception {
        kilometrajeDAO.eliminar(id);
    }

    public int obtenerKmTotalPorCamion(int camionId) throws Exception {
        return kilometrajeDAO.obtenerKmTotalPorCamion(camionId);
    }
}