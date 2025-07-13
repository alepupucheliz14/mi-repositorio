/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capa_logica;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author ALEJANDRA
 */
public class clsIncidenciaAsignada implements Serializable {

    private String codTrab, codIncidencia, hora;
    private Date fecha;

    public clsIncidenciaAsignada() {
        this.codTrab = "";
        this.hora = "";
        this.codIncidencia = "";
        this.fecha = new Date();
    }

    public clsIncidenciaAsignada(String codTrab, String codIncidencia, String hora, Date fecha) {
        this.codTrab = codTrab;
        this.codIncidencia = codIncidencia;
        this.hora = hora;
        this.fecha = fecha;
    }

    /**
     * @return the codTrab
     */
    public String getCodTrab() {
        return codTrab;
    }

    /**
     * @param codTrab the codTrab to set
     */
    public void setCodTrab(String codTrab) {
        this.codTrab = codTrab;
    }

    /**
     * @return the codIncidencia
     */
    public String getCodIncidencia() {
        return codIncidencia;
    }

    /**
     * @param codIncidencia the codIncidencia to set
     */
    public void setCodIncidencia(String codIncidencia) {
        this.codIncidencia = codIncidencia;
    }

    @Override
    public String toString() {
        return "Codigo Trabajador: " + this.getCodTrab()
                + "\n Codigo Incidencia : " + this.getCodIncidencia()
                + "\n Hora: " +this.hora + "\n Fecha: " + this.getFecha() + "\n";
    }

    /**
     * @return the fecha
     */
    public Date getFecha() {
        return fecha;
    }

    /**
     * @param fecha the fecha to set
     */
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    /**
     * @return the hora
     */
    public String getHora() {
        return hora;
    }

    /**
     * @param hora the hora to set
     */
    public void setHora(String hora) {
        this.hora = hora;
    }

}
