/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;

/**
 *
 * @author USUARIO
 */
public class EstadoOperacionVO implements Serializable{
    /**
     * Código de resultado 1:resultado correcto ;0: resultado errado 
     */
    private Integer codigoResultado;
    /**
     * Mensaje del código de respuesta
     */
    private String mensaje;
    /**
     * Suceso por el cual no se concreta la operación
     * Retorna vacio si la respuesta es correcta
     */
    private String motivo;

    public Integer getCodigoResultado() {
        return codigoResultado;
    }

    public void setCodigoResultado(Integer codigoResultado) {
        this.codigoResultado = codigoResultado;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }
    
    
}
