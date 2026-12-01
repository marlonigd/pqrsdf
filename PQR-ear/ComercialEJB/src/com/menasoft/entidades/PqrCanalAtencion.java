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
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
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
@Table(name = "PQR_CANAL_ATENCION")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrCanalAtencion.findAll", query = "SELECT p FROM PqrCanalAtencion p"),
    @NamedQuery(name = "PqrCanalAtencion.findByIdCanalAtencion", query = "SELECT p FROM PqrCanalAtencion p WHERE p.idCanalAtencion = :idCanalAtencion"),
    @NamedQuery(name = "PqrCanalAtencion.findByNombreCanal", query = "SELECT p FROM PqrCanalAtencion p WHERE p.nombreCanal = :nombreCanal")})
public class PqrCanalAtencion implements Serializable {
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tipoCanal")
    private List<PqrPqr> pqrPqrList;
    @JoinTable(name = "PQR_CANALES_MENU", joinColumns = {
        @JoinColumn(name = "CANAL_ATENCION", referencedColumnName = "ID_CANAL_ATENCION")}, inverseJoinColumns = {
        @JoinColumn(name = "OPCION_MENU", referencedColumnName = "OPCION_MENU")})
    @ManyToMany
    private List<PqrMenus> pqrMenusList;
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_CANAL_ATENCION")
    private Integer idCanalAtencion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "NOMBRE_CANAL")
    private String nombreCanal;
    @Size(min = 1, max = 2)
    @Column(name = "TIPO_SOLICITUD")
    private String tipoSolicitud;

    public PqrCanalAtencion() {
    }

    public PqrCanalAtencion(Integer idCanalAtencion) {
        this.idCanalAtencion = idCanalAtencion;
    }

    public PqrCanalAtencion(Integer idCanalAtencion, String nombreCanal) {
        this.idCanalAtencion = idCanalAtencion;
        this.nombreCanal = nombreCanal;
    }

    public Integer getIdCanalAtencion() {
        return idCanalAtencion;
    }

    public void setIdCanalAtencion(Integer idCanalAtencion) {
        this.idCanalAtencion = idCanalAtencion;
    }

    public String getNombreCanal() {
        return nombreCanal;
    }

    public void setNombreCanal(String nombreCanal) {
        this.nombreCanal = nombreCanal;
    }

    public String getTipoSolicitud() {
        return tipoSolicitud;
    }

    public void setTipoSolicitud(String tipoSolicitud) {
        this.tipoSolicitud = tipoSolicitud;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCanalAtencion != null ? idCanalAtencion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrCanalAtencion)) {
            return false;
        }
        PqrCanalAtencion other = (PqrCanalAtencion) object;
        if ((this.idCanalAtencion == null && other.idCanalAtencion != null) || (this.idCanalAtencion != null && !this.idCanalAtencion.equals(other.idCanalAtencion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrCanalAtencion[ idCanalAtencion=" + idCanalAtencion + " ]";
    }

    @XmlTransient
    public List<PqrMenus> getPqrMenusList() {
        return pqrMenusList;
    }

    public void setPqrMenusList(List<PqrMenus> pqrMenusList) {
        this.pqrMenusList = pqrMenusList;
    }

    @XmlTransient
    public List<PqrPqr> getPqrPqrList() {
        return pqrPqrList;
    }

    public void setPqrPqrList(List<PqrPqr> pqrPqrList) {
        this.pqrPqrList = pqrPqrList;
    }
    
}
