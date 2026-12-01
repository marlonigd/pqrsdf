/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;

/**
 *
 * @author Administrador
 */
public class DetallesFVO implements Serializable{
    private Integer id;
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
    
    
    
}
