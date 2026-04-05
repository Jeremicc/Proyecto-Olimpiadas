/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidad;

/**
 *
 * @author HP
 */
public class Area {
    private String idarea;
    private String descripcion;
    private String localizacion;
    private ComplejoDeportivo complejo;

    public Area() {
    }

    public Area(String idarea, String descripcion, String localizacion, ComplejoDeportivo complejo) {
        this.idarea = idarea;
        this.descripcion = descripcion;
        this.localizacion = localizacion;
        this.complejo = complejo;
    }

    public String getIdarea() {
        return idarea;
    }

    public void setIdarea(String idarea) {
        this.idarea = idarea;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getLocalizacion() {
        return localizacion;
    }

    public void setLocalizacion(String localizacion) {
        this.localizacion = localizacion;
    }

    public ComplejoDeportivo getComplejo() {
        return complejo;
    }

    public void setComplejo(ComplejoDeportivo complejo) {
        this.complejo = complejo;
    }

    @Override
    public String toString() {
        return "Area{" + "idarea=" + idarea + ", descripcion=" + descripcion + ", localizacion=" + localizacion + ", complejo=" + complejo + '}';
    }
}