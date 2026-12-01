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
import javax.persistence.ManyToMany;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "PQR_ROLES")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrRoles.findAll", query = "SELECT p FROM PqrRoles p"),
    @NamedQuery(name = "PqrRoles.findByIdRol", query = "SELECT p FROM PqrRoles p WHERE p.idRol = :idRol"),
    @NamedQuery(name = "PqrRoles.findByDescripcionRol", query = "SELECT p FROM PqrRoles p WHERE p.descripcionRol = :descripcionRol"),
    @NamedQuery(name = "PqrRoles.findByNombreRol", query = "SELECT p FROM PqrRoles p WHERE p.nombreRol = :nombreRol")})
public class PqrRoles implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_ROL")
    private Integer idRol;
    @Column(name = "DESCRIPCION_ROL")
    private String descripcionRol;
    @Column(name = "NOMBRE_ROL")
    private String nombreRol;
    @ManyToMany(mappedBy = "pqrRolesList",fetch = FetchType.LAZY)
    private List<PqrDatosadicionalesUsuarios> pqrDatosadicionalesUsuariosList;
    @ManyToMany(mappedBy = "pqrRolesList", fetch = FetchType.LAZY)
    private List<PqrMenus> pqrMenusList;
    @OneToMany(mappedBy = "rolDetausu")
    private List<PqrDatosadicionalesUsuarios> pqrDatosadicionalesUsuariosList1;

    public PqrRoles() {
    }

    public PqrRoles(Integer idRol) {
        this.idRol = idRol;
    }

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

    @XmlTransient
    public List<PqrDatosadicionalesUsuarios> getPqrDatosadicionalesUsuariosList() {
        return pqrDatosadicionalesUsuariosList;
    }

    public void setPqrDatosadicionalesUsuariosList(List<PqrDatosadicionalesUsuarios> pqrDatosadicionalesUsuariosList) {
        this.pqrDatosadicionalesUsuariosList = pqrDatosadicionalesUsuariosList;
    }

    @XmlTransient
    public List<PqrDatosadicionalesUsuarios> getPqrDatosadicionalesUsuariosList1() {
        return pqrDatosadicionalesUsuariosList1;
    }

    public void setPqrDatosadicionalesUsuariosList1(List<PqrDatosadicionalesUsuarios> pqrDatosadicionalesUsuariosList1) {
        this.pqrDatosadicionalesUsuariosList1 = pqrDatosadicionalesUsuariosList1;
    }

    @XmlTransient
    public List<PqrMenus> getPqrMenusList() {
        return pqrMenusList;
    }

    public void setPqrMenusList(List<PqrMenus> pqrMenusList) {
        this.pqrMenusList = pqrMenusList;
    }
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idRol != null ? idRol.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrRoles)) {
            return false;
        }
        PqrRoles other = (PqrRoles) object;
        if ((this.idRol == null && other.idRol != null) || (this.idRol != null && !this.idRol.equals(other.idRol))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrRoles[ idRol=" + idRol + " ]";
    }
    
}
