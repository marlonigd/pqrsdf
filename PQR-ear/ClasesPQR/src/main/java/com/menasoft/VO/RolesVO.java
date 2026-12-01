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
public class RolesVO implements Serializable {

    private Integer idRol;
    private String descripcionRol;
    private String nombreRol;
    private List<MenusVO> menusList;
    public static final String ROL_TECNICO_EJECUTOR = "2";

    public Integer getIdRol() {
        return idRol;
    }

    public void setIdRol(Integer idRol) {
        this.idRol = idRol;
    }

    public String getDescripcionRol() {
        return descripcionRol;
    }

    public void setDescripcionRol(String descripcionRol) {
        this.descripcionRol = descripcionRol;
    }

    public String getNombreRol() {
        return nombreRol;
    }

    public void setNombreRol(String nombreRol) {
        this.nombreRol = nombreRol;
    }

    public List<MenusVO> getMenusList() {
        return menusList;
    }

    public void setMenusList(List<MenusVO> menusList) {
        this.menusList = menusList;
    }
}
