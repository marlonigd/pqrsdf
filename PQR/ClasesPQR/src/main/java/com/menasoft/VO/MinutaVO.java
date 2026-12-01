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
public class MinutaVO implements Serializable {
    private Integer idMinuta;
    private String cuerpoMinuta;
    private String observacionMinuta;
    private TipoMinutaVO tipoMinutaVO;
    private ClaseVO claseVO;

    public Integer getIdMinuta() {
        return idMinuta;
    }

    public void setIdMinuta(Integer idMinuta) {
        this.idMinuta = idMinuta;
    }

    public String getCuerpoMinuta() {
        return cuerpoMinuta;
    }

    public void setCuerpoMinuta(String cuerpoMinuta) {
        this.cuerpoMinuta = cuerpoMinuta;
    }

    public String getObservacionMinuta() {
        return observacionMinuta;
    }

    public void setObservacionMinuta(String observacionMinuta) {
        this.observacionMinuta = observacionMinuta;
    }

    public TipoMinutaVO getTipoMinutaVO() {
        return tipoMinutaVO;
    }

    public void setTipoMinutaVO(TipoMinutaVO tipoMinutaVO) {
        this.tipoMinutaVO = tipoMinutaVO;
    }

    public ClaseVO getClaseVO() {
        return claseVO;
    }

    public void setClaseVO(ClaseVO claseVO) {
        this.claseVO = claseVO;
    }
    
    
}
