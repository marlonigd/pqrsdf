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
public class TipoSubGrupoVO implements Serializable {

    private int id;
    private String nombre;
    private String idSubgrupo;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdSubgrupo() {
        return idSubgrupo;
    }

    public void setIdSubgrupo(String idSubgrupo) {
        this.idSubgrupo = idSubgrupo;
    }
}
