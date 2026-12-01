/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "PQR_COMUNICAOUT")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrComunicaout.findAll", query = "SELECT p FROM PqrComunicaout p"),
    @NamedQuery(name = "PqrComunicaout.findByTipoComunicadoout", query = "SELECT p FROM PqrComunicaout p WHERE p.pqrComunicaoutPK.tipoComunicadoout = :tipoComunicadoout"),
    @NamedQuery(name = "PqrComunicaout.findBySequencialRadicadoout", query = "SELECT p FROM PqrComunicaout p WHERE p.pqrComunicaoutPK.sequencialRadicadoout = :sequencialRadicadoout"),
    @NamedQuery(name = "PqrComunicaout.findByRutaout", query = "SELECT p FROM PqrComunicaout p WHERE p.rutaout = :rutaout"),
    @NamedQuery(name = "PqrComunicaout.findByNombreFicheroout", query = "SELECT p FROM PqrComunicaout p WHERE p.nombreFicheroout = :nombreFicheroout")})
public class PqrComunicaout implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected PqrComunicaoutPK pqrComunicaoutPK;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 512)
    @Column(name = "RUTAOUT")
    private String rutaout;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 256)
    @Column(name = "NOMBRE_FICHEROOUT")
    private String nombreFicheroout;
    @JoinColumns({
        @JoinColumn(name = "ID_VERSION_PQR", referencedColumnName = "ID_VERSION_PQR"),
        @JoinColumn(name = "IDPROCESO", referencedColumnName = "IDPROCESO")})
    @ManyToOne(optional = false)
    private PqrVersionPqr pqrVersionPqr;

    public PqrComunicaout() {
    }

    public PqrComunicaout(PqrComunicaoutPK pqrComunicaoutPK) {
        this.pqrComunicaoutPK = pqrComunicaoutPK;
    }

    public PqrComunicaout(PqrComunicaoutPK pqrComunicaoutPK, String rutaout, String nombreFicheroout) {
        this.pqrComunicaoutPK = pqrComunicaoutPK;
        this.rutaout = rutaout;
        this.nombreFicheroout = nombreFicheroout;
    }

    public PqrComunicaout(char tipoComunicadoout, int sequencialRadicadoout) {
        this.pqrComunicaoutPK = new PqrComunicaoutPK(tipoComunicadoout, sequencialRadicadoout);
    }

    public PqrComunicaoutPK getPqrComunicaoutPK() {
        return pqrComunicaoutPK;
    }

    public void setPqrComunicaoutPK(PqrComunicaoutPK pqrComunicaoutPK) {
        this.pqrComunicaoutPK = pqrComunicaoutPK;
    }

    public String getRutaout() {
        return rutaout;
    }

    public void setRutaout(String rutaout) {
        this.rutaout = rutaout;
    }

    public String getNombreFicheroout() {
        return nombreFicheroout;
    }

    public void setNombreFicheroout(String nombreFicheroout) {
        this.nombreFicheroout = nombreFicheroout;
    }

    public PqrVersionPqr getPqrVersionPqr() {
        return pqrVersionPqr;
    }

    public void setPqrVersionPqr(PqrVersionPqr pqrVersionPqr) {
        this.pqrVersionPqr = pqrVersionPqr;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (pqrComunicaoutPK != null ? pqrComunicaoutPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrComunicaout)) {
            return false;
        }
        PqrComunicaout other = (PqrComunicaout) object;
        if ((this.pqrComunicaoutPK == null && other.pqrComunicaoutPK != null) || (this.pqrComunicaoutPK != null && !this.pqrComunicaoutPK.equals(other.pqrComunicaoutPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrComunicaout[ pqrComunicaoutPK=" + pqrComunicaoutPK + " ]";
    }
    
}
