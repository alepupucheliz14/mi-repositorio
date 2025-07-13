/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capa_logica;

import java.io.Serializable;

/**
 *
 * @author ALEJANDRA
 */
public class clsDocente implements Serializable {

    private String codigo, nombre, apellidoMat, apellidoPat, curso;

    public clsDocente() {
        this.codigo = "";
        this.nombre = "";
        this.apellidoMat = "";
        this.apellidoPat = "";
        this.curso = "";
    }

    public clsDocente(String codigo, String nombre, String apellidoMat, String apellidoPat, String curso) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.apellidoMat = apellidoMat;
        this.apellidoPat = apellidoPat;
        this.curso = curso;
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
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the apellidoMat
     */
    public String getApellidoMat() {
        return apellidoMat;
    }

    /**
     * @param apellidoMat the apellidoMat to set
     */
    public void setApellidoMat(String apellidoMat) {
        this.apellidoMat = apellidoMat;
    }

    /**
     * @return the apellidoPat
     */
    public String getApellidoPat() {
        return apellidoPat;
    }

    /**
     * @param apellidoPat the apellidoPat to set
     */
    public void setApellidoPat(String apellidoPat) {
        this.apellidoPat = apellidoPat;
    }

    /**
     * @return the curso
     */
    public String getCurso() {
        return curso;
    }

    /**
     * @param curso the curso to set
     */
    public void setCurso(String curso) {
        this.curso = curso;
    }

    @Override
    public String toString() {
        return "Codigo: " + this.codigo + "\n Nombre: " + this.nombre + "\n Apellidos:  "
                + this.apellidoPat + " " + this.apellidoMat + "\nCurso: " + this.curso + "\n";
    }

}
