/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author HOME
 */
public class ProcesarInformacionCampo1VO implements Serializable {

    private String nroRadiSolicitud;
    private String DescripcionSolicitud;
    private String nroCtaContrato;
    private String cedulaPeticionario;
    private String direccionPredio;
    private Date fechaSolicitud;
    private Date fechaInRequerimiento;
    private Date fechaFinRequerimiento;
    private String tecnicoEjecutorResponsable;
    private String DescripcionRequerimientoInformacion;
    private String observaciones;

    public String getNroRadiSolicitud() {
        return nroRadiSolicitud;
    }

    public void setNroRadiSolicitud(String nroRadiSolicitud) {
        this.nroRadiSolicitud = nroRadiSolicitud;
    }

    public String getDescripcionSolicitud() {
        return DescripcionSolicitud;
    }

    public void setDescripcionSolicitud(String DescripcionSolicitud) {
        this.DescripcionSolicitud = DescripcionSolicitud;
    }

    public String getNroCtaContrato() {
        return nroCtaContrato;
    }

    public void setNroCtaContrato(String nroCtaContrato) {
        this.nroCtaContrato = nroCtaContrato;
    }

    public String getCedulaPeticionario() {
        return cedulaPeticionario;
    }

    public void setCedulaPeticionario(String cedulaPeticionario) {
        this.cedulaPeticionario = cedulaPeticionario;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public Date getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(Date fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public Date getFechaInRequerimiento() {
        return fechaInRequerimiento;
    }

    public void setFechaInRequerimiento(Date fechaInRequerimiento) {
        this.fechaInRequerimiento = fechaInRequerimiento;
    }

    public Date getFechaFinRequerimiento() {
        return fechaFinRequerimiento;
    }

    public void setFechaFinRequerimiento(Date fechaFinRequerimiento) {
        this.fechaFinRequerimiento = fechaFinRequerimiento;
    }

    public String getTecnicoEjecutorResponsable() {
        return tecnicoEjecutorResponsable;
    }

    public void setTecnicoEjecutorResponsable(String tecnicoEjecutorResponsable) {
        this.tecnicoEjecutorResponsable = tecnicoEjecutorResponsable;
    }

    public String getDescripcionRequerimientoInformacion() {
        return DescripcionRequerimientoInformacion;
    }

    public void setDescripcionRequerimientoInformacion(String DescripcionRequerimientoInformacion) {
        this.DescripcionRequerimientoInformacion = DescripcionRequerimientoInformacion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}
