/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidad;

/**
 *
 * @author HP
 */
public class Comisario {
    private String idcomisario;
    private String nombre;

    public Comisario() {
    }

    public Comisario(String idcomisario, String nombre) {
        this.idcomisario = idcomisario;
        this.nombre = nombre;
    }

    public String getIdcomisario() {
        return idcomisario;
    }

    public void setIdcomisario(String idcomisario) {
        this.idcomisario = idcomisario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Comisario{" + "idcomisario=" + idcomisario + ", nombre=" + nombre + '}';
    }
}