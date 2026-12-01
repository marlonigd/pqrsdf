/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;

/**
 *
 * @author HOME
 */
public class VerificarAlertasVO implements Serializable {

    private String tituloTipo;
    private int cantidad;
    private String nombreImagen;

    public String getTituloTipo() {
        return tituloTipo;
    }

    public void setTituloTipo(String tituloTipo) {
        this.tituloTipo = tituloTipo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getNombreImagen() {
        return nombreImagen;
    }

    public void setNombreImagen(String nombreImagen) {
        this.nombreImagen = nombreImagen;
    }
}
