/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Administrador
 */
@Entity
@Table(name = "PQR_DOCUMENTOS")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrDocumentos.findAll", query = "SELECT p FROM PqrDocumentos p"),
    @NamedQuery(name = "PqrDocumentos.findByIdDocumento", query = "SELECT p FROM PqrDocumentos p WHERE p.idDocumento = :idDocumento"),
    @NamedQuery(name = "PqrDocumentos.findByNombreDoc", query = "SELECT p FROM PqrDocumentos p WHERE p.nombreDoc = :nombreDoc")})
public class PqrDocumentos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_DOCUMENTO")
    private Integer idDocumento;
    @Size(max = 256)
    @Column(name = "NOMBRE_DOC")
    private String nombreDoc;
    @Lob
    @Column(name = "ARCHIVO")
    private byte[] archivo;

    public PqrDocumentos() {
    }

    public PqrDocumentos(Integer idDocumento) {
        this.idDocumento = idDocumento;
    }

    public Integer getIdDocumento() {
        return idDocumento;
    }

    public void setIdDocumento(Integer idDocumento) {
        this.idDocumento = idDocumento;
    }

    public String getNombreDoc() {
        return nombreDoc;
    }

    public void setNombreDoc(String nombreDoc) {
        this.nombreDoc = nombreDoc;
    }

    public byte[] getArchivo() {
        return archivo;
    }

    public void setArchivo(byte[] archivo) {
        this.archivo = archivo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDocumento != null ? idDocumento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrDocumentos)) {
            return false;
        }
        PqrDocumentos other = (PqrDocumentos) object;
        if ((this.idDocumento == null && other.idDocumento != null) || (this.idDocumento != null && !this.idDocumento.equals(other.idDocumento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrDocumentos[ idDocumento=" + idDocumento + " ]";
    }
    
}
