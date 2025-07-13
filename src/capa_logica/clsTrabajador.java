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
public class clsTrabajador implements Serializable {

    private String codigo, nombre, apellidoMatt, apellidoPat, cargo;

    public clsTrabajador() {
        this.codigo = "";
        this.nombre = "";
        this.apellidoMatt = "";
        this.apellidoPat = "";
        this.cargo = "";
    }

    public clsTrabajador(String codigo, String nombre, String apellidoMatt, String apellidoPat, String cargo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.apellidoMatt = apellidoMatt;
        this.apellidoPat = apellidoPat;
        this.cargo = cargo;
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
     * @return the apellidoMatt
     */
    public String getApellidoMatt() {
        return apellidoMatt;
    }

    /**
     * @param apellidoMatt the apellidoMatt to set
     */
    public void setApellidoMatt(String apellidoMatt) {
        this.apellidoMatt = apellidoMatt;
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
     * @return the cargo
     */
    public String getCargo() {
        return cargo;
    }

    /**
     * @param cargo the cargo to set
     */
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String toString() {
        return "Codigo: " + this.codigo + "\n Nombre: " + this.nombre + "\n Apellidos:  "
                + this.apellidoPat + " " + this.apellidoMatt + "\nCargo: " + this.cargo + "\n";
    }
}
