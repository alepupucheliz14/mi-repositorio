/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capa_datos;

import capa_logica.clsIncidencia;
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
public class clsIncidenciaDAO implements Serializable {

    private static ArrayList<clsIncidencia> datos = new ArrayList<>();

    public static void add(clsIncidencia objIncidencia) {
        datos.add(objIncidencia);
    }

    public static ArrayList obtener() {
        return datos;
    }

    public static void guardarArchivos() {
        try {
            FileOutputStream fos = new FileOutputStream("src//basedatos//incidencias.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(datos);

            JOptionPane.showMessageDialog(null, "Los incidentes se guardaron correctamente");
            fos.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public static void recuperarArchivos() {
        try {
            FileInputStream fis = new FileInputStream("src//basedatos//incidencias.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);
            datos = (ArrayList) (ois.readObject());
            System.out.println("Archivo de incidentes leido correctamente");
            fis.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public static clsIncidencia buscar(String codigo) {
        for (clsIncidencia obj : datos) {
            if (obj.getCodigo().equalsIgnoreCase(codigo)) {
                return obj;
            }

        }
        return null;
    }

    public static boolean eliminar(String codigo) {
        for (clsIncidencia obj : datos) {
            if (obj.getCodigo().equalsIgnoreCase(codigo)) {
                datos.remove(obj);
                return true;
            }
        }
        return false;
    }

    public static ArrayList<clsIncidencia> listarxAmbiente(String ambiente) {
        ArrayList<clsIncidencia> encontrado = new ArrayList<>();
        for (clsIncidencia ind : datos) {  
            if (ind.getAmbiente().equalsIgnoreCase(ambiente)) {
                encontrado.add(ind);
            }
        }
        return encontrado;
        
        
    }
     public static ArrayList<clsIncidencia> listarxDocente(String doc) {
        ArrayList<clsIncidencia> encontrado = new ArrayList<>();
        for (clsIncidencia ind : datos) {  
            if (ind.getDocente().equalsIgnoreCase(doc)) {
                encontrado.add(ind);
            }
        }
        return encontrado;
}
}