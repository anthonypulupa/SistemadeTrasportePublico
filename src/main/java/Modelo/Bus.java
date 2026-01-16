package modelo;

public class Bus {

    private String placa;
    private String estado;
    private int numAsientos;
    private int capacidad;

    public Bus() {
    }

    public Bus(String placa, String estado, int numAsientos, int capacidad) {
        this.placa = placa;
        this.estado = estado;
        this.numAsientos = numAsientos;
        this.capacidad = capacidad;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getNumAsientos() {
        return numAsientos;
    }

    public void setNumAsientos(int numAsientos) {
        this.numAsientos = numAsientos;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
}
