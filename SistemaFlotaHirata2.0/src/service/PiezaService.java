// service/PiezaService.java
package service;

import dao.PiezaDAO;
import model.Pieza;
import java.util.List;

public class PiezaService {
    private PiezaDAO piezaDAO = new PiezaDAO();

    public void crearPieza(Pieza pieza) throws Exception {
        if (pieza.getNombre() == null || pieza.getNombre().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (pieza.getCantidad() < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        piezaDAO.agregar(pieza);
    }

    public List<Pieza> obtenerTodasPiezas() throws Exception {
        return piezaDAO.listarTodos();
    }

    public Pieza obtenerPieza(int id) throws Exception {
        return piezaDAO.obtenerPorId(id);
    }

    public void actualizarPieza(Pieza pieza) throws Exception {
        piezaDAO.actualizar(pieza);
    }

    public void eliminarPieza(int id) throws Exception {
        piezaDAO.eliminar(id);
    }

    public int obtenerCantidadPiezas() throws Exception {
        return piezaDAO.obtenerCantidadPiezas();
    }
}