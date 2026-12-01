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
public class CalcularAlertasVO implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    private String proceso;

    private String respuesta;
    
    private Integer diasFaltantes;

    public String getProceso() {
        return proceso;
    }

    public void setProceso(String proceso) {
        this.proceso = proceso;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }

    public Integer getDiasFaltantes() {
        return diasFaltantes;
    }

    public void setDiasFaltantes(Integer diasFaltantes) {
        this.diasFaltantes = diasFaltantes;
    }
    
    
}
