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
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "DETAFAC")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Detafac.findAll", query = "SELECT d FROM Detafac d"),
    @NamedQuery(name = "Detafac.findByNumero", query = "SELECT d FROM Detafac d WHERE d.detafacPK.numero = :numero"),
    @NamedQuery(name = "Detafac.findByConcepto", query = "SELECT d FROM Detafac d WHERE d.detafacPK.concepto = :concepto"),
    @NamedQuery(name = "Detafac.findByValor", query = "SELECT d FROM Detafac d WHERE d.valor = :valor"),
    @NamedQuery(name = "Detafac.findBySaldo", query = "SELECT d FROM Detafac d WHERE d.saldo = :saldo"),
    @NamedQuery(name = "Detafac.findByUnidad", query = "SELECT d FROM Detafac d WHERE d.unidad = :unidad"),
    @NamedQuery(name = "Detafac.findByDocumento", query = "SELECT d FROM Detafac d WHERE d.documento = :documento"),
    @NamedQuery(name = "Detafac.findBySaldosFc", query = "SELECT d FROM Detafac d WHERE d.saldosFc = :saldosfc"),
    @NamedQuery(name = "Detafac.findByFinanciacion", query = "SELECT d FROM Detafac d WHERE d.financiacion = :financiacion")})
public class Detafac implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected DetafacPK detafacPK;
    @Column(name = "VALOR")
    private Double valor;
    @Column(name = "SALDO")
    private Double saldo;
    @Column(name = "UNIDAD")
    private Integer unidad;
    @Column(name = "DOCUMENTO")
    private String documento;
    @Column(name = "SALDOS_FC")
    private Double saldosFc;
    @Basic(optional = false)
    @Column(name = "FINANCIACION")
    private Double financiacion;

    public DetafacPK getDetafacPK() {
        return detafacPK;
    }

    public void setDetafacPK(DetafacPK detafacPK) {
        this.detafacPK = detafacPK;
    }
    
    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public Integer getUnidad() {
        return unidad;
    }

    public void setUnidad(Integer unidad) {
        this.unidad = unidad;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public Double getSaldosFc() {
        return saldosFc;
    }

    public void setSaldosFc(Double saldosFc) {
        this.saldosFc = saldosFc;
    }

    public Double getFinanciacion() {
        return financiacion;
    }

    public void setFinanciacion(Double financiacion) {
        this.financiacion = financiacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (detafacPK != null ? detafacPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Detafac)) {
            return false;
        }
        Detafac other = (Detafac) object;
        if ((this.detafacPK == null && other.detafacPK != null) || (this.detafacPK != null && !this.detafacPK.equals(other.detafacPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.Detafac[ id=" + detafacPK.toString() + " ]";
    }
}
