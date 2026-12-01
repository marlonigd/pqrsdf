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
public class PqrComunicainPK implements Serializable {
    @Basic(optional = false)
    @NotNull
    @Column(name = "TIPO_COMUNICADOIN")
    private char tipoComunicadoin;
    @Basic(optional = false)
    @NotNull
    @Column(name = "SEQUENCIAL_RADICADOIN")
    private int sequencialRadicadoin;

    public PqrComunicainPK() {
    }

    public PqrComunicainPK(char tipoComunicadoin, int sequencialRadicadoin) {
        this.tipoComunicadoin = tipoComunicadoin;
        this.sequencialRadicadoin = sequencialRadicadoin;
    }

    public char getTipoComunicadoin() {
        return tipoComunicadoin;
    }

    public void setTipoComunicadoin(char tipoComunicadoin) {
        this.tipoComunicadoin = tipoComunicadoin;
    }

    public int getSequencialRadicadoin() {
        return sequencialRadicadoin;
    }

    public void setSequencialRadicadoin(int sequencialRadicadoin) {
        this.sequencialRadicadoin = sequencialRadicadoin;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) tipoComunicadoin;
        hash += (int) sequencialRadicadoin;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrComunicainPK)) {
            return false;
        }
        PqrComunicainPK other = (PqrComunicainPK) object;
        if (this.tipoComunicadoin != other.tipoComunicadoin) {
            return false;
        }
        if (this.sequencialRadicadoin != other.sequencialRadicadoin) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrComunicainPK[ tipoComunicadoin=" + tipoComunicadoin + ", sequencialRadicadoin=" + sequencialRadicadoin + " ]";
    }
    
}
