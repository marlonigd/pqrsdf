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
@Table(name = "PQR_COMUNICAIN")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrComunicain.findAll", query = "SELECT p FROM PqrComunicain p"),
    @NamedQuery(name = "PqrComunicain.findByTipoComunicadoin", query = "SELECT p FROM PqrComunicain p WHERE p.pqrComunicainPK.tipoComunicadoin = :tipoComunicadoin"),
    @NamedQuery(name = "PqrComunicain.findBySequencialRadicadoin", query = "SELECT p FROM PqrComunicain p WHERE p.pqrComunicainPK.sequencialRadicadoin = :sequencialRadicadoin"),
    @NamedQuery(name = "PqrComunicain.findByNombreFicheroin", query = "SELECT p FROM PqrComunicain p WHERE p.nombreFicheroin = :nombreFicheroin"),
    @NamedQuery(name = "PqrComunicain.findByRutain", query = "SELECT p FROM PqrComunicain p WHERE p.rutain = :rutain")})
public class PqrComunicain implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected PqrComunicainPK pqrComunicainPK;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 256)
    @Column(name = "NOMBRE_FICHEROIN")
    private String nombreFicheroin;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 512)
    @Column(name = "RUTAIN")
    private String rutain;
    @JoinColumns({
        @JoinColumn(name = "ID_VERSION_PQR", referencedColumnName = "ID_VERSION_PQR"),
        @JoinColumn(name = "IDPROCESO", referencedColumnName = "IDPROCESO")})
    @ManyToOne(optional = false)
    private PqrVersionPqr pqrVersionPqr;

    public PqrComunicain() {
    }

    public PqrComunicain(PqrComunicainPK pqrComunicainPK) {
        this.pqrComunicainPK = pqrComunicainPK;
    }

    public PqrComunicain(PqrComunicainPK pqrComunicainPK, String nombreFicheroin, String rutain) {
        this.pqrComunicainPK = pqrComunicainPK;
        this.nombreFicheroin = nombreFicheroin;
        this.rutain = rutain;
    }

    public PqrComunicain(char tipoComunicadoin, int sequencialRadicadoin) {
        this.pqrComunicainPK = new PqrComunicainPK(tipoComunicadoin, sequencialRadicadoin);
    }

    public PqrComunicainPK getPqrComunicainPK() {
        return pqrComunicainPK;
    }

    public void setPqrComunicainPK(PqrComunicainPK pqrComunicainPK) {
        this.pqrComunicainPK = pqrComunicainPK;
    }

    public String getNombreFicheroin() {
        return nombreFicheroin;
    }

    public void setNombreFicheroin(String nombreFicheroin) {
        this.nombreFicheroin = nombreFicheroin;
    }

    public String getRutain() {
        return rutain;
    }

    public void setRutain(String rutain) {
        this.rutain = rutain;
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
        hash += (pqrComunicainPK != null ? pqrComunicainPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrComunicain)) {
            return false;
        }
        PqrComunicain other = (PqrComunicain) object;
        if ((this.pqrComunicainPK == null && other.pqrComunicainPK != null) || (this.pqrComunicainPK != null && !this.pqrComunicainPK.equals(other.pqrComunicainPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrComunicain[ pqrComunicainPK=" + pqrComunicainPK + " ]";
    }
    
}
