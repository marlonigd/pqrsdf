/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrTipoMinutas;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrTipoMinutasFacadeLocal {

    void create(PqrTipoMinutas pqrTipoMinutas);

    void edit(PqrTipoMinutas pqrTipoMinutas);

    void remove(PqrTipoMinutas pqrTipoMinutas);

    PqrTipoMinutas find(Object id);

    List<PqrTipoMinutas> findAll();

    List<PqrTipoMinutas> findRange(int[] range);

    int count();
    
}
