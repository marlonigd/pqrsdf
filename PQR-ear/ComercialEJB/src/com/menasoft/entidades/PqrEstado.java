/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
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
@Table(name = "PQR_ESTADO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrEstado.findAll", query = "SELECT p FROM PqrEstado p"),
    @NamedQuery(name = "PqrEstado.findByIdEstado", query = "SELECT p FROM PqrEstado p WHERE p.idEstado = :idEstado"),
    @NamedQuery(name = "PqrEstado.findByDescripcionEstado", query = "SELECT p FROM PqrEstado p WHERE p.descripcionEstado = :descripcionEstado")})
public class PqrEstado implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "ID_ESTADO")
    private String idEstado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "DESCRIPCION_ESTADO")
    private String descripcionEstado;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "pqrEstado")
    private List<PqrVersionpqrEstado> pqrVersionpqrEstadoList;

    public PqrEstado() {
    }

    public PqrEstado(String idEstado) {
        this.idEstado = idEstado;
    }

    public PqrEstado(String idEstado, String descripcionEstado) {
        this.idEstado = idEstado;
        this.descripcionEstado = descripcionEstado;
    }

    public String getIdEstado() {
        return idEstado;
    }

    public void setIdEstado(String idEstado) {
        this.idEstado = idEstado;
    }

    public String getDescripcionEstado() {
        return descripcionEstado;
    }

    public void setDescripcionEstado(String descripcionEstado) {
        this.descripcionEstado = descripcionEstado;
    }

    @XmlTransient
    public List<PqrVersionpqrEstado> getPqrVersionpqrEstadoList() {
        return pqrVersionpqrEstadoList;
    }

    public void setPqrVersionpqrEstadoList(List<PqrVersionpqrEstado> pqrVersionpqrEstadoList) {
        this.pqrVersionpqrEstadoList = pqrVersionpqrEstadoList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEstado != null ? idEstado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrEstado)) {
            return false;
        }
        PqrEstado other = (PqrEstado) object;
        if ((this.idEstado == null && other.idEstado != null) || (this.idEstado != null && !this.idEstado.equals(other.idEstado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrEstado[ idEstado=" + idEstado + " ]";
    }
    
}
