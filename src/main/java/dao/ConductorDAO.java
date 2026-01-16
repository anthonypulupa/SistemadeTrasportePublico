package dao;

import Modelo.ConexionBD;
import modelo.Conductor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConductorDAO {

    public boolean insertar(Conductor c) {
        String sql = "INSERT INTO conductor (cedula, nombres, apellidos, telefono, licencia) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, c.getCedula());
            ps.setString(2, c.getNombres());
            ps.setString(3, c.getApellidos());
            ps.setString(4, c.getTelefono());
            ps.setString(5, c.getLicencia());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al insertar conductor: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Conductor c) {
        String sql = "UPDATE conductor SET nombres = ?, apellidos = ?, telefono = ?, licencia = ? WHERE cedula = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, c.getNombres());
            ps.setString(2, c.getApellidos());
            ps.setString(3, c.getTelefono());
            ps.setString(4, c.getLicencia());
            ps.setString(5, c.getCedula());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al actualizar conductor: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(String cedula) {
        String sql = "DELETE FROM conductor WHERE cedula = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, cedula);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al eliminar conductor: " + e.getMessage());
            return false;
        }
    }

    public Conductor buscarPorCedula(String cedula) {
        String sql = "SELECT * FROM conductor WHERE cedula = ?";
        Conductor c = null;
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, cedula);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    c = new Conductor();
                    c.setCedula(rs.getString("cedula"));
                    c.setNombres(rs.getString("nombres"));
                    c.setApellidos(rs.getString("apellidos"));
                    c.setTelefono(rs.getString("telefono"));
                    c.setLicencia(rs.getString("licencia"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar conductor: " + e.getMessage());
        }
        return c;
    }

    public List<Conductor> listar() {
        List<Conductor> lista = new ArrayList<>();
        String sql = "SELECT * FROM conductor";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Conductor c = new Conductor();
                c.setCedula(rs.getString("cedula"));
                c.setNombres(rs.getString("nombres"));
                c.setApellidos(rs.getString("apellidos"));
                c.setTelefono(rs.getString("telefono"));
                c.setLicencia(rs.getString("licencia"));
                lista.add(c);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar conductores: " + e.getMessage());
        }
        return lista;
    }
}

