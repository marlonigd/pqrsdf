/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "FACTURAS")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Facturas.findAll", query = "SELECT f FROM Facturas f"),
    @NamedQuery(name = "Facturas.findByNumero", query = "SELECT f FROM Facturas f WHERE f.numero = :numero"),
    @NamedQuery(name = "Facturas.findByUsuario", query = "SELECT f FROM Facturas f WHERE f.usuario = :usuario"),
    @NamedQuery(name = "Facturas.findByFechaemision", query = "SELECT f FROM Facturas f WHERE f.fechaemision = :fechaemision"),
    @NamedQuery(name = "Facturas.findByFechavence", query = "SELECT f FROM Facturas f WHERE f.fechavence = :fechavence"),
    @NamedQuery(name = "Facturas.findByFechacorte", query = "SELECT f FROM Facturas f WHERE f.fechacorte = :fechacorte"),
    @NamedQuery(name = "Facturas.findByPeriodoi", query = "SELECT f FROM Facturas f WHERE f.periodoi = :periodoi"),
    @NamedQuery(name = "Facturas.findByPeriodof", query = "SELECT f FROM Facturas f WHERE f.periodof = :periodof"),
    @NamedQuery(name = "Facturas.findByCiclo", query = "SELECT f FROM Facturas f WHERE f.ciclo = :ciclo"),
    @NamedQuery(name = "Facturas.findByEstado", query = "SELECT f FROM Facturas f WHERE f.estado = :estado"),
    @NamedQuery(name = "Facturas.findByConsumo", query = "SELECT f FROM Facturas f WHERE f.consumo = :consumo"),
    @NamedQuery(name = "Facturas.findByConsareac", query = "SELECT f FROM Facturas f WHERE f.consareac = :consareac"),
    @NamedQuery(name = "Facturas.findByVlracueducto", query = "SELECT f FROM Facturas f WHERE f.vlracueducto = :vlracueducto"),
    @NamedQuery(name = "Facturas.findByVlraseo", query = "SELECT f FROM Facturas f WHERE f.vlraseo = :vlraseo"),
    @NamedQuery(name = "Facturas.findByVlralcant", query = "SELECT f FROM Facturas f WHERE f.vlralcant = :vlralcant"),
    @NamedQuery(name = "Facturas.findByVlrcargof", query = "SELECT f FROM Facturas f WHERE f.vlrcargof = :vlrcargof"),
    @NamedQuery(name = "Facturas.findByCfalcant", query = "SELECT f FROM Facturas f WHERE f.cfalcant = :cfalcant"),
    @NamedQuery(name = "Facturas.findByTazaret", query = "SELECT f FROM Facturas f WHERE f.tazaret = :tazaret"),
    @NamedQuery(name = "Facturas.findByTotalmes", query = "SELECT f FROM Facturas f WHERE f.totalmes = :totalmes"),
    @NamedQuery(name = "Facturas.findByRefaseo", query = "SELECT f FROM Facturas f WHERE f.refaseo = :refaseo"),
    @NamedQuery(name = "Facturas.findByReftaza", query = "SELECT f FROM Facturas f WHERE f.reftaza = :reftaza"),
    @NamedQuery(name = "Facturas.findByRefcargof", query = "SELECT f FROM Facturas f WHERE f.refcargof = :refcargof"),
    @NamedQuery(name = "Facturas.findByRefacueducto", query = "SELECT f FROM Facturas f WHERE f.refacueducto = :refacueducto"),
    @NamedQuery(name = "Facturas.findByRefalcant", query = "SELECT f FROM Facturas f WHERE f.refalcant = :refalcant"),
    @NamedQuery(name = "Facturas.findByRefcfalcant", query = "SELECT f FROM Facturas f WHERE f.refcfalcant = :refcfalcant"),
    @NamedQuery(name = "Facturas.findByTotalref", query = "SELECT f FROM Facturas f WHERE f.totalref = :totalref"),
    @NamedQuery(name = "Facturas.findByIntmes", query = "SELECT f FROM Facturas f WHERE f.intmes = :intmes"),
    @NamedQuery(name = "Facturas.findByIntacumulado", query = "SELECT f FROM Facturas f WHERE f.intacumulado = :intacumulado"),
    @NamedQuery(name = "Facturas.findByInttaza", query = "SELECT f FROM Facturas f WHERE f.inttaza = :inttaza"),
    @NamedQuery(name = "Facturas.findByIntacutasa", query = "SELECT f FROM Facturas f WHERE f.intacutasa = :intacutasa"),
    @NamedQuery(name = "Facturas.findByTotalinteres", query = "SELECT f FROM Facturas f WHERE f.totalinteres = :totalinteres"),
    @NamedQuery(name = "Facturas.findByTotalapagar", query = "SELECT f FROM Facturas f WHERE f.totalapagar = :totalapagar"),
    @NamedQuery(name = "Facturas.findByAbono", query = "SELECT f FROM Facturas f WHERE f.abono = :abono"),
    @NamedQuery(name = "Facturas.findBySaldo", query = "SELECT f FROM Facturas f WHERE f.saldo = :saldo"),
    @NamedQuery(name = "Facturas.findByAtrasos", query = "SELECT f FROM Facturas f WHERE f.atrasos = :atrasos"),
    @NamedQuery(name = "Facturas.findByLactual", query = "SELECT f FROM Facturas f WHERE f.lactual = :lactual"),
    @NamedQuery(name = "Facturas.findByLanterior", query = "SELECT f FROM Facturas f WHERE f.lanterior = :lanterior"),
    @NamedQuery(name = "Facturas.findByEmpresa", query = "SELECT f FROM Facturas f WHERE f.empresa = :empresa"),
    @NamedQuery(name = "Facturas.findByUso", query = "SELECT f FROM Facturas f WHERE f.uso = :uso"),
    @NamedQuery(name = "Facturas.findByEstrato", query = "SELECT f FROM Facturas f WHERE f.estrato = :estrato"),
    @NamedQuery(name = "Facturas.findByCon1", query = "SELECT f FROM Facturas f WHERE f.con1 = :con1"),
    @NamedQuery(name = "Facturas.findByCon2", query = "SELECT f FROM Facturas f WHERE f.con2 = :con2"),
    @NamedQuery(name = "Facturas.findByCon3", query = "SELECT f FROM Facturas f WHERE f.con3 = :con3"),
    @NamedQuery(name = "Facturas.findByCon4", query = "SELECT f FROM Facturas f WHERE f.con4 = :con4"),
    @NamedQuery(name = "Facturas.findByCon5", query = "SELECT f FROM Facturas f WHERE f.con5 = :con5"),
    @NamedQuery(name = "Facturas.findByCon6", query = "SELECT f FROM Facturas f WHERE f.con6 = :con6"),
    @NamedQuery(name = "Facturas.findByFechapago", query = "SELECT f FROM Facturas f WHERE f.fechapago = :fechapago"),
    @NamedQuery(name = "Facturas.findByValorpago", query = "SELECT f FROM Facturas f WHERE f.valorpago = :valorpago"),
    @NamedQuery(name = "Facturas.findByNumrecaudo", query = "SELECT f FROM Facturas f WHERE f.numrecaudo = :numrecaudo"),
    @NamedQuery(name = "Facturas.findByRuta", query = "SELECT f FROM Facturas f WHERE f.ruta = :ruta"),
    @NamedQuery(name = "Facturas.findByPeriodo", query = "SELECT f FROM Facturas f WHERE f.periodo = :periodo"),
    @NamedQuery(name = "Facturas.findByAbacueducto", query = "SELECT f FROM Facturas f WHERE f.abacueducto = :abacueducto"),
    @NamedQuery(name = "Facturas.findByAbtasaret", query = "SELECT f FROM Facturas f WHERE f.abtasaret = :abtasaret"),
    @NamedQuery(name = "Facturas.findByAbinteres", query = "SELECT f FROM Facturas f WHERE f.abinteres = :abinteres"),
    @NamedQuery(name = "Facturas.findByAbalcant", query = "SELECT f FROM Facturas f WHERE f.abalcant = :abalcant"),
    @NamedQuery(name = "Facturas.findByAbaseo", query = "SELECT f FROM Facturas f WHERE f.abaseo = :abaseo"),
    @NamedQuery(name = "Facturas.findByAbcargof", query = "SELECT f FROM Facturas f WHERE f.abcargof = :abcargof"),
    @NamedQuery(name = "Facturas.findByEstadoF", query = "SELECT f FROM Facturas f WHERE f.estadoF = :estadoF"),
    @NamedQuery(name = "Facturas.findByMasiva", query = "SELECT f FROM Facturas f WHERE f.masiva = :masiva"),
    @NamedQuery(name = "Facturas.findByCodUser", query = "SELECT f FROM Facturas f WHERE f.codUser = :codUser"),
    @NamedQuery(name = "Facturas.findByFechaReg", query = "SELECT f FROM Facturas f WHERE f.fechaReg = :fechaReg"),
    @NamedQuery(name = "Facturas.findByEstadoAnt", query = "SELECT f FROM Facturas f WHERE f.estadoAnt = :estadoAnt"),
    @NamedQuery(name = "Facturas.findByCastigada", query = "SELECT f FROM Facturas f WHERE f.castigada = :castigada"),
    @NamedQuery(name = "Facturas.findByVlrMetro3", query = "SELECT f FROM Facturas f WHERE f.vlrMetro3 = :vlrMetro3"),
    @NamedQuery(name = "Facturas.findByTipo", query = "SELECT f FROM Facturas f WHERE f.tipo = :tipo"),
    @NamedQuery(name = "Facturas.findByLlavePeriodo", query = "SELECT f FROM Facturas f WHERE f.llavePeriodo = :llavePeriodo"),
    @NamedQuery(name = "Facturas.findByEquipoGenera", query = "SELECT f FROM Facturas f WHERE f.equipoGenera = :equipoGenera"),
    @NamedQuery(name = "Facturas.findByPagoTotal", query = "SELECT f FROM Facturas f WHERE f.pagoTotal = :pagoTotal"),
    @NamedQuery(name = "Facturas.findByImpresa", query = "SELECT f FROM Facturas f WHERE f.impresa = :impresa")})
public class Facturas implements Serializable {
    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @Column(name = "NUMERO")
    private Double numero;
    @Basic(optional = false)
    @Column(name = "USUARIO")
    private String usuario;
    @Column(name = "FECHAEMISION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaemision;
    @Column(name = "FECHAVENCE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechavence;
    @Column(name = "FECHACORTE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechacorte;
    @Column(name = "PERIODOI")
    @Temporal(TemporalType.TIMESTAMP)
    private Date periodoi;
    @Column(name = "PERIODOF")
    @Temporal(TemporalType.TIMESTAMP)
    private Date periodof;
    @Column(name = "CICLO")
    private String ciclo;
    @Column(name = "ESTADO")
    private Character estado;
    @Column(name = "CONSUMO")
    private Double consumo;
    @Column(name = "CONSAREAC")
    private Double consareac;
    @Column(name = "VLRACUEDUCTO")
    private Double vlracueducto;
    @Column(name = "VLRASEO")
    private Double vlraseo;
    @Column(name = "VLRALCANT")
    private Double vlralcant;
    @Column(name = "VLRCARGOF")
    private Double vlrcargof;
    @Column(name = "CFALCANT")
    private Double cfalcant;
    @Column(name = "TAZARET")
    private Double tazaret;
    @Column(name = "TOTALMES")
    private Double totalmes;
    @Column(name = "REFASEO")
    private Double refaseo;
    @Column(name = "REFTAZA")
    private Double reftaza;
    @Column(name = "REFCARGOF")
    private Double refcargof;
    @Column(name = "REFACUEDUCTO")
    private Double refacueducto;
    @Column(name = "REFALCANT")
    private Double refalcant;
    @Column(name = "REFCFALCANT")
    private Double refcfalcant;
    @Column(name = "TOTALREF")
    private Double totalref;
    @Column(name = "INTMES")
    private Double intmes;
    @Column(name = "INTACUMULADO")
    private Double intacumulado;
    @Column(name = "INTTAZA")
    private Double inttaza;
    @Column(name = "INTACUTASA")
    private Double intacutasa;
    @Column(name = "TOTALINTERES")
    private Double totalinteres;
    @Column(name = "TOTALAPAGAR")
    private Double totalapagar;
    @Column(name = "ABONO")
    private Double abono;
    @Column(name = "SALDO")
    private Double saldo;
    @Column(name = "ATRASOS")
    private Integer atrasos;
    @Column(name = "LACTUAL")
    private Integer lactual;
    @Column(name = "LANTERIOR")
    private Integer lanterior;
    @Column(name = "EMPRESA")
    private String empresa;
    @Column(name = "USO")
    private String uso;
    @Column(name = "ESTRATO")
    private String estrato;
    @Column(name = "CON1")
    private Integer con1;
    @Column(name = "CON2")
    private Integer con2;
    @Column(name = "CON3")
    private Integer con3;
    @Column(name = "CON4")
    private Integer con4;
    @Column(name = "CON5")
    private Integer con5;
    @Column(name = "CON6")
    private Integer con6;
    @Column(name = "FECHAPAGO")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechapago;
    @Column(name = "VALORPAGO")
    private Double valorpago;
    @Column(name = "NUMRECAUDO")
    private Integer numrecaudo;
    @Column(name = "RUTA")
    private String ruta;
    @Column(name = "PERIODO")
    private String periodo;
    @Column(name = "ABACUEDUCTO")
    private Double abacueducto;
    @Column(name = "ABTASARET")
    private Double abtasaret;
    @Column(name = "ABINTERES")
    private Double abinteres;
    @Column(name = "ABALCANT")
    private Double abalcant;
    @Column(name = "ABASEO")
    private Double abaseo;
    @Column(name = "ABCARGOF")
    private Double abcargof;
    @Column(name = "ESTADO_F")
    private Character estadoF;
    @Basic(optional = false)
    @Column(name = "MASIVA")
    private char masiva;
    @Column(name = "COD_USER")
    private String codUser;
    @Column(name = "FECHA_REG")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaReg;
    @Column(name = "ESTADO_ANT")
    private Character estadoAnt;
    @Basic(optional = false)
    @Column(name = "CASTIGADA")
    private char castigada;
    @Column(name = "VLR_METRO3")
    private Integer vlrMetro3;
    @Basic(optional = false)
    @Column(name = "TIPO")
    private char tipo;
    @Basic(optional = false)
    @Column(name = "LLAVE_PERIODO")
    private int llavePeriodo;
    @Column(name = "EQUIPO_GENERA")
    private String equipoGenera;
    @Basic(optional = false)
    @Column(name = "PAGO_TOTAL")
    private char pagoTotal;
    @Basic(optional = false)
    @Column(name = "IMPRESA")
    private char impresa;

    public Facturas() {
    }

    public Facturas(Double numero) {
        this.numero = numero;
    }

    public Facturas(Double numero, String usuario, char masiva, char castigada, char tipo, int llavePeriodo, char pagoTotal, char impresa) {
        this.numero = numero;
        this.usuario = usuario;
        this.masiva = masiva;
        this.castigada = castigada;
        this.tipo = tipo;
        this.llavePeriodo = llavePeriodo;
        this.pagoTotal = pagoTotal;
        this.impresa = impresa;
    }

    public Double getNumero() {
        return numero;
    }

    public void setNumero(Double numero) {
        this.numero = numero;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public Date getFechaemision() {
        return fechaemision;
    }

    public void setFechaemision(Date fechaemision) {
        this.fechaemision = fechaemision;
    }

    public Date getFechavence() {
        return fechavence;
    }

    public void setFechavence(Date fechavence) {
        this.fechavence = fechavence;
    }

    public Date getFechacorte() {
        return fechacorte;
    }

    public void setFechacorte(Date fechacorte) {
        this.fechacorte = fechacorte;
    }

    public Date getPeriodoi() {
        return periodoi;
    }

    public void setPeriodoi(Date periodoi) {
        this.periodoi = periodoi;
    }

    public Date getPeriodof() {
        return periodof;
    }

    public void setPeriodof(Date periodof) {
        this.periodof = periodof;
    }

    public String getCiclo() {
        return ciclo;
    }

    public void setCiclo(String ciclo) {
        this.ciclo = ciclo;
    }

    public Character getEstado() {
        return estado;
    }

    public void setEstado(Character estado) {
        this.estado = estado;
    }

    public Double getConsumo() {
        return consumo;
    }

    public void setConsumo(Double consumo) {
        this.consumo = consumo;
    }

    public Double getConsareac() {
        return consareac;
    }

    public void setConsareac(Double consareac) {
        this.consareac = consareac;
    }

    public Double getVlracueducto() {
        return vlracueducto;
    }

    public void setVlracueducto(Double vlracueducto) {
        this.vlracueducto = vlracueducto;
    }

    public Double getVlraseo() {
        return vlraseo;
    }

    public void setVlraseo(Double vlraseo) {
        this.vlraseo = vlraseo;
    }

    public Double getVlralcant() {
        return vlralcant;
    }

    public void setVlralcant(Double vlralcant) {
        this.vlralcant = vlralcant;
    }

    public Double getVlrcargof() {
        return vlrcargof;
    }

    public void setVlrcargof(Double vlrcargof) {
        this.vlrcargof = vlrcargof;
    }

    public Double getCfalcant() {
        return cfalcant;
    }

    public void setCfalcant(Double cfalcant) {
        this.cfalcant = cfalcant;
    }

    public Double getTazaret() {
        return tazaret;
    }

    public void setTazaret(Double tazaret) {
        this.tazaret = tazaret;
    }

    public Double getTotalmes() {
        return totalmes;
    }

    public void setTotalmes(Double totalmes) {
        this.totalmes = totalmes;
    }

    public Double getRefaseo() {
        return refaseo;
    }

    public void setRefaseo(Double refaseo) {
        this.refaseo = refaseo;
    }

    public Double getReftaza() {
        return reftaza;
    }

    public void setReftaza(Double reftaza) {
        this.reftaza = reftaza;
    }

    public Double getRefcargof() {
        return refcargof;
    }

    public void setRefcargof(Double refcargof) {
        this.refcargof = refcargof;
    }

    public Double getRefacueducto() {
        return refacueducto;
    }

    public void setRefacueducto(Double refacueducto) {
        this.refacueducto = refacueducto;
    }

    public Double getRefalcant() {
        return refalcant;
    }

    public void setRefalcant(Double refalcant) {
        this.refalcant = refalcant;
    }

    public Double getRefcfalcant() {
        return refcfalcant;
    }

    public void setRefcfalcant(Double refcfalcant) {
        this.refcfalcant = refcfalcant;
    }

    public Double getTotalref() {
        return totalref;
    }

    public void setTotalref(Double totalref) {
        this.totalref = totalref;
    }

    public Double getIntmes() {
        return intmes;
    }

    public void setIntmes(Double intmes) {
        this.intmes = intmes;
    }

    public Double getIntacumulado() {
        return intacumulado;
    }

    public void setIntacumulado(Double intacumulado) {
        this.intacumulado = intacumulado;
    }

    public Double getInttaza() {
        return inttaza;
    }

    public void setInttaza(Double inttaza) {
        this.inttaza = inttaza;
    }

    public Double getIntacutasa() {
        return intacutasa;
    }

    public void setIntacutasa(Double intacutasa) {
        this.intacutasa = intacutasa;
    }

    public Double getTotalinteres() {
        return totalinteres;
    }

    public void setTotalinteres(Double totalinteres) {
        this.totalinteres = totalinteres;
    }

    public Double getTotalapagar() {
        return totalapagar;
    }

    public void setTotalapagar(Double totalapagar) {
        this.totalapagar = totalapagar;
    }

    public Double getAbono() {
        return abono;
    }

    public void setAbono(Double abono) {
        this.abono = abono;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public Integer getAtrasos() {
        return atrasos;
    }

    public void setAtrasos(Integer atrasos) {
        this.atrasos = atrasos;
    }

    public Integer getLactual() {
        return lactual;
    }

    public void setLactual(Integer lactual) {
        this.lactual = lactual;
    }

    public Integer getLanterior() {
        return lanterior;
    }

    public void setLanterior(Integer lanterior) {
        this.lanterior = lanterior;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getUso() {
        return uso;
    }

    public void setUso(String uso) {
        this.uso = uso;
    }

    public String getEstrato() {
        return estrato;
    }

    public void setEstrato(String estrato) {
        this.estrato = estrato;
    }

    public Integer getCon1() {
        return con1;
    }

    public void setCon1(Integer con1) {
        this.con1 = con1;
    }

    public Integer getCon2() {
        return con2;
    }

    public void setCon2(Integer con2) {
        this.con2 = con2;
    }

    public Integer getCon3() {
        return con3;
    }

    public void setCon3(Integer con3) {
        this.con3 = con3;
    }

    public Integer getCon4() {
        return con4;
    }

    public void setCon4(Integer con4) {
        this.con4 = con4;
    }

    public Integer getCon5() {
        return con5;
    }

    public void setCon5(Integer con5) {
        this.con5 = con5;
    }

    public Integer getCon6() {
        return con6;
    }

    public void setCon6(Integer con6) {
        this.con6 = con6;
    }

    public Date getFechapago() {
        return fechapago;
    }

    public void setFechapago(Date fechapago) {
        this.fechapago = fechapago;
    }

    public Double getValorpago() {
        return valorpago;
    }

    public void setValorpago(Double valorpago) {
        this.valorpago = valorpago;
    }

    public Integer getNumrecaudo() {
        return numrecaudo;
    }

    public void setNumrecaudo(Integer numrecaudo) {
        this.numrecaudo = numrecaudo;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public Double getAbacueducto() {
        return abacueducto;
    }

    public void setAbacueducto(Double abacueducto) {
        this.abacueducto = abacueducto;
    }

    public Double getAbtasaret() {
        return abtasaret;
    }

    public void setAbtasaret(Double abtasaret) {
        this.abtasaret = abtasaret;
    }

    public Double getAbinteres() {
        return abinteres;
    }

    public void setAbinteres(Double abinteres) {
        this.abinteres = abinteres;
    }

    public Double getAbalcant() {
        return abalcant;
    }

    public void setAbalcant(Double abalcant) {
        this.abalcant = abalcant;
    }

    public Double getAbaseo() {
        return abaseo;
    }

    public void setAbaseo(Double abaseo) {
        this.abaseo = abaseo;
    }

    public Double getAbcargof() {
        return abcargof;
    }

    public void setAbcargof(Double abcargof) {
        this.abcargof = abcargof;
    }

    public Character getEstadoF() {
        return estadoF;
    }

    public void setEstadoF(Character estadoF) {
        this.estadoF = estadoF;
    }

    public char getMasiva() {
        return masiva;
    }

    public void setMasiva(char masiva) {
        this.masiva = masiva;
    }

    public String getCodUser() {
        return codUser;
    }

    public void setCodUser(String codUser) {
        this.codUser = codUser;
    }

    public Date getFechaReg() {
        return fechaReg;
    }

    public void setFechaReg(Date fechaReg) {
        this.fechaReg = fechaReg;
    }

    public Character getEstadoAnt() {
        return estadoAnt;
    }

    public void setEstadoAnt(Character estadoAnt) {
        this.estadoAnt = estadoAnt;
    }

    public char getCastigada() {
        return castigada;
    }

    public void setCastigada(char castigada) {
        this.castigada = castigada;
    }

    public Integer getVlrMetro3() {
        return vlrMetro3;
    }

    public void setVlrMetro3(Integer vlrMetro3) {
        this.vlrMetro3 = vlrMetro3;
    }

    public char getTipo() {
        return tipo;
    }

    public void setTipo(char tipo) {
        this.tipo = tipo;
    }

    public int getLlavePeriodo() {
        return llavePeriodo;
    }

    public void setLlavePeriodo(int llavePeriodo) {
        this.llavePeriodo = llavePeriodo;
    }

    public String getEquipoGenera() {
        return equipoGenera;
    }

    public void setEquipoGenera(String equipoGenera) {
        this.equipoGenera = equipoGenera;
    }

    public char getPagoTotal() {
        return pagoTotal;
    }

    public void setPagoTotal(char pagoTotal) {
        this.pagoTotal = pagoTotal;
    }

    public char getImpresa() {
        return impresa;
    }

    public void setImpresa(char impresa) {
        this.impresa = impresa;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numero != null ? numero.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Facturas)) {
            return false;
        }
        Facturas other = (Facturas) object;
        if ((this.numero == null && other.numero != null) || (this.numero != null && !this.numero.equals(other.numero))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.Facturas[ numero=" + numero + " ]";
    }
    
}
