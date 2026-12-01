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
public class ProcesarInformacionCampoAnexosVO implements Serializable {

    private String nombreArchivo;
    private Date fechaArchivo;

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public Date getFechaArchivo() {
        return fechaArchivo;
    }

    public void setFechaArchivo(Date fechaArchivo) {
        this.fechaArchivo = fechaArchivo;
    }
}
