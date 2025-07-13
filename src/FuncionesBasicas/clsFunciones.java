/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FuncionesBasica;

import capa_datos.clsAulaDAO;
import capa_datos.clsDocenteDAO;
import capa_datos.clsIncidenciaDAO;
import capa_datos.clsLaboratorioDAO;
import capa_logica.clsAula;
import capa_logica.clsDocente;
import capa_logica.clsIncidencia;
import capa_logica.clsLaboratorio;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JComboBox;

/**
 *
 * @author ALEJANDRA
 */
public class clsFunciones {

    public static String fechaformateada(Date fecha) {
        SimpleDateFormat sf = new SimpleDateFormat("dd-MM-yyyy");
        return sf.format(fecha);
    }

    public static void ComboPorAula(JComboBox datos) {
        datos.removeAllItems();
        ArrayList<clsAula> aulas = clsAulaDAO.obtener();
        for (clsAula obj : aulas) {
            datos.addItem(obj.getNombre());
        }
    }

    public static void ComboAños(JComboBox datos) {
        datos.removeAllItems();
        ArrayList<clsIncidencia> ind = clsIncidenciaDAO.obtener();

        for (clsIncidencia incidencia : ind) {
            int año = incidencia.getFecha().getYear() + 1900;
            boolean yaExiste = false;

            for (int i = 0; i < datos.getItemCount(); i++) {
                if (Integer.parseInt(datos.getItemAt(i).toString()) == año) {
                    yaExiste = true;
                    break;
                }
            }

            if (!yaExiste) {
                datos.addItem(String.valueOf(año));
            }
        }
    }

    public static void ComboPorLaboratorio(JComboBox datos) {
        datos.removeAllItems();
        ArrayList<clsLaboratorio> labs = clsLaboratorioDAO.obtener();
        for (clsLaboratorio laboratorio : labs) {
            datos.addItem(laboratorio.getNombre());
        }
    }

    public static void ComboPorDocente(JComboBox datos) {
        datos.removeAllItems();
        ArrayList<clsDocente> docs = clsDocenteDAO.obtener();
        for (clsDocente docente : docs) {
            String nombreCompleto = docente.getNombre() + " " + docente.getApellidoPat()
                    + " " + docente.getApellidoMat();

            datos.addItem(nombreCompleto);

        }

    }
}
