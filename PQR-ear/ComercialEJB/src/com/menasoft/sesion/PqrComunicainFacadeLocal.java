/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrComunicain;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrComunicainFacadeLocal {

    void create(PqrComunicain pqrComunicain);

    void edit(PqrComunicain pqrComunicain);

    void remove(PqrComunicain pqrComunicain);

    PqrComunicain find(Object id);

    List<PqrComunicain> findAll();

    List<PqrComunicain> findRange(int[] range);

    int count();
    
}
