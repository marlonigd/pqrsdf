/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrEstado;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author casa
 */
@Local
public interface PqrEstadoFacadeLocal {

    void create(PqrEstado pqrEstado);

    void edit(PqrEstado pqrEstado);

    void remove(PqrEstado pqrEstado);

    PqrEstado find(Object id);

    List<PqrEstado> findAll();

    List<PqrEstado> findRange(int[] range);

    int count();
    
}
