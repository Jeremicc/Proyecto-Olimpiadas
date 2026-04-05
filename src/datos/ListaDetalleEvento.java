/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import entidad.DetalleEvento;
import entidad.Comisario;
import java.util.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author HP
 */
public class ListaDetalleEvento {
    
    private ArrayList<DetalleEvento> L ;

    public ListaDetalleEvento() {
       L = new ArrayList();
    }
    
    public void agregar(DetalleEvento e) {
       L.add(e);
    }

    public int buscar(Comisario e) {
        return L.indexOf(e);
    }

    public void ordenar(Comparator<DetalleEvento> cs) {
        Collections.sort(L,cs);
    }

    public void eliminar(int i) {
        L.remove(i);
    }
    
    public DetalleEvento getElemento(int i) {
        return L.get(i);
    }

    public int getN() {
        return L.size();
    }

    public void inserta(int i, DetalleEvento e) {
        L.add(i,e);
    }

    public void reemplaza(int i, DetalleEvento e) {
        L.set(i,e);
    }

    public ArrayList<DetalleEvento> getL() {
        return L;
    }
    
    public void mostrar(DefaultTableModel modelo) {
        String titulos[] = {"idcomisario","Nombres","Rol"};
        modelo.setColumnIdentifiers(titulos);
        modelo.getDataVector().removeAllElements();
        
        for(int i=0;i<L.size();i++) {
            DetalleEvento x = L.get(i);
            String idcomisario = x.getComisario().getIdcomisario();
            String nombre = x.getComisario().getNombre();
            String rol = x.getRol();
            
            String fila[] = {idcomisario,nombre,rol};
            modelo.addRow(fila);
        }
    }
}