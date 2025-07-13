/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capa_datos;

import capa_logica.clsDocente;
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
public class clsDocenteDAO implements Serializable {

    private static ArrayList<clsDocente> datos = new ArrayList<>();

    public static void add(clsDocente objDocente) {
        datos.add(objDocente);
    }

    public static ArrayList obtener() {
        return datos;
    }

    public static void guardarArchivos() {
        try {
            FileOutputStream fos = new FileOutputStream("src//basedatos//docentes.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(datos);

            JOptionPane.showMessageDialog(null, "Los docentes se guardaron correctamente");
            fos.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public static void recuperarArchivos() {
        try {
            FileInputStream fis = new FileInputStream("src//basedatos//docentes.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);
            datos = (ArrayList) (ois.readObject());
            System.out.println("Archivo de docentes leido correctamente");
            fis.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public static clsDocente buscar(String codigo) {
        for (clsDocente obj : datos) {
            if (obj.getCodigo().equalsIgnoreCase(codigo)) {
                return obj;
            }

        }
        return null;
    }

    public static boolean eliminar(String codigo) {
        for (clsDocente obj : datos) {
            if (obj.getCodigo().equalsIgnoreCase(codigo)) {
                datos.remove(obj);
                return true;
            }
        }
        return false;
    }

    public static ArrayList<clsDocente> listadoxDocente(String doc) {
        ArrayList<clsDocente> encontrado = new ArrayList<>();
        for (clsDocente obj : datos) {
            String nombreCompleto = obj.getNombre() + " " + obj.getApellidoPat() + " " + obj.getApellidoMat();
            if (nombreCompleto.equalsIgnoreCase(doc)) {
                encontrado.add(obj);
            }
        }
        return encontrado;
    }
}
