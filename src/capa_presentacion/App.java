/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package capa_presentacion;

import capa_datos.clsAulaDAO; 
import capa_datos.clsDocenteDAO;
import capa_datos.clsIncidenciaAsignadaDAO;
import capa_datos.clsIncidenciaDAO;
import capa_datos.clsLaboratorioDAO;
import capa_datos.clsTrabajadorDAO; 

/**
 *
 * @author ALEJANDRA
 */
public class App {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        clsAulaDAO.recuperarArchivos();
        clsDocenteDAO.recuperarArchivos();
        clsLaboratorioDAO.recuperarArchivos();
        clsIncidenciaDAO.recuperarArchivos();
        clsIncidenciaAsignadaDAO.recuperarArchivos();
        clsTrabajadorDAO.recuperarArchivos();
        FrmMenuPrincipal obj = new FrmMenuPrincipal();
        obj.setLocationRelativeTo(null);
        obj.setVisible(true);
    }
    
}
