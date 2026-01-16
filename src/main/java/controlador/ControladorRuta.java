package controlador;

import dao.RutaDAO;
import modelo.Ruta;
import java.util.List;

public class ControladorRuta {

    private RutaDAO rutaDAO;

    public ControladorRuta() {
        this.rutaDAO = new RutaDAO();
    }

    public boolean registrarRuta(double distancia, String nombreRuta, String tiempoEstimado) {
        Ruta r = new Ruta();
        r.setDistancia(distancia);
        r.setNombreRuta(nombreRuta);
        r.setTiempoEstimado(tiempoEstimado);
        return rutaDAO.insertar(r);
    }

    public boolean actualizarRuta(int idRuta, double distancia, String nombreRuta, String tiempoEstimado) {
        Ruta r = new Ruta(idRuta, distancia, nombreRuta, tiempoEstimado);
        return rutaDAO.actualizar(r);
    }

    public boolean eliminarRuta(int idRuta) {
        return rutaDAO.eliminar(idRuta);
    }

    public Ruta buscarRuta(int idRuta) {
        return rutaDAO.buscarPorId(idRuta);
    }

    public List<Ruta> listarRutas() {
        return rutaDAO.listar();
    }
}
