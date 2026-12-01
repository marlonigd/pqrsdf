/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.util.Date;

/**
 *
 * @author HOME
 */
public class PQRSoporteJuridicoVO {

   private int nroRequerimiento;
    private String descripcion;
    private Date fechaCreacion;
    private Date fechaLimite;
    private String tecnicoAsignado;

    public PQRSoporteJuridicoVO() {
    }

    public int getNroRequerimiento() {
        return nroRequerimiento;
    }

    public void setNroRequerimiento(int nroRequerimiento) {
        this.nroRequerimiento = nroRequerimiento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Date getFechaLimite() {
        return fechaLimite;
    }

    public void setFechaLimite(Date fechaLimite) {
        this.fechaLimite = fechaLimite;
    }

    public String getTecnicoAsignado() {
        return tecnicoAsignado;
    }

    public void setTecnicoAsignado(String tecnicoAsignado) {
        this.tecnicoAsignado = tecnicoAsignado;
    }
}
