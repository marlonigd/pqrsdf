
/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "PQR_MENUS")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrMenus.findAll", query = "SELECT p FROM PqrMenus p"),
    @NamedQuery(name = "PqrMenus.findByOpcionMenu", query = "SELECT p FROM PqrMenus p WHERE p.opcionMenu = :opcionMenu"),
    @NamedQuery(name = "PqrMenus.findByDescripcionMenu", query = "SELECT p FROM PqrMenus p WHERE p.descripcionMenu = :descripcionMenu"),
    @NamedQuery(name = "PqrMenus.findByPermitidoMenu", query = "SELECT p FROM PqrMenus p WHERE p.permitidoMenu = :permitidoMenu"),
    @NamedQuery(name = "PqrMenus.findByUrlMenu", query = "SELECT p FROM PqrMenus p WHERE p.urlMenu = :urlMenu"),
    @NamedQuery(name = "PqrMenus.findByAccionMenu", query = "SELECT p FROM PqrMenus p WHERE p.accionMenu = :accionMenu")})
public class PqrMenus implements Serializable {
    @ManyToMany(mappedBy = "pqrMenusList")
    private List<PqrCanalAtencion> pqrCanalAtencionList;
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "OPCION_MENU")
    private Integer opcionMenu;
    @Column(name = "DESCRIPCION_MENU")
    private String descripcionMenu;
    @Column(name = "PERMITIDO_MENU")
    private Short permitidoMenu;
    @Column(name = "URL_MENU")
    private String urlMenu;
    @Column(name = "ACCION_MENU")
    private String accionMenu;
    @Column(name = "MOSTRAR")
    private String mostrar;
    @JoinTable(name = "PQR_ROLESMENUS", joinColumns = {
        @JoinColumn(name = "OPCION_MENU", referencedColumnName = "OPCION_MENU")}, inverseJoinColumns = {
        @JoinColumn(name = "ID_ROL", referencedColumnName = "ID_ROL")})
    @ManyToMany(fetch = FetchType.LAZY)
    private List<PqrRoles> pqrRolesList;

    public PqrMenus() {
    }

    public PqrMenus(Integer opcionMenu) {
        this.opcionMenu = opcionMenu;
    }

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

    public Short getPermitidoMenu() {
        return permitidoMenu;
    }

    public void setPermitidoMenu(Short permitidoMenu) {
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

    @XmlTransient
    public List<PqrRoles> getPqrRolesList() {
        return pqrRolesList;
    }

    public void setPqrRolesList(List<PqrRoles> pqrRolesList) {
        this.pqrRolesList = pqrRolesList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (opcionMenu != null ? opcionMenu.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrMenus)) {
            return false;
        }
        PqrMenus other = (PqrMenus) object;
        if ((this.opcionMenu == null && other.opcionMenu != null) || (this.opcionMenu != null && !this.opcionMenu.equals(other.opcionMenu))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrMenus[ opcionMenu=" + opcionMenu + " ]";
    }

    @XmlTransient
    public List<PqrCanalAtencion> getPqrCanalAtencionList() {
        return pqrCanalAtencionList;
    }

    public void setPqrCanalAtencionList(List<PqrCanalAtencion> pqrCanalAtencionList) {
        this.pqrCanalAtencionList = pqrCanalAtencionList;
    }

    public String getMostrar() {
        return mostrar;
    }

    public void setMostrar(String mostrar) {
        this.mostrar = mostrar;
    }
    
    
    
}
