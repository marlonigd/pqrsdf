/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrComunicaout;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrComunicaoutFacadeLocal {

    void create(PqrComunicaout pqrComunicaout);

    void edit(PqrComunicaout pqrComunicaout);

    void remove(PqrComunicaout pqrComunicaout);

    PqrComunicaout find(Object id);

    List<PqrComunicaout> findAll();

    List<PqrComunicaout> findRange(int[] range);

    int count();
    
}
