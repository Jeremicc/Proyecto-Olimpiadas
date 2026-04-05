/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import entidad.ComplejoDeportivo;
import entidad.Sede;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author HP
 */
public class ComplejoDeportivoDAO {
    private Connection cn = null;
    private ResultSet rs = null;
    
    private static ComplejoDeportivoDAO instancia;
    
    public static ComplejoDeportivoDAO getInstancia() {
        if(instancia == null)
            instancia = new ComplejoDeportivoDAO();
        return instancia;
    }
    
    public void insertar(ComplejoDeportivo complejo) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        
        PreparedStatement ps=null;
        
        try {
            String idcomplejo = complejo.getIdcomplejo();
            String localizacion = complejo.getLocalizacion();
            String jefe = complejo.getJefe();
            String area = complejo.getArea_ocupada();
            String idsede = complejo.getSede().getIdsede();
            String sql = "insert into complejo_deportivo (idcomplejo, localizacion, jefe, area_ocupada, idsede) values(?,?,?,?,?)";
            ps = cn.prepareStatement(sql);
            ps.setString(1, idcomplejo);
            ps.setString(2, localizacion);
            ps.setString(3, jefe);
            ps.setString(4, area);
            ps.setString(5, idsede);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public ComplejoDeportivo buscarComplejoDeportivo(String idcomplejo) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        ComplejoDeportivo complejo = null;
        
        try {
            String sql = "select * from complejo_deportivo where idcomplejo = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1,idcomplejo);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                String localizacion = rs.getString("localizacion");
                String jefe = rs.getString("jefe");
                String area = rs.getString("area_ocupada");
                String idsede = rs.getString("idsede");
                Sede sede = SedeDAO.getInstancia().buscarSede(idsede);
                complejo = new ComplejoDeportivo(idcomplejo, localizacion, jefe, area, sede);
            }
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
        return complejo;
    }
    
    public void actualizar(ComplejoDeportivo complejo) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        
        try {
            String idcomplejo = complejo.getIdcomplejo();
            String localizacion = complejo.getLocalizacion();
            String jefe = complejo.getJefe();
            String area = complejo.getArea_ocupada();
            String sql = "update complejo_deportivo set localizacion = ?, jefe = ?, area_ocupada = ? where idcomplejo = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, localizacion);
            ps.setString(2, jefe);
            ps.setString(3, area);
            ps.setString(4, idcomplejo);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public void eliminar(String idcomplejo) throws SQLException {

        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps=null;
        
        try {
            String sql = "delete from complejo_deportivo where idcomplejo = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, idcomplejo);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public void  mostrarComplejoDeportivo(DefaultTableModel modelo) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        String titulos[] = {"idcomplejo","localizacion","jefe","area_ocupada","idsede"};
        modelo.getDataVector().removeAllElements();
        modelo.setColumnIdentifiers(titulos);
        
        try {
            String sql = "select * from complejo_deportivo";
            ps = cn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                String idcomplejo = rs.getString("idcomplejo");
                String localizacion = rs.getString("localizacion");
                String jefe = rs.getString("jefe");
                String area = rs.getString("area_ocupada");
                String idsede = rs.getString("idsede");
                String fila[] = {idcomplejo,localizacion,jefe,area,idsede};
                modelo.addRow(fila);
            }
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public void  mostrarPorLocalizacion(String loc,DefaultTableModel modelo) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        String titulos[] = {"idcomplejo","localizacion","jefe","area_ocupada","idsede"};
        modelo.getDataVector().removeAllElements();
        modelo.setColumnIdentifiers(titulos);

        try {
            String sql = "select * from complejo_deportivo where localizacion like ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, loc+"%");
            rs = ps.executeQuery();
            
            while (rs.next()) {
                String idcomplejo = rs.getString("idcomplejo");
                String localizacion = rs.getString("localizacion");
                String jefe = rs.getString("jefe");
                String area = rs.getString("area_ocupada");
                String idsede = rs.getString("idsede");
                String fila[] = {idcomplejo,localizacion,jefe,area,idsede};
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