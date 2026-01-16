package dao;

import Modelo.ConexionBD;
import modelo.Ruta;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RutaDAO {

    public boolean insertar(Ruta r) {
        String sql = "INSERT INTO ruta (distancia, nombreRuta, tiempoEstimado) VALUES (?, ?, ?)";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setDouble(1, r.getDistancia());
            ps.setString(2, r.getNombreRuta());
            ps.setString(3, r.getTiempoEstimado());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al insertar ruta: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Ruta r) {
        String sql = "UPDATE ruta SET distancia = ?, nombreRuta = ?, tiempoEstimado = ? WHERE idRuta = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setDouble(1, r.getDistancia());
            ps.setString(2, r.getNombreRuta());
            ps.setString(3, r.getTiempoEstimado());
            ps.setInt(4, r.getIdRuta());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al actualizar ruta: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idRuta) {
        String sql = "DELETE FROM ruta WHERE idRuta = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, idRuta);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al eliminar ruta: " + e.getMessage());
            return false;
        }
    }

    public Ruta buscarPorId(int idRuta) {
        String sql = "SELECT * FROM ruta WHERE idRuta = ?";
        Ruta r = null;
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, idRuta);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    r = new Ruta();
                    r.setIdRuta(rs.getInt("idRuta"));
                    r.setDistancia(rs.getDouble("distancia"));
                    r.setNombreRuta(rs.getString("nombreRuta"));
                    r.setTiempoEstimado(rs.getString("tiempoEstimado"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar ruta: " + e.getMessage());
        }
        return r;
    }

    public List<Ruta> listar() {
        List<Ruta> lista = new ArrayList<>();
        String sql = "SELECT * FROM ruta";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Ruta r = new Ruta();
                r.setIdRuta(rs.getInt("idRuta"));
                r.setDistancia(rs.getDouble("distancia"));
                r.setNombreRuta(rs.getString("nombreRuta"));
                r.setTiempoEstimado(rs.getString("tiempoEstimado"));
                lista.add(r);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar rutas: " + e.getMessage());
        }
        return lista;
    }
}
