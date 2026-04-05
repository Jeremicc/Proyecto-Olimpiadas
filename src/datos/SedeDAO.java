/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import entidad.Sede;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author HP
 */
public class SedeDAO {
    private Connection cn = null;
    private ResultSet rs = null;
    
    private static SedeDAO instancia;

    public static SedeDAO getInstancia() {
        if(instancia == null)
            instancia = new SedeDAO();
        return instancia;
    }
    
    public void insertar(Sede sede) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        
        PreparedStatement ps = null;
        
        try {
            String idautor = sede.getIdsede();
            double presupuesto = sede.getPresupuesto();
            String complejo = sede.getComplejo();
            String sql = "insert into sede (idsede, presupuesto, complejo) values(?,?,?)";
            ps = cn.prepareStatement(sql);
            ps.setString(1, idautor);
            ps.setDouble(2, presupuesto);
            ps.setString(3, complejo);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public Sede buscarSede(String idsede) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        Sede sede = null;
        
        try {
            String sql = "select * from sede where idsede = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1,idsede);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                double presupuesto = rs.getDouble("presupuesto");
                String complejo = rs.getString("complejo");
                sede = new Sede(idsede, presupuesto, complejo);
            }
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
        return sede;
    }
    
    public void actualizar(Sede sede) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        
        try {
            String idsede = sede.getIdsede();
            double presupuesto = sede.getPresupuesto();
            String complejo = sede.getComplejo();
            String sql = "update sede set presupuesto = ?, complejo = ? where idsede = ?";
            ps = cn.prepareStatement(sql);
            ps.setDouble(1, presupuesto);
            ps.setString(2, complejo);
            ps.setString(3, idsede);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public void eliminar(String idsede) throws SQLException {

        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps=null;
        
        try {
            String sql = "delete from sede where idsede = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, idsede);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public void  mostrarSedes(DefaultTableModel modelo) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        String titulos[] = {"idsede","presupuesto","complejo"};
        modelo.getDataVector().removeAllElements();
        modelo.setColumnIdentifiers(titulos);
        
        try {
            String sql = "select * from sede";
            ps = cn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                String idsede = rs.getString("idsede");
                double presupuesto = rs.getDouble("presupuesto");
                String complejo = rs.getString("complejo");
                
                String presupuestoStr = String.valueOf(presupuesto);
                
                String fila[] = {idsede,presupuestoStr,complejo};
                modelo.addRow(fila);
            }
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public void  mostrarPorComplejo(String com,DefaultTableModel modelo) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        String titulos[] = {"idseder","presupuesto","complejo"};
        modelo.getDataVector().removeAllElements();
        modelo.setColumnIdentifiers(titulos);

        try {
            String sql = "select * from sede where complejo like ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, com+"%");
            rs = ps.executeQuery();
            
            while (rs.next()) {
                String idsede = rs.getString("idsede");
                double presupuesto = rs.getDouble("presupuesto");
                String complejo = rs.getString("complejo");
                
                String presupuestoStr = String.valueOf(presupuesto);
                
                String fila[] = {idsede,presupuestoStr,complejo};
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