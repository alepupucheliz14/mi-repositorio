/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capa_datos;
 
import capa_logica.clsLaboratorio;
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
public class clsLaboratorioDAO implements Serializable {

    private static ArrayList<clsLaboratorio> datos = new ArrayList<>();

    public static void add(clsLaboratorio objLaboratorio) {
        datos.add(objLaboratorio);
    }

    public static ArrayList obtener() {
        return datos;
    }

    public static void guardarArchivos() {
        try {
            FileOutputStream fos = new FileOutputStream("src//basedatos//laboratorios.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(datos);

            JOptionPane.showMessageDialog(null, "Los laboratorios se guardaron correctamente");
            fos.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public static void recuperarArchivos() {
        try {
            FileInputStream fis = new FileInputStream("src//basedatos//laboratorios.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);
            datos = (ArrayList) (ois.readObject());
            System.out.println("Archivo de laboratorios leido correctamente");
            fis.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public static clsLaboratorio buscar(String codigo) {
        for (clsLaboratorio obj : datos) {
            if (obj.getCodigo().equalsIgnoreCase(codigo)) {
                return obj;
            }

        }
        return null;
    }

    public static boolean eliminar(String codigo) {
        for (clsLaboratorio obj : datos) {
            if (obj.getCodigo().equalsIgnoreCase(codigo)) {
                datos.remove(obj);
                return true;
            }
        }
        return false;
    }

    public static ArrayList<clsLaboratorio> listadoxLaboratorio(String lab) {
        ArrayList<clsLaboratorio> encontrado = new ArrayList<>();
        for (clsLaboratorio obj : datos) {
            if (obj.getNombre().equalsIgnoreCase(lab)) {
                encontrado.add(obj);
            }
        }
        return encontrado;

    }
}
