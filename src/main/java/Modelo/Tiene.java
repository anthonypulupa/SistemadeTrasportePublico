package modelo;

import java.sql.Date;

public class Tiene {

    private int id;
    private Date fecha;
    private String cedula; // FK conductor
    private String placa;  // FK bus

    public Tiene() {
    }

    public Tiene(int id, Date fecha, String cedula, String placa) {
        this.id = id;
        this.fecha = fecha;
        this.cedula = cedula;
        this.placa = placa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }
}

