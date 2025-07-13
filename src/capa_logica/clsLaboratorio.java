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
public class clsLaboratorio implements Serializable {

    private String nombre, codigo, descripcion;
    private int capacidad;
    private boolean habilitado;

    public clsLaboratorio() {
        this.nombre = "";
        this.codigo = "";
        this.capacidad = 0;
        this.habilitado = false;
        this.descripcion = "";
    }

    public clsLaboratorio(String nombre, String codigo, String descripcion, int capacidad, boolean Hablitado) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.capacidad = capacidad;
        this.habilitado = Hablitado;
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
     * @return the descripcion
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * @param descripcion the descripcion to set
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * @return the capacidad
     */
    public int getCapacidad() {
        return capacidad;
    }

    /**
     * @param capacidad the capacidad to set
     */
    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    /**
     * @return the Hablitado
     */
    public boolean isHablitado() {
        return habilitado;
    }

    /**
     * @param Hablitado the Hablitado to set
     */
    public void setHablitado(boolean Hablitado) {
        this.habilitado = Hablitado;
    }
    
    
    public String devolverHabilitado() {
        if (habilitado) {
            return "HABILITADO";
        } else {
            return "INHABILITADO";
        }
    }
    @Override
 public String toString() {
        return "Nombre: " + this.nombre + "\n Codigo : " + this.codigo + "\n Descripcion: "
                + this.descripcion + "\n Capacidad : " + this.capacidad + "\nEstado: " + this.habilitado + "\n";
    }
}
