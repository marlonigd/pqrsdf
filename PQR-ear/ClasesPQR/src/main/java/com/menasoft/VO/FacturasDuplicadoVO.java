/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;
import java.util.List;
import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

/**
 *
 * @author Administrador
 */
public class FacturasDuplicadoVO implements Serializable {

    private EncabezadoFVO encabezado;
    private Double cargoFijoAlcantarillado;
    private Double consumoAlcantarillado;
    private Double cargoFijoAcueducto;
    private Double consumoAcueducto;
    private List<DetallesFVO> detalles;
    private List<FinanciacionFVO> financiacion;
    private String codigoBarras;
    /**
     * 1: Imprime Duplicado ; 0: no imprime
     */
    private int esDuplicado;

    public EncabezadoFVO getEncabezado() {
        return encabezado;
    }

    public void setEncabezado(EncabezadoFVO encabezado) {
        this.encabezado = encabezado;
    }

    public List<DetallesFVO> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetallesFVO> detalles) {
        this.detalles = detalles;
    }

    public List<FinanciacionFVO> getFinanciacion() {
        return financiacion;
    }

    public void setFinanciacion(List<FinanciacionFVO> financiacion) {
        this.financiacion = financiacion;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    public Double getCargoFijoAlcantarillado() {
        return cargoFijoAlcantarillado;
    }

    public void setCargoFijoAlcantarillado(Double cargoFijoAlcantarillado) {
        this.cargoFijoAlcantarillado = cargoFijoAlcantarillado;
    }

    public Double getConsumoAlcantarillado() {
        return consumoAlcantarillado;
    }

    public void setConsumoAlcantarillado(Double consumoAlcantarillado) {
        this.consumoAlcantarillado = consumoAlcantarillado;
    }

    public Double getCargoFijoAcueducto() {
        return cargoFijoAcueducto;
    }

    public void setCargoFijoAcueducto(Double cargoFijoAcueducto) {
        this.cargoFijoAcueducto = cargoFijoAcueducto;
    }

    public Double getConsumoAcueducto() {
        return consumoAcueducto;
    }

    public void setConsumoAcueducto(Double consumoAcueducto) {
        this.consumoAcueducto = consumoAcueducto;
    }

    public int getEsDuplicado() {
        return esDuplicado;
    }

    public void setEsDuplicado(int esDuplicado) {
        this.esDuplicado = esDuplicado;
    }

    public JRDataSource getDetallesDS() {
        return new JRBeanCollectionDataSource(detalles);
    }

    public JRDataSource getFinanciacionDS() {
        return new JRBeanCollectionDataSource(financiacion);
    }
}
