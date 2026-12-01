/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;

/**
 *
 * @author USUARIO
 */
public class TecnicoAsignableVO implements Serializable{

    private UsuariosVO usuarios;
    private String codigoDetausu;
    private Integer rolDetausu;
    private String direccionDetausu;
    private String telefonoDetausu;
    private String celularDetausu;
    private String emailDetausu;
    private Short estadoDetausu;
    private Short vacacionesDetausu;
    private Short incapacidadDetausu;
    private Integer numeroProcesos;
    private int codigoGrupoTecnico;
    private String nombreGrupoTecnico;

    public TecnicoAsignableVO() {
    }

    public UsuariosVO getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(UsuariosVO usuarios) {
        this.usuarios = usuarios;
    }

    public String getCodigoDetausu() {
        return codigoDetausu;
    }

    public void setCodigoDetausu(String codigoDetausu) {
        this.codigoDetausu = codigoDetausu;
    }

    public Integer getRolDetausu() {
        return rolDetausu;
    }

    public void setRolDetausu(Integer rolDetausu) {
        this.rolDetausu = rolDetausu;
    }

    public String getDireccionDetausu() {
        return direccionDetausu;
    }

    public void setDireccionDetausu(String direccionDetausu) {
        this.direccionDetausu = direccionDetausu;
    }

    public String getTelefonoDetausu() {
        return telefonoDetausu;
    }

    public void setTelefonoDetausu(String telefonoDetausu) {
        this.telefonoDetausu = telefonoDetausu;
    }

    public String getCelularDetausu() {
        return celularDetausu;
    }

    public void setCelularDetausu(String celularDetausu) {
        this.celularDetausu = celularDetausu;
    }

    public String getEmailDetausu() {
        return emailDetausu;
    }

    public void setEmailDetausu(String emailDetausu) {
        this.emailDetausu = emailDetausu;
    }

    public Short getEstadoDetausu() {
        return estadoDetausu;
    }

    public void setEstadoDetausu(Short estadoDetausu) {
        this.estadoDetausu = estadoDetausu;
    }

    public Short getVacacionesDetausu() {
        return vacacionesDetausu;
    }

    public void setVacacionesDetausu(Short vacacionesDetausu) {
        this.vacacionesDetausu = vacacionesDetausu;
    }

    public Short getIncapacidadDetausu() {
        return incapacidadDetausu;
    }

    public void setIncapacidadDetausu(Short incapacidadDetausu) {
        this.incapacidadDetausu = incapacidadDetausu;
    }

    public Integer getNumeroProcesos() {
        return numeroProcesos;
    }

    public void setNumeroProcesos(Integer numeroProcesos) {
        this.numeroProcesos = numeroProcesos;
    }

    @Override
    public String toString() {
        return this.codigoDetausu + " " + this.usuarios.getNombre();
    }
  

    public int getCodigoGrupoTecnico() {
        return codigoGrupoTecnico;
    }

    public void setCodigoGrupoTecnico(int codigoGrupoTecnico) {
        this.codigoGrupoTecnico = codigoGrupoTecnico;
    }

    public String getNombreGrupoTecnico() {
        return nombreGrupoTecnico;
    }

    public void setNombreGrupoTecnico(String nombreGrupoTecnico) {
        this.nombreGrupoTecnico = nombreGrupoTecnico;
    }

        
}
