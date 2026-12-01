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

/**
 *
 * @author USUARIO
 */
@Embeddable
public class PqrComunicaoutPK implements Serializable {
    @Basic(optional = false)
    @NotNull
    @Column(name = "TIPO_COMUNICADOOUT")
    private char tipoComunicadoout;
    @Basic(optional = false)
    @NotNull
    @Column(name = "SEQUENCIAL_RADICADOOUT")
    private int sequencialRadicadoout;

    public PqrComunicaoutPK() {
    }

    public PqrComunicaoutPK(char tipoComunicadoout, int sequencialRadicadoout) {
        this.tipoComunicadoout = tipoComunicadoout;
        this.sequencialRadicadoout = sequencialRadicadoout;
    }

    public char getTipoComunicadoout() {
        return tipoComunicadoout;
    }

    public void setTipoComunicadoout(char tipoComunicadoout) {
        this.tipoComunicadoout = tipoComunicadoout;
    }

    public int getSequencialRadicadoout() {
        return sequencialRadicadoout;
    }

    public void setSequencialRadicadoout(int sequencialRadicadoout) {
        this.sequencialRadicadoout = sequencialRadicadoout;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) tipoComunicadoout;
        hash += (int) sequencialRadicadoout;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrComunicaoutPK)) {
            return false;
        }
        PqrComunicaoutPK other = (PqrComunicaoutPK) object;
        if (this.tipoComunicadoout != other.tipoComunicadoout) {
            return false;
        }
        if (this.sequencialRadicadoout != other.sequencialRadicadoout) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrComunicaoutPK[ tipoComunicadoout=" + tipoComunicadoout + ", sequencialRadicadoout=" + sequencialRadicadoout + " ]";
    }
    
}
