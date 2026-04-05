/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidad;

/**
 *
 * @author HP
 */
public class ComplejoDeportivo {
    private String idcomplejo;
    private String localizacion;
    private String jefe;
    private String area_ocupada;
    private Sede sede;

    public ComplejoDeportivo() {
    }

    public ComplejoDeportivo(String idcomplejo, String localizacion, String jefe, String area_ocupada, Sede sede) {
        this.idcomplejo = idcomplejo;
        this.localizacion = localizacion;
        this.jefe = jefe;
        this.area_ocupada = area_ocupada;
        this.sede = sede;
    }

    public String getIdcomplejo() {
        return idcomplejo;
    }

    public void setIdcomplejo(String idcomplejo) {
        this.idcomplejo = idcomplejo;
    }

    public String getLocalizacion() {
        return localizacion;
    }

    public void setLocalizacion(String localizacion) {
        this.localizacion = localizacion;
    }

    public String getJefe() {
        return jefe;
    }

    public void setJefe(String jefe) {
        this.jefe = jefe;
    }

    public String getArea_ocupada() {
        return area_ocupada;
    }

    public void setArea_ocupada(String area_ocupada) {
        this.area_ocupada = area_ocupada;
    }

    public Sede getSede() {
        return sede;
    }

    public void setSede(Sede sede) {
        this.sede = sede;
    }

    @Override
    public String toString() {
        return "ComplejoDeportivo{" + "idcomplejo=" + idcomplejo + ", localizacion=" + localizacion + ", jefe=" + jefe + ", area_ocupada=" + area_ocupada + ", sede=" + sede + '}';
    }
}