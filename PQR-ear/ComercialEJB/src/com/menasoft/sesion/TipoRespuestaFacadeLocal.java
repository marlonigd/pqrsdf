/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.TipoRespuesta;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface TipoRespuestaFacadeLocal {

    void create(TipoRespuesta tipoRespuesta);

    void edit(TipoRespuesta tipoRespuesta);

    void remove(TipoRespuesta tipoRespuesta);

    TipoRespuesta find(Object id);

    List<TipoRespuesta> findAll();

    List<TipoRespuesta> findRange(int[] range);

    int count();
    
}
