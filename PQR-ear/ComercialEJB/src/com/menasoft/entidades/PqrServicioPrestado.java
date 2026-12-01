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
@Table(name = "PQR_SERVICIO_PRESTADO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrServicioPrestado.findAll", query = "SELECT p FROM PqrServicioPrestado p"),
    @NamedQuery(name = "PqrServicioPrestado.findByIdServicioPrestado", query = "SELECT p FROM PqrServicioPrestado p WHERE p.idServicioPrestado = :idServicioPrestado"),
    @NamedQuery(name = "PqrServicioPrestado.findByNombreServicioPrestado", query = "SELECT p FROM PqrServicioPrestado p WHERE p.nombreServicioPrestado = :nombreServicioPrestado")})
public class PqrServicioPrestado implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_SERVICIO_PRESTADO")
    private Integer idServicioPrestado;
    @Size(max = 50)
    @Column(name = "NOMBRE_SERVICIO_PRESTADO")
    private String nombreServicioPrestado;
    @OneToMany(mappedBy = "idServicioPrestado")
    private Collection<PqrPqr> pqrPqrCollection;

    public PqrServicioPrestado() {
    }

    public PqrServicioPrestado(Integer idServicioPrestado) {
        this.idServicioPrestado = idServicioPrestado;
    }

    public Integer getIdServicioPrestado() {
        return idServicioPrestado;
    }

    public void setIdServicioPrestado(Integer idServicioPrestado) {
        this.idServicioPrestado = idServicioPrestado;
    }

    public String getNombreServicioPrestado() {
        return nombreServicioPrestado;
    }

    public void setNombreServicioPrestado(String nombreServicioPrestado) {
        this.nombreServicioPrestado = nombreServicioPrestado;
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
        hash += (idServicioPrestado != null ? idServicioPrestado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrServicioPrestado)) {
            return false;
        }
        PqrServicioPrestado other = (PqrServicioPrestado) object;
        if ((this.idServicioPrestado == null && other.idServicioPrestado != null) || (this.idServicioPrestado != null && !this.idServicioPrestado.equals(other.idServicioPrestado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrServicioPrestado[ idServicioPrestado=" + idServicioPrestado + " ]";
    }
    
}
