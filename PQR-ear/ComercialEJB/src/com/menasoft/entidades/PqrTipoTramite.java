/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import java.util.Collection;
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
 * @author Administrador
 */
@Entity
@Table(name = "PQR_TIPO_TRAMITE")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrTipoTramite.findAll", query = "SELECT p FROM PqrTipoTramite p"),
    @NamedQuery(name = "PqrTipoTramite.findByIdTipoTramite", query = "SELECT p FROM PqrTipoTramite p WHERE p.idTipoTramite = :idTipoTramite"),
    @NamedQuery(name = "PqrTipoTramite.findByNombreTipoTramite", query = "SELECT p FROM PqrTipoTramite p WHERE p.nombreTipoTramite = :nombreTipoTramite")})
public class PqrTipoTramite implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_TIPO_TRAMITE")
    private Integer idTipoTramite;
    @Size(max = 50)
    @Column(name = "NOMBRE_TIPO_TRAMITE")
    private String nombreTipoTramite;
    @OneToMany(mappedBy = "idTipoTramite")
    private Collection<PqrPqr> pqrPqrCollection;

    public PqrTipoTramite() {
    }

    public PqrTipoTramite(Integer idTipoTramite) {
        this.idTipoTramite = idTipoTramite;
    }

    public Integer getIdTipoTramite() {
        return idTipoTramite;
    }

    public void setIdTipoTramite(Integer idTipoTramite) {
        this.idTipoTramite = idTipoTramite;
    }

    public String getNombreTipoTramite() {
        return nombreTipoTramite;
    }

    public void setNombreTipoTramite(String nombreTipoTramite) {
        this.nombreTipoTramite = nombreTipoTramite;
    }

    @XmlTransient
    public Collection<PqrPqr> getPqrPqrCollection() {
        return pqrPqrCollection;
    }

    public void setPqrPqrCollection(Collection<PqrPqr> pqrPqrCollection) {
        this.pqrPqrCollection = pqrPqrCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipoTramite != null ? idTipoTramite.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrTipoTramite)) {
            return false;
        }
        PqrTipoTramite other = (PqrTipoTramite) object;
        if ((this.idTipoTramite == null && other.idTipoTramite != null) || (this.idTipoTramite != null && !this.idTipoTramite.equals(other.idTipoTramite))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrTipoTramite[ idTipoTramite=" + idTipoTramite + " ]";
    }
    
}
