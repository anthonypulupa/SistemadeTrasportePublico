/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author anthony
 */
public class ConexionBD {
    
    // EJEMPLO: si tu base se llama transportepublico
    private static final String URL = "jdbc:mysql://localhost:3306/transportepublico?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";          // cambia si tu usuario es otro
    private static final String PASSWORD = "1345";  // pon tu contraseña

    public static Connection getConexion() throws SQLException {
        // Si usas MySQL moderno, no hace falta Class.forName, pero lo dejamos por si acaso
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            System.out.println("Error al cargar el driver MySQL: " + ex.getMessage());
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
