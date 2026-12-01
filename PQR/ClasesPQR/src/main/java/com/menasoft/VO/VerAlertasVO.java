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
public class VerAlertasVO implements Serializable {

    private String descripcion;
    private int nroRadicado;
    private Date fechaLimite;

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getNroRadicado() {
        return nroRadicado;
    }

    public void setNroRadicado(int nroRadicado) {
        this.nroRadicado = nroRadicado;
    }

    public Date getFechaLimite() {
        return fechaLimite;
    }

    public void setFechaLimite(Date fechaLimite) {
        this.fechaLimite = fechaLimite;
    }
}
