package dao;

import Modelo.ConexionBD;
import modelo.Bus;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BusDAO {

    public boolean insertar(Bus bus) {
        String sql = "INSERT INTO bus (placa, estado, numAsientos, capacidad) VALUES (?, ?, ?, ?)";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, bus.getPlaca());
            ps.setString(2, bus.getEstado());
            ps.setInt(3, bus.getNumAsientos());
            ps.setInt(4, bus.getCapacidad());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al insertar bus: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Bus bus) {
        String sql = "UPDATE bus SET estado = ?, numAsientos = ?, capacidad = ? WHERE placa = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, bus.getEstado());
            ps.setInt(2, bus.getNumAsientos());
            ps.setInt(3, bus.getCapacidad());
            ps.setString(4, bus.getPlaca());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al actualizar bus: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(String placa) {
        String sql = "DELETE FROM bus WHERE placa = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, placa);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al eliminar bus: " + e.getMessage());
            return false;
        }
    }

    public Bus buscarPorPlaca(String placa) {
        String sql = "SELECT * FROM bus WHERE placa = ?";
        Bus b = null;
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, placa);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    b = new Bus();
                    b.setPlaca(rs.getString("placa"));
                    b.setEstado(rs.getString("estado"));
                    b.setNumAsientos(rs.getInt("numAsientos"));
                    b.setCapacidad(rs.getInt("capacidad"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar bus: " + e.getMessage());
        }
        return b;
    }

    public List<Bus> listar() {
        List<Bus> lista = new ArrayList<>();
        String sql = "SELECT * FROM bus";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Bus b = new Bus();
                b.setPlaca(rs.getString("placa"));
                b.setEstado(rs.getString("estado"));
                b.setNumAsientos(rs.getInt("numAsientos"));
                b.setCapacidad(rs.getInt("capacidad"));
                lista.add(b);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar buses: " + e.getMessage());
        }
        return lista;
    }
}
