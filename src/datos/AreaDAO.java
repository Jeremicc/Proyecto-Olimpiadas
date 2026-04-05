/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import entidad.Area;
import entidad.ComplejoDeportivo;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author HP
 */
public class AreaDAO {
    private Connection cn = null;
    private ResultSet rs = null;
    
    private static AreaDAO instancia;
    
    public static AreaDAO getInstancia() {
        if(instancia == null)
            instancia = new AreaDAO();
        return instancia;
    }
    
    public void insertar(Area area) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        
        PreparedStatement ps = null;
        
        try {
            String idarea = area.getIdarea();
            String descripcion = area.getDescripcion();
            String localizacion = area.getLocalizacion();
            String idcomplejo = area.getComplejo().getIdcomplejo();
            String sql = "insert into area (idarea, descripcion, localizacion, idcomplejo) values(?,?,?,?)";
            ps = cn.prepareStatement(sql);
            ps.setString(1, idarea);
            ps.setString(2, descripcion);
            ps.setString(3, localizacion);
            ps.setString(4, idcomplejo);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public Area buscarArea(String idarea) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        Area area = null;
        
        try {
            String sql = "select * from area where idarea = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1,idarea);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                String descripcion = rs.getString("descripcion");
                String localizacion = rs.getString("localizacion");
                String idcomplejo = rs.getString("idcomplejo");
                ComplejoDeportivo complejo = ComplejoDeportivoDAO.getInstancia().buscarComplejoDeportivo(idcomplejo);
                area = new Area(idarea,descripcion, localizacion, complejo);
            }
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
        return area;
    }
    
    public void actualizar(Area area) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        
        try {
            String idarea = area.getIdarea();
            String descripcion = area.getDescripcion();
            String localizacion = area.getLocalizacion();
            String sql = "update area set descripcion = ?, localizacion = ? where idarea = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, descripcion);
            ps.setString(2, localizacion);
            ps.setString(3, idarea);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public void eliminar(String idarea) throws SQLException {

        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps=null;
        
        try {
            String sql = "delete from area where idarea = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, idarea);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public void  mostrarArea(DefaultTableModel modelo) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        String titulos[] = {"idarea","descripcion","localizacion","idcomplejo"};
        modelo.getDataVector().removeAllElements();
        modelo.setColumnIdentifiers(titulos);
        
        try {
            String sql = "select * from area";
            ps = cn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                String idarea = rs.getString("idarea");
                String descripcion = rs.getString("descripcion");
                String localizacion = rs.getString("localizacion");
                String idcomplejo = rs.getString("idcomplejo");
                String fila[] = {idarea,descripcion,localizacion,idcomplejo};
                modelo.addRow(fila);
            }
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public void  mostrarPorDescripcion(String des,DefaultTableModel modelo) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        String titulos[] = {"idarea","descripcion","localizacion","idcomplejo"};
        modelo.getDataVector().removeAllElements();
        modelo.setColumnIdentifiers(titulos);

        try {
            String sql = "select * from area where descripcion like ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, des+"%");
            rs = ps.executeQuery();
            
            while (rs.next()) {
                String idarea = rs.getString("idarea");
                String descripcion = rs.getString("descripcion");
                String localizacion = rs.getString("localizacion");
                String idcomplejo = rs.getString("idcomplejo");
                String fila[] = {idarea,descripcion,localizacion,idcomplejo};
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