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
@Table(name = "PQR_TIPO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrTipo.findAll", query = "SELECT p FROM PqrTipo p"),
    @NamedQuery(name = "PqrTipo.findByIdTipo", query = "SELECT p FROM PqrTipo p WHERE p.idTipo = :idTipo"),
    @NamedQuery(name = "PqrTipo.findByNombreTipo", query = "SELECT p FROM PqrTipo p WHERE p.nombreTipo = :nombreTipo"),
    @NamedQuery(name = "PqrTipo.findByDescripcionTipo", query = "SELECT p FROM PqrTipo p WHERE p.descripcionTipo = :descripcionTipo")})
public class PqrTipo implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_TIPO")
    private Integer idTipo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "NOMBRE_TIPO")
    private String nombreTipo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 250)
    @Column(name = "DESCRIPCION_TIPO")
    private String descripcionTipo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idTipo")
    private List<PqrPqr> pqrPqrList;
    @OneToMany(mappedBy = "idTipo")
    private List<PqrPasos> pqrPasosList;

    public PqrTipo() {
    }

    public PqrTipo(Integer idTipo) {
        this.idTipo = idTipo;
    }

    public PqrTipo(Integer idTipo, String nombreTipo, String descripcionTipo) {
        this.idTipo = idTipo;
        this.nombreTipo = nombreTipo;
        this.descripcionTipo = descripcionTipo;
    }

    public Integer getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(Integer idTipo) {
        this.idTipo = idTipo;
    }

    public String getNombreTipo() {
        return nombreTipo;
    }

    public void setNombreTipo(String nombreTipo) {
        this.nombreTipo = nombreTipo;
    }

    public String getDescripcionTipo() {
        return descripcionTipo;
    }

    public void setDescripcionTipo(String descripcionTipo) {
        this.descripcionTipo = descripcionTipo;
    }

    @XmlTransient
    public List<PqrPqr> getPqrPqrList() {
        return pqrPqrList;
    }

    public void setPqrPqrList(List<PqrPqr> pqrPqrList) {
        this.pqrPqrList = pqrPqrList;
    }

    @XmlTransient
    public List<PqrPasos> getPqrPasosList() {
        return pqrPasosList;
    }

    public void setPqrPasosList(List<PqrPasos> pqrPasosList) {
        this.pqrPasosList = pqrPasosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipo != null ? idTipo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrTipo)) {
            return false;
        }
        PqrTipo other = (PqrTipo) object;
        if ((this.idTipo == null && other.idTipo != null) || (this.idTipo != null && !this.idTipo.equals(other.idTipo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrTipo[ idTipo=" + idTipo + " ]";
    }
    
}
