/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;

/**
 *
 * @author Iván Vargas
 */
public class ClaseVO implements Serializable {

    private int codigo;
    private String clase;
    private String accionOperacion;
    private String tipoServicio;

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getClase() {
        return clase;
    }

    public void setClase(String clase) {
        this.clase = clase;
    }

    public String getAccionOperacion() {
        return accionOperacion;
    }

    public void setAccionOperacion(String accionOperacion) {
        this.accionOperacion = accionOperacion;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    
}
