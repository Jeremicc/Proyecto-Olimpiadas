/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import entidad.ComplejoDeportivo;
import entidad.Evento;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author HP
 */
public class EventoDAO {
    private Connection cn = null;
    private ResultSet rs = null;
    
    private static EventoDAO instancia;
    
    public static EventoDAO getInstancia() {
        if(instancia == null)
            instancia = new EventoDAO();
        return instancia;
    }
    
    public void insertar(Evento evento) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        
        PreparedStatement ps = null;
        
        try {
            String idevento = evento.getIdevento();
            String fecha = evento.getFecha();
            String duracion = evento.getDuracion();
            int participantes = evento.getParticipantes();
            int comisarios = evento.getComisarios();
            String idcomplejo = evento.getComplejo().getIdcomplejo();
            String sql = "insert into evento (idevento, fecha, duracion, participantes, comisarios, idcomplejo) values(?,?,?,?,?,?)";
            ps = cn.prepareStatement(sql);
            ps.setString(1, idevento);
            ps.setString(2, fecha);
            ps.setString(3, duracion);
            ps.setInt(4, participantes);
            ps.setInt(5, comisarios);
            ps.setString(6, idcomplejo);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public Evento buscarEvento(String idevento) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        Evento evento = null;
        
        try {
            String sql = "select * from evento where idevento = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1,idevento);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                String fecha = rs.getString("fecha");
                String duracion = rs.getString("duracion");
                int participantes = rs.getInt("participantes");
                int comisarios = rs.getInt("comisarios");
                String idcomplejo = rs.getString("idcomplejo");
                ComplejoDeportivo complejo = ComplejoDeportivoDAO.getInstancia().buscarComplejoDeportivo(idcomplejo);
                evento = new Evento(idevento,fecha, duracion, participantes, comisarios, complejo);
            }
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
        return evento;
    }
    
    public void actualizar(Evento evento) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        
        try {
            String idevento = evento.getIdevento();
            String fecha = evento.getFecha();
            String duracion = evento.getDuracion();
            int participantes = evento.getParticipantes();
            int comisarios = evento.getComisarios();
            String sql = "update evento set fecha = ?, duracion = ?, participantes = ?, comisarios = ? where idevento = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, fecha);
            ps.setString(2, duracion);
            ps.setInt(3, participantes);
            ps.setInt(4, comisarios);
            ps.setString(5, idevento);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public void eliminar(String idevento) throws SQLException {

        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps=null;
        
        try {
            String sql = "delete from evento where idevento = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, idevento);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public void  mostrarEvento(DefaultTableModel modelo) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        String titulos[] = {"idevento","fecha","duracion","participantes","comisarios","idcomplejo"};
        modelo.getDataVector().removeAllElements();
        modelo.setColumnIdentifiers(titulos);
        
        try {
            String sql = "select * from evento";
            ps = cn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                String idevento = rs.getString("idevento");
                String fecha = rs.getString("fecha");
                String duracion = rs.getString("duracion");
                int participantes = rs.getInt("participantes");
                int comisarios = rs.getInt("comisarios");
                String idcomplejo = rs.getString("idcomplejo");
                
                String participantesStr = String.valueOf(participantes);
                String comisariosStr = String.valueOf(comisarios);
                String fila[] = {idevento,fecha,duracion,participantesStr,comisariosStr,idcomplejo};
                modelo.addRow(fila);
            }
        } catch (SQLException ex) {
            System.out.println("ERROR: " + ex.getMessage());
        } finally {
            cn.close();
            ps.close();
        }
    }
    
    public void  mostrarPorFecha(String fech,DefaultTableModel modelo) throws SQLException {
        cn = Conexion.getInstancia().miConexion();
        PreparedStatement ps = null;
        String titulos[] = {"idevento","fecha","duracion","participantes","comisarios","idcomplejo"};
        modelo.getDataVector().removeAllElements();
        modelo.setColumnIdentifiers(titulos);

        try {
            String sql = "select * from evento where fecha like ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, fech+"%");
            rs = ps.executeQuery();
            
            while (rs.next()) {
                String idevento = rs.getString("idevento");
                String fecha = rs.getString("fecha");
                String duracion = rs.getString("duracion");
                int participantes = rs.getInt("participantes");
                int comisarios = rs.getInt("comisarios");
                String idcomplejo = rs.getString("idcomplejo");
                
                String participantesStr = String.valueOf(participantes);
                String comisariosStr = String.valueOf(comisarios);
                String fila[] = {idevento,fecha,duracion,participantesStr,comisariosStr,idcomplejo};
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
