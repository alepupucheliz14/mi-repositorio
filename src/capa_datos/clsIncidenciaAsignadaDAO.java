/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capa_datos;

import capa_logica.clsIncidenciaAsignada;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author ALEJANDRA
 */
public class clsIncidenciaAsignadaDAO implements Serializable{
    public static ArrayList <clsIncidenciaAsignada> datos = new ArrayList<>();
    
    public static void add (clsIncidenciaAsignada objAsig){
        datos.add(objAsig);
    }
    
    public static ArrayList obtener(){
        return datos;
    }
    
    public static void guardarArchivos(){
        try {
            FileOutputStream fos = new FileOutputStream("src//basedatos//IncidenciasAsignadas.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(datos);
            
            JOptionPane.showMessageDialog(null, "Los incidentes asignados se han guardado correctamente");
            fos.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public static void recuperarArchivos(){
        try {
            FileInputStream fis = new FileInputStream("src//basedatos//IncidenciasAsignadas.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);
           
            datos = (ArrayList)(ois.readObject());
            System.out.println("Archivo de incidencias asignadas leido correctamente");
            fis.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    public static clsIncidenciaAsignada buscar(String codigo) {
        for (clsIncidenciaAsignada obj : datos) {
            if (obj.getCodIncidencia().equalsIgnoreCase(codigo)) {
                return obj;
            }

        }
        return null;
    }

    public static boolean eliminar(String codInd, String codTrab) {
        for (clsIncidenciaAsignada obj : datos) {
            if (obj.getCodIncidencia().equalsIgnoreCase(codInd)&& obj.getCodTrab().equalsIgnoreCase(codTrab)) {
                datos.remove(obj);
                return true;
            }
        }
        return false;
    }
}
