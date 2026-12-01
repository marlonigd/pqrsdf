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
public class PqrVersionPqrPK implements Serializable {
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_VERSION_PQR")
    private int idVersionPqr;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "IDPROCESO")
    private String idproceso;
    
    public PqrVersionPqrPK() {
    }

    public PqrVersionPqrPK(int idVersionPqr, String idproceso) {
        this.idVersionPqr = idVersionPqr;
        this.idproceso = idproceso;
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
        hash += (int) idVersionPqr;
        hash += (idproceso != null ? idproceso.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrVersionPqrPK)) {
            return false;
        }
        PqrVersionPqrPK other = (PqrVersionPqrPK) object;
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
        return "com.menasoft.entidades.PqrVersionPqrPK[ idVersionPqr=" + idVersionPqr + ", idproceso=" + idproceso + " ]";
    }
    
}
