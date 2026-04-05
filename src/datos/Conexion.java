/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import java.sql.*;

/**
 *
 * @author HP
 */
public class Conexion {
    private static Conexion instancia;
    
    public static Conexion getInstancia() {
        if(instancia == null)
            instancia = new Conexion();
        return instancia;
    }
    
    private Conexion() {
    }
    
    public Connection miConexion() {
        Connection cn =null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (ClassNotFoundException e) {
            System.out.println("Error no se puede cargar el driver:" + e.getMessage());
        }

        try {
            
            String url = "jdbc:mysql://localhost:3306/olimpiadas";
            String user = "root";
            String password = "123456";
            cn= DriverManager.getConnection(url, user, password);

        } catch (SQLException e) {
            System.out.println("Error no se establecer la conexion:" + e.getMessage());
        }

        return cn;
    }
}