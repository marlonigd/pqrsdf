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
public class BuscarSolicitudVO implements Serializable {

    private static final long serialVersionUID = 1L;
    
    private String nroRad;
    private String ctaContrato;
    private String cedPeticionario;
    private Date fechaSolicitud;
    private String codigoUsuario;

    public String getNroRad() {
        return nroRad;
    }

    public void setNroRad(String nroRad) {
        this.nroRad = nroRad;
    }

    public String getCtaContrato() {
        return ctaContrato;
    }

    public void setCtaContrato(String ctaContrato) {
        this.ctaContrato = ctaContrato;
    }

    public String getCedPeticionario() {
        return cedPeticionario;
    }

    public void setCedPeticionario(String cedPeticionario) {
        this.cedPeticionario = cedPeticionario;
    }

    public Date getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(Date fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public String getCodigoUsuario() {
        return codigoUsuario;
    }

    public void setCodigoUsuario(String codigoUsuario) {
        this.codigoUsuario = codigoUsuario;
    }
    
    
    
}
