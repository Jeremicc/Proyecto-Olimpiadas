/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import entidad.Comisario;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author HP
 */
public class ComisarioDAO {
    private Connection cn = null;
    private ResultSet rs = null;
    
    private static ComisarioDAO instancia;

    public static ComisarioDAO getInstancia() {
        if(instancia == null)
            instancia = new ComisarioDAO();
        return instancia;
    }
    
    public void insertar(Comisario comisario) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        
        PreparedStatement ps = null;
        
        try {
            String idcomisario = comisario.getIdcomisario();
            String nombre = comisario.getNombre();
            String sql = "insert into comisario (idcomisario, nombre) values(?,?)";
            ps = cn.prepareStatement(sql);
            ps.setString(1, idcomisario);
            ps.setString(2, nombre);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public Comisario buscarComisario(String idcomisario) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        Comisario comisario = null;
        
        try {
            String sql = "select * from comisario where idcomisario = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1,idcomisario);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                String nombre = rs.getString("nombre");
                comisario = new Comisario(idcomisario, nombre);
            }
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
        return comisario;
    }
    
    public void actualizar(Comisario comisario) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        
        try {
            String idcomisario = comisario.getIdcomisario();
            String nombre = comisario.getNombre();
            String sql = "update comisario set nombre = ? where idcomisario = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(2, nombre);
            ps.setString(3, idcomisario);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public void eliminar(String idcomisario) throws SQLException {

        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps=null;
        
        try {
            String sql = "delete from comisario where idcomisario = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, idcomisario);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public void  mostrarComisarios(DefaultTableModel modelo) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        String titulos[] = {"idcomisario","nombre"};
        modelo.getDataVector().removeAllElements();
        modelo.setColumnIdentifiers(titulos);
        
        try {
            String sql = "select * from comisario";
            ps = cn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                String idcomisario = rs.getString("idcomisario");
                String nombre = rs.getString("nombre");
                String fila[] = {idcomisario,nombre};
                modelo.addRow(fila);
            }
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public void  mostrarPorNombre(String nombr,DefaultTableModel modelo) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        String titulos[] = {"idcomisario","nombre"};
        modelo.getDataVector().removeAllElements();
        modelo.setColumnIdentifiers(titulos);

        try {
            String sql = "select * from comisario where nombre like ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, nombr+"%");
            rs = ps.executeQuery();
            
            while (rs.next()) {
                String idcomisario = rs.getString("idcomisario");
                String nombre = rs.getString("nombre");
                String fila[] = {idcomisario,nombre};
                modelo.addRow(fila);
            }
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }  
    }
}
