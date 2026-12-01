/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;
import java.util.Date;

/**
 * Clase que representa los susarios creados en comercial que serán utilizados 
 * por el Sistema de PQR
 * @author Marlon Iván Gualdrón Díaz
 */
public class UsuariosVO implements Serializable {

    private static final long serialVersionUID = 1L;
    
    /**
     * Nombre de usuario para acceder a la solución
     */
    private String codigo;
    /**
     * Nombre real del usuario
     */
    private String nombre;
    /**
     * Contraseña del sistema
     */
    private String clave;
    /**
     * Estado del usuario S: activo N: inactivo
     */
    private char estado;
    /**
     * Indicador de usuario si esta habilidato o no
     */
    private char habilitado;
    /**
     * Fecha en la cual expira la contraseña y debe sr cambiada
     */
    private Date fechaVence;
    
    private String cedula;
    /**
     * Contiene la clave anterior para su respectiva verificacion
     */
    private String claveAnterior;
    
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public char getEstado() {
        return estado;
    }

    public void setEstado(char estado) {
        this.estado = estado;
    }

    public char getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(char habilitado) {
        this.habilitado = habilitado;
    }

    public Date getFechaVence() {
        return fechaVence;
    }

    public void setFechaVence(Date fechaVence) {
        this.fechaVence = fechaVence;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getClaveAnterior() {
        return claveAnterior;
    }

    public void setClaveAnterior(String claveAnterior) {
        this.claveAnterior = claveAnterior;
    }
    
    
    
}
