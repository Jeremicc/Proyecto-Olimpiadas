/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidad;

/**
 *
 * @author HP
 */
public class Sede {
    private String idsede;
    private double presupuesto;
    private String complejo;

    public Sede() {
    }

    public Sede(String idsede, double presupuesto, String complejo) {
        this.idsede = idsede;
        this.presupuesto = presupuesto;
        this.complejo = complejo;
    }

    public String getIdsede() {
        return idsede;
    }

    public void setIdsede(String idsede) {
        this.idsede = idsede;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(double presupuesto) {
        this.presupuesto = presupuesto;
    }

    public String getComplejo() {
        return complejo;
    }

    public void setComplejo(String complejo) {
        this.complejo = complejo;
    }

    @Override
    public String toString() {
        return "Sede{" + "idsede=" + idsede + ", presupuesto=" + presupuesto + ", complejo=" + complejo + '}';
    }
}