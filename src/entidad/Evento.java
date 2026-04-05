/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidad;

import datos.ListaDetalleEvento;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author HP
 */
public class Evento {
    private String idevento;
    private String fecha;
    private String duracion;
    private int participantes;
    private int comisarios;
    private ComplejoDeportivo complejo;
    private ListaDetalleEvento LDE;

    public Evento() {
    }

    public Evento(String idevento, String fecha, String duracion, int participantes, int comisarios, ComplejoDeportivo complejo) {
        this.idevento = idevento;
        this.fecha = fecha;
        this.duracion = duracion;
        this.participantes = participantes;
        this.comisarios = comisarios;
        this.complejo = complejo;
        LDE = new ListaDetalleEvento();
    }

    public String getIdevento() {
        return idevento;
    }

    public void setIdevento(String idevento) {
        this.idevento = idevento;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    public int getParticipantes() {
        return participantes;
    }

    public void setParticipantes(int participantes) {
        this.participantes = participantes;
    }

    public int getComisarios() {
        return comisarios;
    }

    public void setComisarios(int comisarios) {
        this.comisarios = comisarios;
    }

    public ComplejoDeportivo getComplejo() {
        return complejo;
    }

    public void setComplejo(ComplejoDeportivo complejo) {
        this.complejo = complejo;
    }

    public ListaDetalleEvento getLDP() {
        return LDE;
    }

    public void setLDP(ListaDetalleEvento LDE) {
        this.LDE = LDE;
    }

    @Override
    public String toString() {
        return "Evento{" + "idevento=" + idevento + ", fecha=" + fecha + ", duracion=" + duracion + ", participantes=" + participantes + ", comisarios=" + comisarios + ", complejo=" + complejo + '}';
    }
    
    public void registrarDetalleEvento(DetalleEvento det)
    {
        LDE.agregar(det);
    }
    
    public void mostrarListaDetalle(DefaultTableModel modelo){
        LDE.mostrar(modelo);
    }
}