/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidad;

/**
 *
 * @author HP
 */
public class DetalleEvento {
    private Comisario comisario;
    private String rol;

    public DetalleEvento() {
    }

    public DetalleEvento(Comisario comisario, String rol) {
        this.comisario = comisario;
        this.rol = rol;
    }

    public Comisario getComisario() {
        return comisario;
    }

    public void setComisario(Comisario comisario) {
        this.comisario = comisario;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}