package modelo;


public class ConductorEnEspera implements Comparable<ConductorEnEspera> {
    
    public String cedula;
    private String nombreCompleto;
    private long timestampRegistro; // Momento en que entró a la cola
    
    // Constructor vacío
    public ConductorEnEspera() {
    }
    
    // Constructor completo
    public ConductorEnEspera(String cedula, String nombreCompleto, long timestampRegistro) {
        this.cedula = cedula;
        this.nombreCompleto = nombreCompleto;
        this.timestampRegistro = timestampRegistro;
    }
    
    // Getters y Setters
    public String getCedula() {
        return cedula;
    }
    
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }
    
    public String getNombreCompleto() {
        return nombreCompleto;
    }
    
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
    
    public long getTimestampRegistro() {
        return timestampRegistro;
    }
    
    public void setTimestampRegistro(long timestampRegistro) {
        this.timestampRegistro = timestampRegistro;
    }
    
    /**
     * Comparación para ordenamiento en PriorityQueue
     * Menor timestamp = Mayor prioridad (FIFO)
     */
    @Override
    public int compareTo(ConductorEnEspera otro) {
        return Long.compare(this.timestampRegistro, otro.timestampRegistro);
    }
    
    @Override
    public String toString() {
        return cedula + " - " + nombreCompleto;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ConductorEnEspera otro = (ConductorEnEspera) obj;
        return cedula.equals(otro.cedula);
    }
    
    @Override
    public int hashCode() {
        return cedula.hashCode();
    }
}
