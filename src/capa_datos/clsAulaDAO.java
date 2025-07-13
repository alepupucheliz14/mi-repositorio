/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capa_datos;

import capa_logica.clsAula;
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
public class clsAulaDAO implements Serializable {

    private static ArrayList<clsAula> datos = new ArrayList<>();

    public static void add(clsAula objAula) {
        datos.add(objAula);
    }

    public static ArrayList obtener() {
        return datos;
    }

    public static void guardarArchivos() {
        try {
            FileOutputStream fos = new FileOutputStream("src//basedatos//aulas.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(datos);

            JOptionPane.showMessageDialog(null, "Las aulas se guardaron correctamente");
            fos.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public static void recuperarArchivos() {
        try {
            FileInputStream fis = new FileInputStream("src//basedatos//aulas.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);
            datos = (ArrayList) (ois.readObject());
            System.out.println("Archivo de aulas leido correctamente");
            fis.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public static clsAula buscar(String codigo) {
        for (clsAula obj : datos) {
            if (obj.getCodigo().equalsIgnoreCase(codigo)) {
                return obj;
            }

        }
        return null;
    }

    public static boolean eliminar(String codigo) {
        for (clsAula obj : datos) {
            if (obj.getCodigo().equalsIgnoreCase(codigo)) {
                datos.remove(obj);
                return true;
            }
        }
        return false;
    }

    public static ArrayList<clsAula> listadoxAula(String aula) {
        ArrayList<clsAula> encontrado = new ArrayList<>();
        for (clsAula obj : datos) {
            if (obj.getNombre().equalsIgnoreCase(aula)) {
                encontrado.add(obj); 
            }
        }
        return encontrado;

    }
}
