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
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Administrador
 */
@Entity
@Table(name = "TARIFAS")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Tarifas.findAll", query = "SELECT t FROM Tarifas t"),
    @NamedQuery(name = "Tarifas.findByEmpresa", query = "SELECT t FROM Tarifas t WHERE t.tarifasPK.empresa = :empresa"),
    @NamedQuery(name = "Tarifas.findByPeriodo", query = "SELECT t FROM Tarifas t WHERE t.tarifasPK.periodo = :periodo"),
    @NamedQuery(name = "Tarifas.findByMes", query = "SELECT t FROM Tarifas t WHERE t.tarifasPK.mes = :mes"),
    @NamedQuery(name = "Tarifas.findByUso", query = "SELECT t FROM Tarifas t WHERE t.tarifasPK.uso = :uso"),
    @NamedQuery(name = "Tarifas.findByEstrato", query = "SELECT t FROM Tarifas t WHERE t.tarifasPK.estrato = :estrato"),
    @NamedQuery(name = "Tarifas.findByConcepto", query = "SELECT t FROM Tarifas t WHERE t.tarifasPK.concepto = :concepto"),
    @NamedQuery(name = "Tarifas.findByValor", query = "SELECT t FROM Tarifas t WHERE t.valor = :valor"),
    @NamedQuery(name = "Tarifas.findBySubsidio", query = "SELECT t FROM Tarifas t WHERE t.subsidio = :subsidio"),
    @NamedQuery(name = "Tarifas.findByAportes", query = "SELECT t FROM Tarifas t WHERE t.aportes = :aportes"),
    @NamedQuery(name = "Tarifas.findByCmo", query = "SELECT t FROM Tarifas t WHERE t.cmo = :cmo"),
    @NamedQuery(name = "Tarifas.findByCmi", query = "SELECT t FROM Tarifas t WHERE t.cmi = :cmi"),
    @NamedQuery(name = "Tarifas.findByCmt", query = "SELECT t FROM Tarifas t WHERE t.cmt = :cmt"),
    @NamedQuery(name = "Tarifas.findByCmr", query = "SELECT t FROM Tarifas t WHERE t.cmr = :cmr"),
    @NamedQuery(name = "Tarifas.findByCma", query = "SELECT t FROM Tarifas t WHERE t.cma = :cma"),
    @NamedQuery(name = "Tarifas.findByRango1", query = "SELECT t FROM Tarifas t WHERE t.rango1 = :rango1"),
    @NamedQuery(name = "Tarifas.findByRango2", query = "SELECT t FROM Tarifas t WHERE t.rango2 = :rango2"),
    @NamedQuery(name = "Tarifas.findByRango3", query = "SELECT t FROM Tarifas t WHERE t.rango3 = :rango3")})
public class Tarifas implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TarifasPK tarifasPK;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "VALOR")
    private Double valor;
    @Column(name = "SUBSIDIO")
    private Double subsidio;
    @Column(name = "APORTES")
    private Double aportes;
    @Basic(optional = false)
    @NotNull
    @Column(name = "CMO")
    private double cmo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "CMI")
    private double cmi;
    @Basic(optional = false)
    @NotNull
    @Column(name = "CMT")
    private double cmt;
    @Column(name = "CMR")
    private Double cmr;
    @Basic(optional = false)
    @NotNull
    @Column(name = "CMA")
    private double cma;
    @Column(name = "RANGO1")
    private Double rango1;
    @Column(name = "RANGO2")
    private Double rango2;
    @Column(name = "RANGO3")
    private Double rango3;

    public Tarifas() {
    }

    public Tarifas(TarifasPK tarifasPK) {
        this.tarifasPK = tarifasPK;
    }

    public Tarifas(TarifasPK tarifasPK, double cmo, double cmi, double cmt, double cma) {
        this.tarifasPK = tarifasPK;
        this.cmo = cmo;
        this.cmi = cmi;
        this.cmt = cmt;
        this.cma = cma;
    }

    public Tarifas(String empresa, int periodo, String mes, String uso, String estrato, String concepto) {
        this.tarifasPK = new TarifasPK(empresa, periodo, mes, uso, estrato, concepto);
    }

    public TarifasPK getTarifasPK() {
        return tarifasPK;
    }

    public void setTarifasPK(TarifasPK tarifasPK) {
        this.tarifasPK = tarifasPK;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public Double getSubsidio() {
        return subsidio;
    }

    public void setSubsidio(Double subsidio) {
        this.subsidio = subsidio;
    }

    public Double getAportes() {
        return aportes;
    }

    public void setAportes(Double aportes) {
        this.aportes = aportes;
    }

    public double getCmo() {
        return cmo;
    }

    public void setCmo(double cmo) {
        this.cmo = cmo;
    }

    public double getCmi() {
        return cmi;
    }

    public void setCmi(double cmi) {
        this.cmi = cmi;
    }

    public double getCmt() {
        return cmt;
    }

    public void setCmt(double cmt) {
        this.cmt = cmt;
    }

    public Double getCmr() {
        return cmr;
    }

    public void setCmr(Double cmr) {
        this.cmr = cmr;
    }

    public double getCma() {
        return cma;
    }

    public void setCma(double cma) {
        this.cma = cma;
    }

    public Double getRango1() {
        return rango1;
    }

    public void setRango1(Double rango1) {
        this.rango1 = rango1;
    }

    public Double getRango2() {
        return rango2;
    }

    public void setRango2(Double rango2) {
        this.rango2 = rango2;
    }

    public Double getRango3() {
        return rango3;
    }

    public void setRango3(Double rango3) {
        this.rango3 = rango3;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tarifasPK != null ? tarifasPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Tarifas)) {
            return false;
        }
        Tarifas other = (Tarifas) object;
        if ((this.tarifasPK == null && other.tarifasPK != null) || (this.tarifasPK != null && !this.tarifasPK.equals(other.tarifasPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.Tarifas[ tarifasPK=" + tarifasPK + " ]";
    }
    
}
