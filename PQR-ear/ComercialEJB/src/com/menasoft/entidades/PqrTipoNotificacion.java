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
@Table(name = "PQR_TIPO_NOTIFICACION")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrTipoNotificacion.findAll", query = "SELECT p FROM PqrTipoNotificacion p"),
    @NamedQuery(name = "PqrTipoNotificacion.findByIdTipoNotificacion", query = "SELECT p FROM PqrTipoNotificacion p WHERE p.idTipoNotificacion = :idTipoNotificacion"),
    @NamedQuery(name = "PqrTipoNotificacion.findByNombreTipoNotificacion", query = "SELECT p FROM PqrTipoNotificacion p WHERE p.nombreTipoNotificacion = :nombreTipoNotificacion")})
public class PqrTipoNotificacion implements Serializable {
    @OneToMany(mappedBy = "idTipoNotificacion")
    private Collection<PqrVersionPqr> pqrVersionPqrCollection;
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_TIPO_NOTIFICACION")
    private Integer idTipoNotificacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "NOMBRE_TIPO_NOTIFICACION")
    private String nombreTipoNotificacion;

    public PqrTipoNotificacion() {
    }

    public PqrTipoNotificacion(Integer idTipoNotificacion) {
        this.idTipoNotificacion = idTipoNotificacion;
    }

    public PqrTipoNotificacion(Integer idTipoNotificacion, String nombreTipoNotificacion) {
        this.idTipoNotificacion = idTipoNotificacion;
        this.nombreTipoNotificacion = nombreTipoNotificacion;
    }

    public Integer getIdTipoNotificacion() {
        return idTipoNotificacion;
    }

    public void setIdTipoNotificacion(Integer idTipoNotificacion) {
        this.idTipoNotificacion = idTipoNotificacion;
    }

    public String getNombreTipoNotificacion() {
        return nombreTipoNotificacion;
    }

    public void setNombreTipoNotificacion(String nombreTipoNotificacion) {
        this.nombreTipoNotificacion = nombreTipoNotificacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipoNotificacion != null ? idTipoNotificacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrTipoNotificacion)) {
            return false;
        }
        PqrTipoNotificacion other = (PqrTipoNotificacion) object;
        if ((this.idTipoNotificacion == null && other.idTipoNotificacion != null) || (this.idTipoNotificacion != null && !this.idTipoNotificacion.equals(other.idTipoNotificacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrTipoNotificacion[ idTipoNotificacion=" + idTipoNotificacion + " ]";
    }

    @XmlTransient
    public Collection<PqrVersionPqr> getPqrVersionPqrCollection() {
        return pqrVersionPqrCollection;
    }

    public void setPqrVersionPqrCollection(Collection<PqrVersionPqr> pqrVersionPqrCollection) {
        this.pqrVersionPqrCollection = pqrVersionPqrCollection;
    }
    
}
