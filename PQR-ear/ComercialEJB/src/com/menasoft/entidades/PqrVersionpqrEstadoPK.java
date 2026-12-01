/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 *
 * @author USUARIO
 */
@Embeddable
public class PqrVersionpqrEstadoPK implements Serializable {
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "ID_ESTADO")
    private String idEstado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_VERSION_PQR")
    private int idVersionPqr;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "IDPROCESO")
    private String idproceso;

    public PqrVersionpqrEstadoPK() {
    }

    public PqrVersionpqrEstadoPK(String idEstado, int idVersionPqr, String idproceso) {
        this.idEstado = idEstado;
        this.idVersionPqr = idVersionPqr;
        this.idproceso = idproceso;
    }

    public String getIdEstado() {
        return idEstado;
    }

    public void setIdEstado(String idEstado) {
        this.idEstado = idEstado;
    }

    public int getIdVersionPqr() {
        return idVersionPqr;
    }

    public void setIdVersionPqr(int idVersionPqr) {
        this.idVersionPqr = idVersionPqr;
    }

    public String getIdproceso() {
        return idproceso;
    }

    public void setIdproceso(String idproceso) {
        this.idproceso = idproceso;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEstado != null ? idEstado.hashCode() : 0);
        hash += (int) idVersionPqr;
        hash += (idproceso != null ? idproceso.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrVersionpqrEstadoPK)) {
            return false;
        }
        PqrVersionpqrEstadoPK other = (PqrVersionpqrEstadoPK) object;
        if ((this.idEstado == null && other.idEstado != null) || (this.idEstado != null && !this.idEstado.equals(other.idEstado))) {
            return false;
        }
        if (this.idVersionPqr != other.idVersionPqr) {
            return false;
        }
        if ((this.idproceso == null && other.idproceso != null) || (this.idproceso != null && !this.idproceso.equals(other.idproceso))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrVersionpqrEstadoPK[ idEstado=" + idEstado + ", idVersionPqr=" + idVersionPqr + ", idproceso=" + idproceso + " ]";
    }
    
}
