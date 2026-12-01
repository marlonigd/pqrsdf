/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public class DatosAdicionalesUsuariosVO implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    private UsuariosVO usuarios;
    
    private String codigoDetausu;
    
    private Integer rolDetausu;
    
    private String nombreRolDetausu;
    
    private String direccionDetausu;
    
    private String telefonoDetausu;
    
    private String celularDetausu;
    
    private String emailDetausu;
    
    private String estadoDetausu;
    
    private char vacacionesDetausu;
    
    private char incapacidadDetausu;
    
    private List<RolesVO> RolesVOList;
    
    private List<SolicitudesTecnicoVO> SolicitudesTecnicoVOList;
    
    private EstadoOperacionVO estadoOperacionVO;
    
    private CanalAtencionVO canalAtencionVO;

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

    public String getNombreRolDetausu() {
        return nombreRolDetausu;
    }

    public void setNombreRolDetausu(String nombreRolDetausu) {
        this.nombreRolDetausu = nombreRolDetausu;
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

    public String getEstadoDetausu() {
        return estadoDetausu;
    }

    public void setEstadoDetausu(String estadoDetausu) {
        this.estadoDetausu = estadoDetausu;
    }

    public char getVacacionesDetausu() {
        return vacacionesDetausu;
    }

    public void setVacacionesDetausu(char vacacionesDetausu) {
        this.vacacionesDetausu = vacacionesDetausu;
    }

    public char getIncapacidadDetausu() {
        return incapacidadDetausu;
    }

    public void setIncapacidadDetausu(char incapacidadDetausu) {
        this.incapacidadDetausu = incapacidadDetausu;
    }

    public List<RolesVO> getRolesVOList() {
        return RolesVOList;
    }

    public void setRolesVOList(List<RolesVO> RolesVOList) {
        this.RolesVOList = RolesVOList;
    }

    public List<SolicitudesTecnicoVO> getSolicitudesTecnicoVOList() {
        return SolicitudesTecnicoVOList;
    }

    public void setSolicitudesTecnicoVOList(List<SolicitudesTecnicoVO> SolicitudesTecnicoVOList) {
        this.SolicitudesTecnicoVOList = SolicitudesTecnicoVOList;
    }

    public EstadoOperacionVO getEstadoOperacionVO() {
        return estadoOperacionVO;
    }

    public void setEstadoOperacionVO(EstadoOperacionVO estadoOperacionVO) {
        this.estadoOperacionVO = estadoOperacionVO;
    }

    public CanalAtencionVO getCanalAtencionVO() {
        return canalAtencionVO;
    }

    public void setCanalAtencionVO(CanalAtencionVO canalAtencionVO) {
        this.canalAtencionVO = canalAtencionVO;
    }
    
    
}
