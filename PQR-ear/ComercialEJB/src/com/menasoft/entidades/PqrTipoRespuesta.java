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
@Table(name = "PQR_TIPO_RESPUESTA")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrTipoRespuesta.findAll", query = "SELECT p FROM PqrTipoRespuesta p"),
    @NamedQuery(name = "PqrTipoRespuesta.findByIdTipoRespuesta", query = "SELECT p FROM PqrTipoRespuesta p WHERE p.idTipoRespuesta = :idTipoRespuesta"),
    @NamedQuery(name = "PqrTipoRespuesta.findByNombreTipoRespue", query = "SELECT p FROM PqrTipoRespuesta p WHERE p.nombreTipoRespue = :nombreTipoRespue")})
public class PqrTipoRespuesta implements Serializable {
    @OneToMany(mappedBy = "idTipoRespuesta")
    private Collection<PqrPqr> pqrPqrCollection;
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_TIPO_RESPUESTA")
    private Integer idTipoRespuesta;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "NOMBRE_TIPO_RESPUE")
    private String nombreTipoRespue;

    public PqrTipoRespuesta() {
    }

    public PqrTipoRespuesta(Integer idTipoRespuesta) {
        this.idTipoRespuesta = idTipoRespuesta;
    }

    public PqrTipoRespuesta(Integer idTipoRespuesta, String nombreTipoRespue) {
        this.idTipoRespuesta = idTipoRespuesta;
        this.nombreTipoRespue = nombreTipoRespue;
    }

    public Integer getIdTipoRespuesta() {
        return idTipoRespuesta;
    }

    public void setIdTipoRespuesta(Integer idTipoRespuesta) {
        this.idTipoRespuesta = idTipoRespuesta;
    }

    public String getNombreTipoRespue() {
        return nombreTipoRespue;
    }

    public void setNombreTipoRespue(String nombreTipoRespue) {
        this.nombreTipoRespue = nombreTipoRespue;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipoRespuesta != null ? idTipoRespuesta.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrTipoRespuesta)) {
            return false;
        }
        PqrTipoRespuesta other = (PqrTipoRespuesta) object;
        if ((this.idTipoRespuesta == null && other.idTipoRespuesta != null) || (this.idTipoRespuesta != null && !this.idTipoRespuesta.equals(other.idTipoRespuesta))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrTipoRespuesta[ idTipoRespuesta=" + idTipoRespuesta + " ]";
    }

    @XmlTransient
    public Collection<PqrPqr> getPqrPqrCollection() {
        return pqrPqrCollection;
    }

    public void setPqrPqrCollection(Collection<PqrPqr> pqrPqrCollection) {
        this.pqrPqrCollection = pqrPqrCollection;
    }
    
}
