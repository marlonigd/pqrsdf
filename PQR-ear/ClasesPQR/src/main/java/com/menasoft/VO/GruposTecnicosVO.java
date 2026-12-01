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
public class GruposTecnicosVO implements Serializable{
    
    private Integer grupoTecnico;
    
    private String nombreGrupoTecnico;

    public Integer getGrupoTecnico() {
        return grupoTecnico;
    }

    public void setGrupoTecnico(Integer grupoTecnico) {
        this.grupoTecnico = grupoTecnico;
    }

    public String getNombreGrupoTecnico() {
        return nombreGrupoTecnico;
    }

    public void setNombreGrupoTecnico(String nombreGrupoTecnico) {
        this.nombreGrupoTecnico = nombreGrupoTecnico;
    }
    
    
    
}
