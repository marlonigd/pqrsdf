/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;
import java.util.Date;

/**
 * Clase para obtener el encabezado de una factura
 * @author Administrador
 */
public class EncabezadoFVO implements Serializable {
    private Double numero;
    private Double vlrpagado;
    private Date fecpago;
    private String usuario;
    private String cedula;
    private Date fechaemision;
    private Date fechavence;
    private Date fechacorte;
    private Date periodoi;
    private Date periodof;
    private String ciclo;
    private String estado;
    private Double consumo;
    private Double totalapagar;
    private Integer atrasos;
    private Integer lactual;
    private Integer lanterior;
    private String uso;
    private String estrato;
    private Integer con1;
    private Integer con2;
    private Integer con3;
    private Integer con4;
    private Integer con5;
    private Integer con6;
    private String ruta;
    private String nombre;
    private String periodo;
    private String calculo;
    private String nest;
    private char masiva;
    private char impresa;
    private char tipo;
    private String nuso;
    private String nolec;
    private String nenv;
    private Integer nomedidor;
    private Integer promedio;
    private String dir;

    public Double getNumero() {
        return numero;
    }

    public void setNumero(Double numero) {
        this.numero = numero;
    }

    public Double getVlrpagado() {
        return vlrpagado;
    }

    public void setVlrpagado(Double vlrpagado) {
        this.vlrpagado = vlrpagado;
    }

    public Date getFecpago() {
        return fecpago;
    }

    public void setFecpago(Date fecpago) {
        this.fecpago = fecpago;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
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

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Double getConsumo() {
        return consumo;
    }

    public void setConsumo(Double consumo) {
        this.consumo = consumo;
    }

    public Double getTotalapagar() {
        return totalapagar;
    }

    public void setTotalapagar(Double totalapagar) {
        this.totalapagar = totalapagar;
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

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getCalculo() {
        return calculo;
    }

    public void setCalculo(String calculo) {
        this.calculo = calculo;
    }

    public String getNest() {
        return nest;
    }

    public void setNest(String nest) {
        this.nest = nest;
    }

    public char getMasiva() {
        return masiva;
    }

    public void setMasiva(char masiva) {
        this.masiva = masiva;
    }

    public char getImpresa() {
        return impresa;
    }

    public void setImpresa(char impresa) {
        this.impresa = impresa;
    }

    public char getTipo() {
        return tipo;
    }

    public void setTipo(char tipo) {
        this.tipo = tipo;
    }

    public String getNuso() {
        return nuso;
    }

    public void setNuso(String nuso) {
        this.nuso = nuso;
    }

    public String getNolec() {
        return nolec;
    }

    public void setNolec(String nolec) {
        this.nolec = nolec;
    }

    public String getNenv() {
        return nenv;
    }

    public void setNenv(String nenv) {
        this.nenv = nenv;
    }

    public Integer getNomedidor() {
        return nomedidor;
    }

    public void setNomedidor(Integer nomedidor) {
        this.nomedidor = nomedidor;
    }

    public Integer getPromedio() {
        return promedio;
    }

    public void setPromedio(Integer promedio) {
        this.promedio = promedio;
    }

    public String getDir() {
        return dir;
    }

    public void setDir(String dir) {
        this.dir = dir;
    }
    
    
}
