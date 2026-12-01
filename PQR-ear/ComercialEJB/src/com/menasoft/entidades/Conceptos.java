/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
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
@Table(name = "CONCEPTOS")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Conceptos.findAll", query = "SELECT c FROM Conceptos c"),
    @NamedQuery(name = "Conceptos.findByCodigo", query = "SELECT c FROM Conceptos c WHERE c.codigo = :codigo"),
    @NamedQuery(name = "Conceptos.findByNombre", query = "SELECT c FROM Conceptos c WHERE c.nombre = :nombre"),
    @NamedQuery(name = "Conceptos.findByTipo", query = "SELECT c FROM Conceptos c WHERE c.tipo = :tipo"),
    @NamedQuery(name = "Conceptos.findByOrdenimp", query = "SELECT c FROM Conceptos c WHERE c.ordenimp = :ordenimp"),
    @NamedQuery(name = "Conceptos.findByIndicadoriva", query = "SELECT c FROM Conceptos c WHERE c.indicadoriva = :indicadoriva"),
    @NamedQuery(name = "Conceptos.findByIndicadorRecargo", query = "SELECT c FROM Conceptos c WHERE c.indicadorRecargo = :indicadorRecargo"),
    @NamedQuery(name = "Conceptos.findByCodInteres", query = "SELECT c FROM Conceptos c WHERE c.codInteres = :codInteres"),
    @NamedQuery(name = "Conceptos.findByGeninteres", query = "SELECT c FROM Conceptos c WHERE c.geninteres = :geninteres"),
    @NamedQuery(name = "Conceptos.findByBasico", query = "SELECT c FROM Conceptos c WHERE c.basico = :basico"),
    @NamedQuery(name = "Conceptos.findByOrdensaldo", query = "SELECT c FROM Conceptos c WHERE c.ordensaldo = :ordensaldo"),
    @NamedQuery(name = "Conceptos.findBySubsidio", query = "SELECT c FROM Conceptos c WHERE c.subsidio = :subsidio"),
    @NamedQuery(name = "Conceptos.findByImprimir", query = "SELECT c FROM Conceptos c WHERE c.imprimir = :imprimir"),
    @NamedQuery(name = "Conceptos.findByCodContable", query = "SELECT c FROM Conceptos c WHERE c.codContable = :codContable"),
    @NamedQuery(name = "Conceptos.findByCodMaestro", query = "SELECT c FROM Conceptos c WHERE c.codMaestro = :codMaestro"),
    @NamedQuery(name = "Conceptos.findByNmaestro", query = "SELECT c FROM Conceptos c WHERE c.nmaestro = :nmaestro"),
    @NamedQuery(name = "Conceptos.findByCastigados", query = "SELECT c FROM Conceptos c WHERE c.castigados = :castigados"),
    @NamedQuery(name = "Conceptos.findByMostrar", query = "SELECT c FROM Conceptos c WHERE c.mostrar = :mostrar"),
    @NamedQuery(name = "Conceptos.findByVigAnterior", query = "SELECT c FROM Conceptos c WHERE c.vigAnterior = :vigAnterior"),
    @NamedQuery(name = "Conceptos.findByAgrupaporVigant", query = "SELECT c FROM Conceptos c WHERE c.agrupaporVigant = :agrupaporVigant"),
    @NamedQuery(name = "Conceptos.findByCodRefacturado", query = "SELECT c FROM Conceptos c WHERE c.codRefacturado = :codRefacturado"),
    @NamedQuery(name = "Conceptos.findByMes", query = "SELECT c FROM Conceptos c WHERE c.mes = :mes"),
    @NamedQuery(name = "Conceptos.findByDescontar", query = "SELECT c FROM Conceptos c WHERE c.descontar = :descontar"),
    @NamedQuery(name = "Conceptos.findBySinRefacturado", query = "SELECT c FROM Conceptos c WHERE c.sinRefacturado = :sinRefacturado"),
    @NamedQuery(name = "Conceptos.findByValor", query = "SELECT c FROM Conceptos c WHERE c.valor = :valor")})
public class Conceptos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "CODIGO")
    private String codigo;
    @Basic(optional = false)
    @Column(name = "NOMBRE")
    private String nombre;
    @Column(name = "TIPO")
    private Character tipo;
    @Column(name = "ORDENIMP")
    private Integer ordenimp;
    @Basic(optional = false)
    @Column(name = "INDICADORIVA")
    private char indicadoriva;
    @Basic(optional = false)
    @Column(name = "INDICADOR_RECARGO")
    private String indicadorRecargo;
    @Column(name = "COD_INTERES")
    private String codInteres;
    @Column(name = "GENINTERES")
    private Character geninteres;
    @Column(name = "BASICO")
    private Short basico;
    @Column(name = "ORDENSALDO")
    private Short ordensaldo;
    @Basic(optional = false)
    @Column(name = "SUBSIDIO")
    private char subsidio;
    @Basic(optional = false)
    @Column(name = "IMPRIMIR")
    private char imprimir;
    @Column(name = "COD_CONTABLE")
    private String codContable;
    @Column(name = "COD_MAESTRO")
    private String codMaestro;
    @Column(name = "NMAESTRO")
    private String nmaestro;
    @Basic(optional = false)
    @Column(name = "CASTIGADOS")
    private char castigados;
    @Basic(optional = false)
    @Column(name = "MOSTRAR")
    private char mostrar;
    @Basic(optional = false)
    @Column(name = "VIG_ANTERIOR")
    private char vigAnterior;
    @Column(name = "AGRUPAPOR_VIGANT")
    private String agrupaporVigant;
    @Basic(optional = false)
    @Column(name = "COD_REFACTURADO")
    private String codRefacturado;
    @Basic(optional = false)
    @Column(name = "MES")
    private char mes;
    @Column(name = "DESCONTAR")
    private Short descontar;
    @Basic(optional = false)
    @Column(name = "SIN_REFACTURADO")
    private char sinRefacturado;
    @Basic(optional = false)
    @Column(name = "VALOR")
    private double valor;

    public Conceptos() {
    }

    public Conceptos(String codigo) {
        this.codigo = codigo;
    }

    public Conceptos(String codigo, String nombre, char indicadoriva, String indicadorRecargo, char subsidio, char imprimir, char castigados, char mostrar, char vigAnterior, String codRefacturado, char mes, char sinRefacturado, double valor) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.indicadoriva = indicadoriva;
        this.indicadorRecargo = indicadorRecargo;
        this.subsidio = subsidio;
        this.imprimir = imprimir;
        this.castigados = castigados;
        this.mostrar = mostrar;
        this.vigAnterior = vigAnterior;
        this.codRefacturado = codRefacturado;
        this.mes = mes;
        this.sinRefacturado = sinRefacturado;
        this.valor = valor;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Character getTipo() {
        return tipo;
    }

    public void setTipo(Character tipo) {
        this.tipo = tipo;
    }

    public Integer getOrdenimp() {
        return ordenimp;
    }

    public void setOrdenimp(Integer ordenimp) {
        this.ordenimp = ordenimp;
    }

    public char getIndicadoriva() {
        return indicadoriva;
    }

    public void setIndicadoriva(char indicadoriva) {
        this.indicadoriva = indicadoriva;
    }

    public String getIndicadorRecargo() {
        return indicadorRecargo;
    }

    public void setIndicadorRecargo(String indicadorRecargo) {
        this.indicadorRecargo = indicadorRecargo;
    }

    public String getCodInteres() {
        return codInteres;
    }

    public void setCodInteres(String codInteres) {
        this.codInteres = codInteres;
    }

    public Character getGeninteres() {
        return geninteres;
    }

    public void setGeninteres(Character geninteres) {
        this.geninteres = geninteres;
    }

    public Short getBasico() {
        return basico;
    }

    public void setBasico(Short basico) {
        this.basico = basico;
    }

    public Short getOrdensaldo() {
        return ordensaldo;
    }

    public void setOrdensaldo(Short ordensaldo) {
        this.ordensaldo = ordensaldo;
    }

    public char getSubsidio() {
        return subsidio;
    }

    public void setSubsidio(char subsidio) {
        this.subsidio = subsidio;
    }

    public char getImprimir() {
        return imprimir;
    }

    public void setImprimir(char imprimir) {
        this.imprimir = imprimir;
    }

    public String getCodContable() {
        return codContable;
    }

    public void setCodContable(String codContable) {
        this.codContable = codContable;
    }

    public String getCodMaestro() {
        return codMaestro;
    }

    public void setCodMaestro(String codMaestro) {
        this.codMaestro = codMaestro;
    }

    public String getNmaestro() {
        return nmaestro;
    }

    public void setNmaestro(String nmaestro) {
        this.nmaestro = nmaestro;
    }

    public char getCastigados() {
        return castigados;
    }

    public void setCastigados(char castigados) {
        this.castigados = castigados;
    }

    public char getMostrar() {
        return mostrar;
    }

    public void setMostrar(char mostrar) {
        this.mostrar = mostrar;
    }

    public char getVigAnterior() {
        return vigAnterior;
    }

    public void setVigAnterior(char vigAnterior) {
        this.vigAnterior = vigAnterior;
    }

    public String getAgrupaporVigant() {
        return agrupaporVigant;
    }

    public void setAgrupaporVigant(String agrupaporVigant) {
        this.agrupaporVigant = agrupaporVigant;
    }

    public String getCodRefacturado() {
        return codRefacturado;
    }

    public void setCodRefacturado(String codRefacturado) {
        this.codRefacturado = codRefacturado;
    }

    public char getMes() {
        return mes;
    }

    public void setMes(char mes) {
        this.mes = mes;
    }

    public Short getDescontar() {
        return descontar;
    }

    public void setDescontar(Short descontar) {
        this.descontar = descontar;
    }

    public char getSinRefacturado() {
        return sinRefacturado;
    }

    public void setSinRefacturado(char sinRefacturado) {
        this.sinRefacturado = sinRefacturado;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (codigo != null ? codigo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Conceptos)) {
            return false;
        }
        Conceptos other = (Conceptos) object;
        if ((this.codigo == null && other.codigo != null) || (this.codigo != null && !this.codigo.equals(other.codigo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.Conceptos[ codigo=" + codigo + " ]";
    }
    
}
