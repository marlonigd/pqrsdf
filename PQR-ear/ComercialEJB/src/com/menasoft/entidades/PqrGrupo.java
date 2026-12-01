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
import javax.persistence.Id;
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
@Table(name = "PQR_GRUPO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrGrupo.findAll", query = "SELECT p FROM PqrGrupo p"),
    @NamedQuery(name = "PqrGrupo.findByIdGrupo", query = "SELECT p FROM PqrGrupo p WHERE p.idGrupo = :idGrupo"),
    @NamedQuery(name = "PqrGrupo.findByNombreGrupo", query = "SELECT p FROM PqrGrupo p WHERE p.nombreGrupo = :nombreGrupo"),
    @NamedQuery(name = "PqrGrupo.findByDescripcionGrupo", query = "SELECT p FROM PqrGrupo p WHERE p.descripcionGrupo = :descripcionGrupo")})
public class PqrGrupo implements Serializable {
    @OneToMany(mappedBy = "idGrupo")
    private List<PqrPqr> pqrPqrList;
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 9)
    @Column(name = "ID_GRUPO")
    private String idGrupo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "NOMBRE_GRUPO")
    private String nombreGrupo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 250)
    @Column(name = "DESCRIPCION_GRUPO")
    private String descripcionGrupo;
    @OneToMany(mappedBy = "idGrupo")
    private List<PqrSubgrupo> pqrSubgrupoList;
    @OneToMany(mappedBy = "idGrupo")
    private List<PqrTiemposPqr> pqrTiemposPqrList;

    public PqrGrupo() {
    }

    public PqrGrupo(String idGrupo) {
        this.idGrupo = idGrupo;
    }

    public PqrGrupo(String idGrupo, String nombreGrupo, String descripcionGrupo) {
        this.idGrupo = idGrupo;
        this.nombreGrupo = nombreGrupo;
        this.descripcionGrupo = descripcionGrupo;
    }

    public String getIdGrupo() {
        return idGrupo;
    }

    public void setIdGrupo(String idGrupo) {
        this.idGrupo = idGrupo;
    }

    public String getNombreGrupo() {
        return nombreGrupo;
    }

    public void setNombreGrupo(String nombreGrupo) {
        this.nombreGrupo = nombreGrupo;
    }

    public String getDescripcionGrupo() {
        return descripcionGrupo;
    }

    public void setDescripcionGrupo(String descripcionGrupo) {
        this.descripcionGrupo = descripcionGrupo;
    }

    @XmlTransient
    public List<PqrSubgrupo> getPqrSubgrupoList() {
        return pqrSubgrupoList;
    }

    public void setPqrSubgrupoList(List<PqrSubgrupo> pqrSubgrupoList) {
        this.pqrSubgrupoList = pqrSubgrupoList;
    }

    @XmlTransient
    public List<PqrTiemposPqr> getPqrTiemposPqrList() {
        return pqrTiemposPqrList;
    }

    public void setPqrTiemposPqrList(List<PqrTiemposPqr> pqrTiemposPqrList) {
        this.pqrTiemposPqrList = pqrTiemposPqrList;
    }

    public List<PqrPqr> getPqrPqrList() {
        return pqrPqrList;
    }

    public void setPqrPqrList(List<PqrPqr> pqrPqrList) {
        this.pqrPqrList = pqrPqrList;
    }

    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idGrupo != null ? idGrupo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrGrupo)) {
            return false;
        }
        PqrGrupo other = (PqrGrupo) object;
        if ((this.idGrupo == null && other.idGrupo != null) || (this.idGrupo != null && !this.idGrupo.equals(other.idGrupo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrGrupo[ idGrupo=" + idGrupo + " ]";
    }
    
}
