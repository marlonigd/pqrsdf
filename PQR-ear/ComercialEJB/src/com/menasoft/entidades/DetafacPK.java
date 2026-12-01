/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Embeddable;

/**
 *
 * @author USUARIO
 */
@Embeddable
public class DetafacPK implements Serializable{

    @Basic(optional = false)
    @Column(name = "NUMERO")
    private Double numero;
    @Basic(optional = false)
    @Column(name = "CONCEPTO")
    private String concepto;

    public DetafacPK() {
    }

    public DetafacPK(Double numero, String concepto) {
        this.numero = numero;
        this.concepto = concepto;
    }

    public Double getNumero() {
        return numero;
    }

    public void setNumero(Double numero) {
        this.numero = numero;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) numero.intValue();
        hash += (int) concepto.hashCode();
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof DetafacPK)) {
            return false;
        }
        DetafacPK other = (DetafacPK) object;
        if (!this.numero.equals(other.numero)) {
            return false;
        }
        if (!this.concepto.equals(other.concepto)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrComunicainPK[ tipoComunicadoin=" + numero.toString() + ", sequencialRadicadoin=" + concepto + " ]";
    }
}
