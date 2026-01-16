package controlador;

import dao.TieneDAO;
import dao.TieneRutaDAO;
import dao.ConductorDAO;
import modelo.Tiene;
import modelo.TieneRuta;
import modelo.Conductor;
import modelo.ConductorEnEspera; // 🔥 IMPORTAR MODELO

import java.sql.Date;
import java.sql.Time;
import java.util.*;

/**
 * Controlador de Asignaciones con Cola de Prioridad
 * 
 * RESPONSABILIDADES:
 * - Gestionar asignaciones de conductores a buses
 * - Gestionar asignaciones de rutas a buses
 * - Mantener cola de prioridad de conductores en espera
 * - Coordinar entre DAO (datos) y Vista (UI)
 */
public class ControladorAsignaciones {
    
    // ========== CAPA DAO (Acceso a datos) ==========
    private TieneDAO tieneDAO;
    private TieneRutaDAO tieneRutaDAO;
    private ConductorDAO conductorDAO;
    
    // ========== COLA DE PRIORIDAD (Lógica de negocio) ==========
    // 🔥 AQUÍ VIVE LA COLA - En el controlador porque es LÓGICA DE NEGOCIO
    private PriorityQueue<ConductorEnEspera> colaConductores;
    
    /**
     * Constructor: Inicializa DAOs y la Cola de Prioridad
     */
    public ControladorAsignaciones() {
        // Inicializar capa de acceso a datos
        this.tieneDAO = new TieneDAO();
        this.tieneRutaDAO = new TieneRutaDAO();
        this.conductorDAO = new ConductorDAO();
        
        // 🔥 Inicializar cola de prioridad (menor timestamp = mayor prioridad)
        this.colaConductores = new PriorityQueue<>();
    }
    
    // ========================================
    // 🔥 MÉTODOS DE COLA DE PRIORIDAD
    // ========================================
    
    /**
     * Agregar conductor a la cola de espera
     */
    public boolean agregarConductorACola(String cedula) {
        Conductor c = conductorDAO.buscarPorCedula(cedula);
        if (c == null) {
            return false;
        }
        
        // Verificar que no esté ya en la cola
        for (ConductorEnEspera ce : colaConductores) {
            if (ce.cedula.equals(cedula)) {
                return false; // Ya está en cola
            }
        }
        
        String nombreCompleto = c.getNombres() + " " + c.getApellidos();
        long timestamp = System.currentTimeMillis();
        
        ConductorEnEspera conductor = new ConductorEnEspera(cedula, nombreCompleto, timestamp);
        colaConductores.offer(conductor);
        
        return true;
    }
    
    /**
     * Obtener el siguiente conductor en la cola (sin removerlo)
     */
    public String verSiguienteConductor() {
        ConductorEnEspera siguiente = colaConductores.peek();
        return siguiente != null ? siguiente.toString() : "No hay conductores en espera";
    }
    
    /**
     * Asignar el siguiente conductor de la cola a un bus
     */
    public boolean asignarSiguienteConductorABus(Date fecha, String placa) {
        ConductorEnEspera siguiente = colaConductores.poll(); // Remover de la cola
        
        if (siguiente == null) {
            return false; // No hay conductores en espera
        }
        
        Tiene t = new Tiene();
        t.setFecha(fecha);
        t.setCedula(siguiente.cedula);
        t.setPlaca(placa);
        
        return tieneDAO.insertar(t);
    }
    
    /**
     * Obtener lista de conductores en espera (ordenados por prioridad)
     */
    public List<String> listarConductoresEnEspera() {
        List<String> lista = new ArrayList<>();
        
        // Crear una copia de la cola para no alterarla
        PriorityQueue<ConductorEnEspera> copia = new PriorityQueue<>(colaConductores);
        
        int posicion = 1;
        while (!copia.isEmpty()) {
            ConductorEnEspera c = copia.poll();
            lista.add(posicion + ". " + c.toString());
            posicion++;
        }
        
        return lista;
    }
    
    /**
     * Obtener cantidad de conductores en espera
     */
    public int cantidadConductoresEnEspera() {
        return colaConductores.size();
    }
    
    /**
     * Limpiar la cola de conductores
     */
    public void limpiarCola() {
        colaConductores.clear();
    }
    
    /**
     * Remover un conductor específico de la cola
     */
    public boolean removerConductorDeCola(String cedula) {
        return colaConductores.removeIf(c -> c.cedula.equals(cedula));
    }
    
    // ========================================
    // MÉTODOS ORIGINALES (mantenidos)
    // ========================================
    
    /**
     * Asignar conductor a bus en una fecha (método manual, sin usar cola)
     */
    public boolean asignarConductorABus(Date fecha, String cedula, String placa) {
        Tiene t = new Tiene();
        t.setFecha(fecha);
        t.setCedula(cedula);
        t.setPlaca(placa);
        return tieneDAO.insertar(t);
    }
    
    /**
     * Eliminar asignación conductor-bus por ID
     */
    public boolean eliminarAsignacionConductor(int id) {
        return tieneDAO.eliminar(id);
    }
    
    public List<Tiene> listarAsignacionesConductorBus() {
        return tieneDAO.listar();
    }
    
    /**
     * Asignar ruta a bus con horario
     */
    public boolean asignarRutaABus(Time horaSalida, Time horaLlegada, String placa, int idRuta) {
        TieneRuta tr = new TieneRuta();
        tr.setHoraSalida(horaSalida);
        tr.setHoraLlegada(horaLlegada);
        tr.setPlaca(placa);
        tr.setIdRuta(idRuta);
        return tieneRutaDAO.insertar(tr);
    }
    
    /**
     * Actualizar asignación ruta-bus
     */
    public boolean actualizarAsignacionRuta(int id, Time horaSalida, Time horaLlegada, String placa, int idRuta) {
        TieneRuta tr = new TieneRuta(id, horaSalida, horaLlegada, placa, idRuta);
        return tieneRutaDAO.actualizar(tr);
    }
    
    /**
     * Eliminar asignación ruta-bus por ID
     */
    public boolean eliminarAsignacionRuta(int id) {
        return tieneRutaDAO.eliminar(id);
    }
    
    public List<TieneRuta> listarAsignacionesRutaBus() {
        return tieneRutaDAO.listar();
    }
}