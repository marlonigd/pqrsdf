/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrTipoNotificacion;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author Administrador
 */
@Local
public interface PqrTipoNotificacionFacadeLocal {

    void create(PqrTipoNotificacion pqrTipoNotificacion);

    void edit(PqrTipoNotificacion pqrTipoNotificacion);

    void remove(PqrTipoNotificacion pqrTipoNotificacion);

    PqrTipoNotificacion find(Object id);

    List<PqrTipoNotificacion> findAll();

    List<PqrTipoNotificacion> findRange(int[] range);

    int count();
    
}
