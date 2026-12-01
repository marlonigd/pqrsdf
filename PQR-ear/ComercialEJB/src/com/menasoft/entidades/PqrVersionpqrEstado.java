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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "PQR_VERSIONPQR_ESTADO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrVersionpqrEstado.findAll", query = "SELECT p FROM PqrVersionpqrEstado p"),
    @NamedQuery(name = "PqrVersionpqrEstado.findByIdEstado", query = "SELECT p FROM PqrVersionpqrEstado p WHERE p.pqrVersionpqrEstadoPK.idEstado = :idEstado"),
    @NamedQuery(name = "PqrVersionpqrEstado.findByIdVersionPqr", query = "SELECT p FROM PqrVersionpqrEstado p WHERE p.pqrVersionpqrEstadoPK.idVersionPqr = :idVersionPqr"),
    @NamedQuery(name = "PqrVersionpqrEstado.findByActivo", query = "SELECT p FROM PqrVersionpqrEstado p WHERE p.activo = :activo"),
    @NamedQuery(name = "PqrVersionpqrEstado.findByIdproceso", query = "SELECT p FROM PqrVersionpqrEstado p WHERE p.pqrVersionpqrEstadoPK.idproceso = :idproceso")})
public class PqrVersionpqrEstado implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected PqrVersionpqrEstadoPK pqrVersionpqrEstadoPK;
    @Basic(optional = false)
    @NotNull
    @Column(name = "ACTIVO")
    private int activo;
    @JoinColumns({
        @JoinColumn(name = "ID_VERSION_PQR", referencedColumnName = "ID_VERSION_PQR", insertable = false, updatable = false),
        @JoinColumn(name = "IDPROCESO", referencedColumnName = "IDPROCESO", insertable = false, updatable = false)})
    @ManyToOne(optional = false)
    private PqrVersionPqr pqrVersionPqr;
    @JoinColumn(name = "ID_ESTADO", referencedColumnName = "ID_ESTADO", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private PqrEstado pqrEstado;

    public PqrVersionpqrEstado() {
    }

    public PqrVersionpqrEstado(PqrVersionpqrEstadoPK pqrVersionpqrEstadoPK) {
        this.pqrVersionpqrEstadoPK = pqrVersionpqrEstadoPK;
    }

    public PqrVersionpqrEstado(PqrVersionpqrEstadoPK pqrVersionpqrEstadoPK, int activo) {
        this.pqrVersionpqrEstadoPK = pqrVersionpqrEstadoPK;
        this.activo = activo;
    }

    public PqrVersionpqrEstado(String idEstado, int idVersionPqr, String idproceso) {
        this.pqrVersionpqrEstadoPK = new PqrVersionpqrEstadoPK(idEstado, idVersionPqr, idproceso);
    }

    public PqrVersionpqrEstadoPK getPqrVersionpqrEstadoPK() {
        return pqrVersionpqrEstadoPK;
    }

    public void setPqrVersionpqrEstadoPK(PqrVersionpqrEstadoPK pqrVersionpqrEstadoPK) {
        this.pqrVersionpqrEstadoPK = pqrVersionpqrEstadoPK;
    }

    public int getActivo() {
        return activo;
    }

    public void setActivo(int activo) {
        this.activo = activo;
    }

    public PqrVersionPqr getPqrVersionPqr() {
        return pqrVersionPqr;
    }

    public void setPqrVersionPqr(PqrVersionPqr pqrVersionPqr) {
        this.pqrVersionPqr = pqrVersionPqr;
    }

    public PqrEstado getPqrEstado() {
        return pqrEstado;
    }

    public void setPqrEstado(PqrEstado pqrEstado) {
        this.pqrEstado = pqrEstado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (pqrVersionpqrEstadoPK != null ? pqrVersionpqrEstadoPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrVersionpqrEstado)) {
            return false;
        }
        PqrVersionpqrEstado other = (PqrVersionpqrEstado) object;
        if ((this.pqrVersionpqrEstadoPK == null && other.pqrVersionpqrEstadoPK != null) || (this.pqrVersionpqrEstadoPK != null && !this.pqrVersionpqrEstadoPK.equals(other.pqrVersionpqrEstadoPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrVersionpqrEstado[ pqrVersionpqrEstadoPK=" + pqrVersionpqrEstadoPK + " ]";
    }
    
}
