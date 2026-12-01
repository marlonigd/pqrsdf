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
public class MenusVO implements Serializable {

    private Integer opcionMenu;
    private String descripcionMenu;
    private String permitidoMenu;
    private String urlMenu;
    private String accionMenu;
    private boolean mostrar;
    private List<RolesVO> rolesMenu;
   

    public Integer getOpcionMenu() {
        return opcionMenu;
    }

    public void setOpcionMenu(Integer opcionMenu) {
        this.opcionMenu = opcionMenu;
    }

    public String getDescripcionMenu() {
        return descripcionMenu;
    }

    public void setDescripcionMenu(String descripcionMenu) {
        this.descripcionMenu = descripcionMenu;
    }

    public String getPermitidoMenu() {
        return permitidoMenu;
    }

    public void setPermitidoMenu(String permitidoMenu) {
        this.permitidoMenu = permitidoMenu;
    }

    public String getUrlMenu() {
        return urlMenu;
    }

    public void setUrlMenu(String urlMenu) {
        this.urlMenu = urlMenu;
    }

    public String getAccionMenu() {
        return accionMenu;
    }

    public void setAccionMenu(String accionMenu) {
        this.accionMenu = accionMenu;
    }

    public List<RolesVO> getRolesMenu() {
        return rolesMenu;
    }

    public void setRolesMenu(List<RolesVO> rolesMenu) {
        this.rolesMenu = rolesMenu;
    }

    public boolean isMostrar() {
        return mostrar;
    }

    public void setMostrar(boolean mostrar) {
        this.mostrar = mostrar;
    }
    
    

}
