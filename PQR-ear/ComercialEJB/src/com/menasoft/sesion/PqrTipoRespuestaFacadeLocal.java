/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrTipoRespuesta;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author Administrador
 */
@Local
public interface PqrTipoRespuestaFacadeLocal {

    void create(PqrTipoRespuesta pqrTipoRespuesta);

    void edit(PqrTipoRespuesta pqrTipoRespuesta);

    void remove(PqrTipoRespuesta pqrTipoRespuesta);

    PqrTipoRespuesta find(Object id);

    List<PqrTipoRespuesta> findAll();

    List<PqrTipoRespuesta> findRange(int[] range);

    int count();
    
}
