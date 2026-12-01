/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author Administrador
 */
@Entity
@NamedNativeQuery(name = "EncabezadoFactura.findByCuenta", query = "select m.vlrpagado as vlrpagado,m.fecpago as fecpago,F.NUMERO as numero,F.USUARIO as usuario,M.CEDULA as cedula,F.FECHAEMISION as fechaemision,F.FECHAVENCE as fechavence,\n"
        + "F.FECHACORTE as fechacorte,F.PERIODOI as periodoi,F.PERIODOF as periodof,F.CICLO as ciclo,F.ESTADO as estado,F.CONSUMO as consumo,F.TOTALAPAGAR as totalapagar,F.ATRASOS as atrasos,F.LACTUAL as lactual,F.LANTERIOR as lanterior,\n"
        + "F.USO as uso,F.ESTRATO as estrato,F.CON1 as con1,F.CON2 as con2,F.CON3 as con3,F.CON4 as con4,F.CON5 as con5,F.CON6 as con6,f.ruta as ruta,m.nombre as nombre,F.PERIODO as periodo,\n"
        + "L.FORMA_CALCULO||'-'||L.ESTADO AS CALCULO,e.nombre as nest,f.masiva as masiva,f.impresa as impresa,f.tipo as tipo,\n"
        + "cs.nombre as nuso,(select nombre from nolectura where codigo=L.nolectura) as nolec,\n"
        + "m.direnvio as nenv,m.nmedidor as nomedidor,m.promedio as promedio,m.dir as dir\n"
        + "from facturas f\n"
        + "inner join maestro  m on (m.codigo=f.usuario)\n"
        + "inner join estratos e on (e.codigo=f.estrato)\n"
        + "inner join claser  cs on (cs.codigo=f.uso)\n"
        + "left join lec2004 l on (l.codigo=f.usuario and l.periodo=f.periodo)\n"
        + "where f.usuario=:codigoUsuario and f.estado='P'", resultSetMapping = "mapaEncabezado")
@SqlResultSetMapping(name = "mapaEncabezado", entities = {
    @EntityResult(entityClass = EncabezadoFactura.class, fields = {
        @FieldResult(name = "vlrpagado", column = "vlrpagado"),
        @FieldResult(name = "fecpago", column = "fecpago"),
        @FieldResult(name = "numero", column = "numero"),
        @FieldResult(name = "usuario", column = "usuario"),
        @FieldResult(name = "cedula", column = "cedula"),
        @FieldResult(name = "fechaemision", column = "fechaemision"),
        @FieldResult(name = "fechavence", column = "fechavence"),
        @FieldResult(name = "fechacorte", column = "fechacorte"),
        @FieldResult(name = "periodoi", column = "periodoi"),
        @FieldResult(name = "periodof", column = "periodof"),
        @FieldResult(name = "ciclo", column = "ciclo"),
        @FieldResult(name = "estado", column = "estado"),
        @FieldResult(name = "consumo", column = "consumo"),
        @FieldResult(name = "totalapagar", column = "totalapagar"),
        @FieldResult(name = "atrasos", column = "atrasos"),
        @FieldResult(name = "lactual", column = "lactual"),
        @FieldResult(name = "lanterior", column = "lanterior"),
        @FieldResult(name = "uso", column = "uso"),
        @FieldResult(name = "estrato", column = "estrato"),
        @FieldResult(name = "con1", column = "con1"),
        @FieldResult(name = "con2", column = "con2"),
        @FieldResult(name = "con3", column = "con3"),
        @FieldResult(name = "con4", column = "con4"),
        @FieldResult(name = "con5", column = "con5"),
        @FieldResult(name = "con6", column = "con6"),
        @FieldResult(name = "ruta", column = "ruta"),
        @FieldResult(name = "nombre", column = "nombre"),
        @FieldResult(name = "periodo", column = "periodo"),
        @FieldResult(name = "calculo", column = "calculo"),
        @FieldResult(name = "nest", column = "nest"),
        @FieldResult(name = "masiva", column = "masiva"),
        @FieldResult(name = "impresa", column = "impresa"),
        @FieldResult(name = "tipo", column = "tipo"),
        @FieldResult(name = "nuso", column = "nuso"),
        @FieldResult(name = "nolec", column = "nolec"),
        @FieldResult(name = "nenv", column = "nenv"),
        @FieldResult(name = "nomedidor", column = "nomedidor"),
        @FieldResult(name = "promedio", column = "promedio"),
        @FieldResult(name = "dir", column = "dir")
    })
})
public class EncabezadoFactura implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    //@GeneratedValue(strategy = GenerationType.AUTO)
    private Double numero;
    private Double vlrpagado;
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecpago;
    private String usuario;
    private String cedula;
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaemision;
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechavence;
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechacorte;
    @Temporal(TemporalType.TIMESTAMP)
    private Date periodoi;
    @Temporal(TemporalType.TIMESTAMP)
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numero != null ? numero.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof EncabezadoFactura)) {
            return false;
        }
        EncabezadoFactura other = (EncabezadoFactura) object;
        if ((this.numero == null && other.numero != null) || (this.numero != null && !this.numero.equals(other.numero))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.EncabezadoFactura[ numero=" + numero + " ]";
    }
}
