/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrVersionpqrEstado;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author casa
 */
@Local
public interface PqrVersionpqrEstadoFacadeLocal {

    void create(PqrVersionpqrEstado pqrVersionpqrEstado);

    void edit(PqrVersionpqrEstado pqrVersionpqrEstado);

    void remove(PqrVersionpqrEstado pqrVersionpqrEstado);

    PqrVersionpqrEstado find(Object id);

    List<PqrVersionpqrEstado> findAll();

    List<PqrVersionpqrEstado> findRange(int[] range);

    int count();
    
}
