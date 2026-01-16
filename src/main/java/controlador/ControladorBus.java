package controlador;

import dao.BusDAO;
import modelo.Bus;
import java.util.List;

public class ControladorBus {

    private BusDAO busDAO;

    public ControladorBus() {
        this.busDAO = new BusDAO();
    }

    public boolean registrarBus(String placa, String estado, int numAsientos, int capacidad) {
        Bus b = new Bus(placa, estado, numAsientos, capacidad);
        return busDAO.insertar(b);
    }

    public boolean actualizarBus(String placa, String estado, int numAsientos, int capacidad) {
        Bus b = new Bus(placa, estado, numAsientos, capacidad);
        return busDAO.actualizar(b);
    }

    public boolean eliminarBus(String placa) {
        return busDAO.eliminar(placa);
    }

    public Bus buscarBus(String placa) {
        return busDAO.buscarPorPlaca(placa);
    }

    public List<Bus> listarBuses() {
        return busDAO.listar();
    }
}
