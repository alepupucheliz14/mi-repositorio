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
public class clsIncidencia implements Serializable {

    private String codigo, problema, docente, hora, ambiente;
    private Date fecha;

    public clsIncidencia() {
        this.codigo = "";
        this.problema = "";
        this.docente = "";
        this.hora = "";
        this.ambiente = "";
        this.fecha = new Date();

    }

    public clsIncidencia(String codigo, String problema, String docente, String hora, String ambiente, Date fecha) {
        this.codigo = codigo;
        this.problema = problema;
        this.docente = docente;
        this.hora = hora;
        this.ambiente = ambiente;
        this.fecha = fecha;
    }

    
           

    /**
     * @return the codigo
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * @param codigo the codigo to set
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /**
     * @return the problema
     */
    public String getProblema() {
        return problema;
    }

    /**
     * @param problema the problema to set
     */
    public void setProblema(String problema) {
        this.problema = problema;
    }

    /**
     * @return the docente
     */
    public String getDocente() {
        return docente;
    }

    /**
     * @param docente the docente to set
     */
    public void setDocente(String docente) {
        this.docente = docente;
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
    @Override
 public String toString() {
        return "Codigo: " + this.codigo + "\n Problema : " + this.problema + "\n Docente : "
                + this.docente + "\n Hora : " + "\n Ambiente : "
                + this.ambiente + this.hora + "\n Fecha: " + this.fecha + "\n";
    }

    /**
     * @return the ambiente
     */
    public String getAmbiente() {
        return ambiente;
    }

    /**
     * @param ambiente the ambiente to set
     */
    public void setAmbiente(String ambiente) {
        this.ambiente = ambiente;
    }
}
