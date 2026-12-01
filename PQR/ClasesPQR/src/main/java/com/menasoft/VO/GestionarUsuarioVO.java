/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author diegof
 */
public class GestionarUsuarioVO implements Serializable {
    
    private String nombres;
    private String apellidos;
    private List<RolesVO> rol;
    private String login;
    private String docIdentidad;
    private String estadoActual;
    private String nuevoEstado;
    private String nombreCompleto;
    private String codigo;
    private String descEstadoActual;
    private String descNuevoEstado;
    

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public List<RolesVO> getRol() {
        return rol;
    }

    public void setRol(List<RolesVO> rol) {
        this.rol = rol;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getDocIdentidad() {
        return docIdentidad;
    }

    public void setDocIdentidad(String docIdentidad) {
        this.docIdentidad = docIdentidad;
    }

    public String getEstadoActual() {
        return estadoActual;
    }

    public void setEstadoActual(String estadoActual) {
        this.estadoActual = estadoActual;
    }

    public String getNuevoEstado() {
        return nuevoEstado;
    }

    public void setNuevoEstado(String nuevoEstado) {
        this.nuevoEstado = nuevoEstado;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescEstadoActual() {
        return descEstadoActual;
    }

    public void setDescEstadoActual(String descEstadoActual) {
        this.descEstadoActual = descEstadoActual;
    }

    public String getDescNuevoEstado() {
        return descNuevoEstado;
    }

    public void setDescNuevoEstado(String descNuevoEstado) {
        this.descNuevoEstado = descNuevoEstado;
    }
    
    
    
    
}
