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
@NamedNativeQuery(name = "Financiacion.findByUsuario", query = "select codigo,fecha,vlrinicial,saldo,vlrcuota,nocuotas,NOCUOTAS-pagadas as pendientes,\n"
        + "RF_CUOTA,(RF_CUOTA/vlrcuota) as cuotasatrasadas from financia\n"
        + "where codigo=:Codigousuario and estado='P'", resultSetMapping = "mapaFinancia")
@SqlResultSetMapping(name = "mapaFinancia", entities = {
    @EntityResult(entityClass = FinanciacionFactura.class, fields = {
        @FieldResult(name = "id", column = "codigo"),
        @FieldResult(name = "fecha", column = "fecha"),
        @FieldResult(name = "vlrinicial", column = "vlrinicial"),
        @FieldResult(name = "saldo", column = "saldo"),
        @FieldResult(name = "valorcuota", column = "vlrcuota"),
        @FieldResult(name = "nocuotas", column = "nocuotas"),
        @FieldResult(name = "pendientes", column = "pendientes"),
        @FieldResult(name = "rfCuota", column = "RF_CUOTA"),
        @FieldResult(name = "cuotasatrasadas", column = "cuotasatrasadas")
    })
})
public class FinanciacionFactura implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    private Double vlrinicial;
    private Double saldo;
    private Double valorcuota;
    private Integer nocuotas;
    private Integer pendientes;
    private Float rfCuota;
    private Double cuotasatrasadas;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Double getVlrinicial() {
        return vlrinicial;
    }

    public void setVlrinicial(Double vlrinicial) {
        this.vlrinicial = vlrinicial;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public Double getValorcuota() {
        return valorcuota;
    }

    public void setValorcuota(Double valorcuota) {
        this.valorcuota = valorcuota;
    }

    public Integer getNocuotas() {
        return nocuotas;
    }

    public void setNocuotas(Integer nocuotas) {
        this.nocuotas = nocuotas;
    }

    public Integer getPendientes() {
        return pendientes;
    }

    public void setPendientes(Integer pendientes) {
        this.pendientes = pendientes;
    }

    public Double getCuotasatrasadas() {
        return cuotasatrasadas;
    }

    public void setCuotasatrasadas(Double cuotasatrasadas) {
        this.cuotasatrasadas = cuotasatrasadas;
    }

    public Float getRfCuota() {
        return rfCuota;
    }

    public void setRfCuota(Float rfCuota) {
        this.rfCuota = rfCuota;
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
        if (!(object instanceof FinanciacionFactura)) {
            return false;
        }
        FinanciacionFactura other = (FinanciacionFactura) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.FinanciacionFactura[ id=" + id + " ]";
    }
}
