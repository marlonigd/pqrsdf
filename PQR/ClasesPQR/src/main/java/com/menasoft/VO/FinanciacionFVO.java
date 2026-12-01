/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Administrador
 */
public class FinanciacionFVO implements Serializable {
    private String id;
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

    public Float getRfCuota() {
        return rfCuota;
    }

    public void setRfCuota(Float rfCuota) {
        this.rfCuota = rfCuota;
    }

    public Double getCuotasatrasadas() {
        return cuotasatrasadas;
    }

    public void setCuotasatrasadas(Double cuotasatrasadas) {
        this.cuotasatrasadas = cuotasatrasadas;
    }
    
    
}
