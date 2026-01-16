package modelo;

import java.sql.Time;

public class TieneRuta {

    private int id;
    private Time horaSalida;
    private Time horaLlegada;
    private String placa; // FK bus
    private int idRuta;   // FK ruta

    public TieneRuta() {
    }

    public TieneRuta(int id, Time horaSalida, Time horaLlegada, String placa, int idRuta) {
        this.id = id;
        this.horaSalida = horaSalida;
        this.horaLlegada = horaLlegada;
        this.placa = placa;
        this.idRuta = idRuta;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Time getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(Time horaSalida) {
        this.horaSalida = horaSalida;
    }

    public Time getHoraLlegada() {
        return horaLlegada;
    }

    public void setHoraLlegada(Time horaLlegada) {
        this.horaLlegada = horaLlegada;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public int getIdRuta() {
        return idRuta;
    }

    public void setIdRuta(int idRuta) {
        this.idRuta = idRuta;
    }
}
