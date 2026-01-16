package controlador;

import dao.ConductorDAO;
import modelo.Conductor;
import java.util.List;

public class ControladorConductor {

    private ConductorDAO conductorDAO;

    public ControladorConductor() {
        this.conductorDAO = new ConductorDAO();
    }

    public boolean registrarConductor(String cedula, String nombres, String apellidos,
                                      String telefono, String licencia) {
        Conductor c = new Conductor(cedula, nombres, apellidos, telefono, licencia);
        return conductorDAO.insertar(c);
    }

    public boolean actualizarConductor(String cedula, String nombres, String apellidos,
                                       String telefono, String licencia) {
        Conductor c = new Conductor(cedula, nombres, apellidos, telefono, licencia);
        return conductorDAO.actualizar(c);
    }

    public boolean eliminarConductor(String cedula) {
        return conductorDAO.eliminar(cedula);
    }

    public Conductor buscarConductor(String cedula) {
        return conductorDAO.buscarPorCedula(cedula);
    }

    public List<Conductor> listarConductores() {
        return conductorDAO.listar();
    }
}
