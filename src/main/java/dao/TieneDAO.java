package dao;

import Modelo.ConexionBD;
import modelo.Tiene;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TieneDAO {
    
    /**
     * Insertar nueva asignación conductor-bus
     */
    public boolean insertar(Tiene t) {
        String sql = "INSERT INTO tiene (fecha, cedula, placa) VALUES (?, ?, ?)";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setDate(1, t.getFecha());
            ps.setString(2, t.getCedula());
            ps.setString(3, t.getPlaca());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al insertar asignación tiene: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Actualizar asignación conductor-bus
     */
    public boolean actualizar(Tiene t) {
        String sql = "UPDATE tiene SET fecha = ?, cedula = ?, placa = ? WHERE id = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setDate(1, t.getFecha());
            ps.setString(2, t.getCedula());
            ps.setString(3, t.getPlaca());
            ps.setInt(4, t.getId());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al actualizar asignación tiene: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Eliminar asignación conductor-bus por ID
     */
    public boolean eliminar(int id) {
        String sql = "DELETE FROM tiene WHERE id = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al eliminar asignación tiene: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Buscar asignación por ID
     */
    public Tiene buscarPorId(int id) {
        String sql = "SELECT * FROM tiene WHERE id = ?";
        Tiene t = null;
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    t = new Tiene();
                    t.setId(rs.getInt("id"));
                    t.setFecha(rs.getDate("fecha"));
                    t.setCedula(rs.getString("cedula"));
                    t.setPlaca(rs.getString("placa"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar asignación tiene: " + e.getMessage());
        }
        return t;
    }
    
    /**
     * Listar todas las asignaciones conductor-bus
     */
    public List<Tiene> listar() {
        List<Tiene> lista = new ArrayList<>();
        String sql = "SELECT * FROM tiene";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Tiene t = new Tiene();
                t.setId(rs.getInt("id"));
                t.setFecha(rs.getDate("fecha"));
                t.setCedula(rs.getString("cedula"));
                t.setPlaca(rs.getString("placa"));
                lista.add(t);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar tiene: " + e.getMessage());
        }
        return lista;
    }
}