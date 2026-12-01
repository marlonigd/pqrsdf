/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrTipo;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author casa
 */
@Local
public interface PqrTipoFacadeLocal {

    void create(PqrTipo pqrTipo);

    void edit(PqrTipo pqrTipo);

    void remove(PqrTipo pqrTipo);

    PqrTipo find(Object id);

    List<PqrTipo> findAll();

    List<PqrTipo> findRange(int[] range);

    int count();
    
}
