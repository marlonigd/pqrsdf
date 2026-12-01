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
public class TipoMinutaVO implements Serializable {
    private Integer idTipoMinuta;
    private String nombreTipoMinuta;

    public Integer getIdTipoMinuta() {
        return idTipoMinuta;
    }

    public void setIdTipoMinuta(Integer idTipoMinuta) {
        this.idTipoMinuta = idTipoMinuta;
    }

    public String getNombreTipoMinuta() {
        return nombreTipoMinuta;
    }

    public void setNombreTipoMinuta(String nombreTipoMinuta) {
        this.nombreTipoMinuta = nombreTipoMinuta;
    }
    
    
}
