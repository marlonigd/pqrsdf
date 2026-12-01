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
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "PQR_CLASIFICADOCUMENTO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrClasificadocumento.findAll", query = "SELECT p FROM PqrClasificadocumento p"),
    @NamedQuery(name = "PqrClasificadocumento.findByIdSoporte", query = "SELECT p FROM PqrClasificadocumento p WHERE p.idSoporte = :idSoporte"),
    @NamedQuery(name = "PqrClasificadocumento.findByNombreClasedocu", query = "SELECT p FROM PqrClasificadocumento p WHERE p.nombreClasedocu = :nombreClasedocu"),
    @NamedQuery(name = "PqrClasificadocumento.findByDescripcion", query = "SELECT p FROM PqrClasificadocumento p WHERE p.descripcion = :descripcion")})
public class PqrClasificadocumento implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_SOPORTE")
    private String idSoporte;
    @Basic(optional = false)
    @Column(name = "NOMBRE_CLASEDOCU")
    private String nombreClasedocu;
    @Basic(optional = false)
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @JoinColumn(name = "ID_DOCUMENTO", referencedColumnName = "ID_DOCUMENTO")
    @ManyToOne(fetch = FetchType.LAZY)
    private PqrDocumento idDocumento;
    @OneToMany(mappedBy = "idSoporte", fetch = FetchType.LAZY)
    private List<PqrDocumento> pqrDocumentoList;

    public PqrClasificadocumento() {
    }

    public PqrClasificadocumento(String idSoporte) {
        this.idSoporte = idSoporte;
    }

    public PqrClasificadocumento(String idSoporte, String nombreClasedocu, String descripcion) {
        this.idSoporte = idSoporte;
        this.nombreClasedocu = nombreClasedocu;
        this.descripcion = descripcion;
    }

    public String getIdSoporte() {
        return idSoporte;
    }

    public void setIdSoporte(String idSoporte) {
        this.idSoporte = idSoporte;
    }

    public String getNombreClasedocu() {
        return nombreClasedocu;
    }

    public void setNombreClasedocu(String nombreClasedocu) {
        this.nombreClasedocu = nombreClasedocu;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public PqrDocumento getIdDocumento() {
        return idDocumento;
    }

    public void setIdDocumento(PqrDocumento idDocumento) {
        this.idDocumento = idDocumento;
    }

    @XmlTransient
    public List<PqrDocumento> getPqrDocumentoList() {
        return pqrDocumentoList;
    }

    public void setPqrDocumentoList(List<PqrDocumento> pqrDocumentoList) {
        this.pqrDocumentoList = pqrDocumentoList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idSoporte != null ? idSoporte.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrClasificadocumento)) {
            return false;
        }
        PqrClasificadocumento other = (PqrClasificadocumento) object;
        if ((this.idSoporte == null && other.idSoporte != null) || (this.idSoporte != null && !this.idSoporte.equals(other.idSoporte))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrClasificadocumento[ idSoporte=" + idSoporte + " ]";
    }
    
}
