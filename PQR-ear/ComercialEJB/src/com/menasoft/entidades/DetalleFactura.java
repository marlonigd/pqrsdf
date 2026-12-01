/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author Administrador
 */
@Entity
@NamedNativeQuery(name = "DetalleFactura.findByFactura", query = "SELECT XNUMERO,XCODIGO,XNOMBRE,REDONDEAR(SUM(XVALOR)) AS TOTAL,REDONDEAR(SUM(XSALDOS)) AS SALDOSFC,\n"
        + "REDONDEAR(SUM(XVLR_FINANCIA)) AS FINANCIACION,\n"
        + "REDONDEAR(SUM(XMESCFA+XMESCA+XMESCAS+XMESCAC+XMESCAF+XMESCFAL+XMESCAL+XMESCALS+XMESCALC+XINT+XCUOTAF))+\n"
        + "REDONDEAR(SUM(XSUBCFA+XSUBCA+XSUBCFAL+XSUBCAL))-REDONDEAR(SUM(XSOBCFA+XSOBCA+XSOBCFAL+XSOBCAL)) AS MES,\n"
        + "REDONDEAR(SUM(XREFCFA+XREFCA+XREFCAS+XREFCAC+XREFCAF+XREFCFAL+XREFCAL+XREFCALS+XREFCALC+XINTACUM+XCUOTAP+XREFSALDOF)) AS REFACTURADO,\n"
        + "REDONDEAR(SUM(XSUBCFA+XSUBCA+XSUBCFAL+XSUBCAL))*-1 AS SUBSIDIO,\n"
        + "REDONDEAR(SUM(XSOBCFA+XSOBCA+XSOBCFAL+XSOBCAL)) AS SOBREPRECIO\n"
        + "FROM DETALLESFACTURA(:FACTURA)\n"
        + "GROUP BY XNUMERO,XCODIGO,XNOMBRE,XORDENIMP\n"
        + "ORDER BY XORDENIMP", resultSetMapping = "mapaDetalle")
@SqlResultSetMapping(name = "mapaDetalle", entities = {
    @EntityResult(entityClass = DetalleFactura.class, fields = {
        @FieldResult(name = "id", column = "XNUMERO"),
        @FieldResult(name = "xcodigo", column = "XCODIGO"),
        @FieldResult(name = "xnombre", column = "XNOMBRE"),
        @FieldResult(name = "total", column = "TOTAL"),
        @FieldResult(name = "saldosfc", column = "SALDOSFC"),
        @FieldResult(name = "financiacion", column = "FINANCIACION"),
        @FieldResult(name = "mes", column = "MES"),
        @FieldResult(name = "refacturado", column = "REFACTURADO"),
        @FieldResult(name = "subsidio", column = "SUBSIDIO"),
        @FieldResult(name = "sobreprecio", column = "SOBREPRECIO")
    })
})
public class DetalleFactura implements Serializable {

    private static final long serialVersionUID = 1L;
//    @Id
    private Integer id;
    @Id
    private String xcodigo;
    private String xnombre;
    private Double total;
    private Double saldosfc;
    private Double financiacion;
    private Double mes;
    private Double refacturado;
    private Double subsidio;
    private Double sobreprecio;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getXcodigo() {
        return xcodigo;
    }

    public void setXcodigo(String xcodigo) {
        this.xcodigo = xcodigo;
    }

    public String getXnombre() {
        return xnombre;
    }

    public void setXnombre(String xnombre) {
        this.xnombre = xnombre;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public Double getSaldosfc() {
        return saldosfc;
    }

    public void setSaldosfc(Double saldosfc) {
        this.saldosfc = saldosfc;
    }

    public Double getFinanciacion() {
        return financiacion;
    }

    public void setFinanciacion(Double financiacion) {
        this.financiacion = financiacion;
    }

    public Double getMes() {
        return mes;
    }

    public void setMes(Double mes) {
        this.mes = mes;
    }

    public Double getRefacturado() {
        return refacturado;
    }

    public void setRefacturado(Double refacturado) {
        this.refacturado = refacturado;
    }

    public Double getSubsidio() {
        return subsidio;
    }

    public void setSubsidio(Double subsidio) {
        this.subsidio = subsidio;
    }

    public Double getSobreprecio() {
        return sobreprecio;
    }

    public void setSobreprecio(Double sobreprecio) {
        this.sobreprecio = sobreprecio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof DetalleFactura)) {
            return false;
        }
        DetalleFactura other = (DetalleFactura) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.DetalleFactura[ id=" + id + " ]";
    }
}
