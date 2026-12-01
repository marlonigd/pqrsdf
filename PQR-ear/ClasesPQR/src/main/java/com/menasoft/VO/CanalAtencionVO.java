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
public class CanalAtencionVO implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    private Integer codigoCanal;
    
    private String nombreCanal;
    
    private String tipoSolicitud;
    
    private List<MenusVO> menusVOs;

    public Integer getCodigoCanal() {
        return codigoCanal;
    }

    public void setCodigoCanal(Integer codigoCanal) {
        this.codigoCanal = codigoCanal;
    }

    public String getNombreCanal() {
        return nombreCanal;
    }

    public void setNombreCanal(String nombreCanal) {
        this.nombreCanal = nombreCanal;
    }

    public List<MenusVO> getMenusVOs() {
        return menusVOs;
    }

    public void setMenusVOs(List<MenusVO> menusVOs) {
        this.menusVOs = menusVOs;
    }

    public String getTipoSolicitud() {
        return tipoSolicitud;
    }

    public void setTipoSolicitud(String tipoSolicitud) {
        this.tipoSolicitud = tipoSolicitud;
    }
    
    
}
