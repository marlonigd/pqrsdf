/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;
import java.util.Date;

/**
 * clase que representa los datos del usuario en las pantallas de la solucion,
 * un objeto de esta clase se guarda en el objeto de sesion para cada usuario
 * que ingresa al sistema.
 *
 * @author diegof
 */
public class UsuarioVO implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    private String codigoUsuario;
    private String nombreUsuario;
    private String contrasenaUsuario;
    private String email;
    private String nuevaContraseña;
    private String repiteContraseña;
    private String nombres;
    private String apellidos;
    private String cedula;
    private String direccion;
    private String telefono;
    private String celular;
    private int rol;
    private String nombreRol;
    private boolean activo;
    private String nombreActivo;
    private boolean vacaciones;
    private String nombreVacaciones;
    private boolean incapacitado;
    private String nombreIncapacitado;
    private int grupoTecnicos;
    private String nombreGrupoTecnico;
    private String estadoUsuario;
    private Date fechaVence;
    private String habilitado;
    private String rolDescripcion;
    private String canal;
    private String nombreCanal;
    private String esOperador;

    public String getRepiteContraseña() {
        return repiteContraseña;
    }

    public void setRepiteContraseña(String repiteContraseña) {
        this.repiteContraseña = repiteContraseña;
    }

    public String getNuevaContraseña() {
        return nuevaContraseña;
    }

    public void setNuevaContraseña(String nuevaContraseña) {
        this.nuevaContraseña = nuevaContraseña;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContrasenaUsuario() {
        return contrasenaUsuario;
    }

    public void setContrasenaUsuario(String contrasenaUsuario) {
        this.contrasenaUsuario = contrasenaUsuario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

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

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public int getRol() {
        return rol;
    }

    public void setRol(int rol) {
        this.rol = rol;
    }

    public String getNombreRol() {
        return nombreRol;
    }

    public void setNombreRol(String nombreRol) {
        this.nombreRol = nombreRol;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public String getNombreActivo() {
        return nombreActivo;
    }

    public void setNombreActivo(String nombreActivo) {
        this.nombreActivo = nombreActivo;
    }

    public boolean isVacaciones() {
        return vacaciones;
    }

    public void setVacaciones(boolean vacaciones) {
        this.vacaciones = vacaciones;
    }

    public String getNombreVacaciones() {
        return nombreVacaciones;
    }

    public void setNombreVacaciones(String nombreVacaciones) {
        this.nombreVacaciones = nombreVacaciones;
    }

    public boolean isIncapacitado() {
        return incapacitado;
    }

    public void setIncapacitado(boolean incapacitado) {
        this.incapacitado = incapacitado;
    }

    public String getNombreIncapacitado() {
        return nombreIncapacitado;
    }

    public void setNombreIncapacitado(String nombreIncapacitado) {
        this.nombreIncapacitado = nombreIncapacitado;
    }

    public String getCodigoUsuario() {
        return codigoUsuario;
    }

    public void setCodigoUsuario(String codigoUsuario) {
        this.codigoUsuario = codigoUsuario;
    }

    public int getGrupoTecnicos() {
        return grupoTecnicos;
    }

    public void setGrupoTecnicos(int grupoTecnicos) {
        this.grupoTecnicos = grupoTecnicos;
    }

    public String getNombreGrupoTecnico() {
        return nombreGrupoTecnico;
    }

    public void setNombreGrupoTecnico(String nombreGrupoTecnico) {
        this.nombreGrupoTecnico = nombreGrupoTecnico;
    }

    public String getEstadoUsuario() {
        return estadoUsuario;
    }

    public void setEstadoUsuario(String estadoUsuario) {
        this.estadoUsuario = estadoUsuario;
    }

    public Date getFechaVence() {
        return fechaVence;
    }

    public void setFechaVence(Date fechaVence) {
        this.fechaVence = fechaVence;
    }

    public String getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(String habilitado) {
        this.habilitado = habilitado;
    }

    public String getRolDescripcion() {
        return rolDescripcion;
    }

    public void setRolDescripcion(String rolDescripcion) {
        this.rolDescripcion = rolDescripcion;
    }

    public String getCanal() {
        return canal;
    }

    public void setCanal(String canal) {
        this.canal = canal;
    }

    public String getEsOperador() {
        return esOperador;
    }

    public void setEsOperador(String esOperador) {
        this.esOperador = esOperador;
    }

    public String getNombreCanal() {
        return nombreCanal;
    }

    public void setNombreCanal(String nombreCanal) {
        this.nombreCanal = nombreCanal;
    }    
    
}
