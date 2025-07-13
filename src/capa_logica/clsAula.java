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
public class clsAula implements Serializable {

    private String nombre, codigo, descripcion;
    private int capacidad;
    private boolean Hablitado;

    public clsAula() {
        this.nombre = "";
        this.codigo = "";
        this.capacidad = 0;
        this.Hablitado = false;
        this.descripcion = "";
    }

    public clsAula(String nombre, String codigo, String descripcion, int capacidad, boolean Hablitado, boolean ambiente) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.capacidad = capacidad;
        this.Hablitado = Hablitado;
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
        return Hablitado;
    }

    /**
     * @param Hablitado the Hablitado to set
     */
    public void setHablitado(boolean Hablitado) {
        this.Hablitado = Hablitado;
    }

    public String devolverHabilitado() {
        if (Hablitado) {
            return "HABILITADO";
        } else {
            return "INHABILITADO";
        }
    }

    @Override
    public String toString() {
        return "Nombre: " + this.nombre + "\n Codigo : " + this.codigo + "\n Descripcion: "
                + this.descripcion + "\n Capacidad : " + this.capacidad + "\nEstado: " + this.Hablitado + "\n";
    }
}
