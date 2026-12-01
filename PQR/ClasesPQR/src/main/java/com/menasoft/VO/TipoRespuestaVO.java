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
public class TipoRespuestaVO implements Serializable {
    
    private Integer idTipoRespuesta;
    private String nombreTipoRespue;

    public Integer getIdTipoRespuesta() {
        return idTipoRespuesta;
    }

    public void setIdTipoRespuesta(Integer idTipoRespuesta) {
        this.idTipoRespuesta = idTipoRespuesta;
    }

    public String getNombreTipoRespue() {
        return nombreTipoRespue;
    }

    public void setNombreTipoRespue(String nombreTipoRespue) {
        this.nombreTipoRespue = nombreTipoRespue;
    }
    
    
}
