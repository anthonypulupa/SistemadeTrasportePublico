package modelo;

public class Ruta {

    private int idRuta;
    private double distancia;
    private String nombreRuta;
    private String tiempoEstimado;

    public Ruta() {
    }

    public Ruta(int idRuta, double distancia, String nombreRuta, String tiempoEstimado) {
        this.idRuta = idRuta;
        this.distancia = distancia;
        this.nombreRuta = nombreRuta;
        this.tiempoEstimado = tiempoEstimado;
    }

    public int getIdRuta() {
        return idRuta;
    }

    public void setIdRuta(int idRuta) {
        this.idRuta = idRuta;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public String getNombreRuta() {
        return nombreRuta;
    }

    public void setNombreRuta(String nombreRuta) {
        this.nombreRuta = nombreRuta;
    }

    public String getTiempoEstimado() {
        return tiempoEstimado;
    }

    public void setTiempoEstimado(String tiempoEstimado) {
        this.tiempoEstimado = tiempoEstimado;
    }
}

