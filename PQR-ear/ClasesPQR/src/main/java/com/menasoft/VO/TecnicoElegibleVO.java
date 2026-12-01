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
public class TecnicoElegibleVO implements Serializable {

    private String usuario;
    private Integer numeroProcesos;

    public TecnicoElegibleVO(String usuario, Integer numeroProcesos) {
        this.usuario = usuario;
        this.numeroProcesos = numeroProcesos;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public Integer getNumeroProcesos() {
        return numeroProcesos;
    }

    public void setNumeroProcesos(Integer numeroProcesos) {
        this.numeroProcesos = numeroProcesos;
    }

    @Override
    public String toString() {
        return this.usuario + " " + this.numeroProcesos.toString();
    }
}
