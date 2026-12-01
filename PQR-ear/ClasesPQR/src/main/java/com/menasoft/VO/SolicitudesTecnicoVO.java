/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author USUARIO
 */
public class SolicitudesTecnicoVO implements Serializable{
    
    private Date fechaInicio;

    private Date fechaFinal;

    private String detalle;

    private Integer idSolicitudTecnico;

    //    private PqrVersionPqr idVersionPqr;
    //
    //    private List<PqrDocumento> pqrDocumentoList;
    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFinal() {
        return fechaFinal;
    }

    public void setFechaFinal(Date fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public Integer getIdSolicitudTecnico() {
        return idSolicitudTecnico;
    }

    public void setIdSolicitudTecnico(Integer idSolicitudTecnico) {
        this.idSolicitudTecnico = idSolicitudTecnico;
    }
    
    
}
