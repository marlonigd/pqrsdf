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
public class ServicioPrestadoVO implements Serializable {

    private Integer idServicioPrestado;
    private String nombreServicioPrestado;

    public Integer getIdServicioPrestado() {
        return idServicioPrestado;
    }

    public void setIdServicioPrestado(Integer idServicioPrestado) {
        this.idServicioPrestado = idServicioPrestado;
    }

    public String getNombreServicioPrestado() {
        return nombreServicioPrestado;
    }

    public void setNombreServicioPrestado(String nombreServicioPrestado) {
        this.nombreServicioPrestado = nombreServicioPrestado;
    }
    
    
}
