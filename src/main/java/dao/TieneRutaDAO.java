package dao;

import Modelo.ConexionBD;
import modelo.TieneRuta;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TieneRutaDAO {
    
    /**
     * Insertar nueva asignación ruta-bus
     */
    public boolean insertar(TieneRuta tr) {
        String sql = "INSERT INTO tieneruta (horaSalida, horaLlegada, placa, idRuta) VALUES (?, ?, ?, ?)";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setTime(1, tr.getHoraSalida());
            ps.setTime(2, tr.getHoraLlegada());
            ps.setString(3, tr.getPlaca());
            ps.setInt(4, tr.getIdRuta());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al insertar tieneruta: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Actualizar asignación ruta-bus
     */
    public boolean actualizar(TieneRuta tr) {
        String sql = "UPDATE tieneruta SET horaSalida = ?, horaLlegada = ?, placa = ?, idRuta = ? WHERE id = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setTime(1, tr.getHoraSalida());
            ps.setTime(2, tr.getHoraLlegada());
            ps.setString(3, tr.getPlaca());
            ps.setInt(4, tr.getIdRuta());
            ps.setInt(5, tr.getId());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al actualizar tieneruta: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Eliminar asignación ruta-bus por ID
     */
    public boolean eliminar(int id) {
        String sql = "DELETE FROM tieneruta WHERE id = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al eliminar tieneruta: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Buscar asignación ruta-bus por ID
     */
    public TieneRuta buscarPorId(int id) {
        String sql = "SELECT * FROM tieneruta WHERE id = ?";
        TieneRuta tr = null;
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    tr = new TieneRuta();
                    tr.setId(rs.getInt("id"));
                    tr.setHoraSalida(rs.getTime("horaSalida"));
                    tr.setHoraLlegada(rs.getTime("horaLlegada"));
                    tr.setPlaca(rs.getString("placa"));
                    tr.setIdRuta(rs.getInt("idRuta"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar tieneruta: " + e.getMessage());
        }
        return tr;
    }
    
    /**
     * Listar todas las asignaciones ruta-bus
     */
    public List<TieneRuta> listar() {
        List<TieneRuta> lista = new ArrayList<>();
        String sql = "SELECT * FROM tieneruta";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                TieneRuta tr = new TieneRuta();
                tr.setId(rs.getInt("id"));
                tr.setHoraSalida(rs.getTime("horaSalida"));
                tr.setHoraLlegada(rs.getTime("horaLlegada"));
                tr.setPlaca(rs.getString("placa"));
                tr.setIdRuta(rs.getInt("idRuta"));
                lista.add(tr);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar tieneruta: " + e.getMessage());
        }
        return lista;
    }
}