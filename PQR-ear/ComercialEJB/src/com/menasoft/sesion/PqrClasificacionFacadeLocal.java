/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrClasificacion;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author casa
 */
@Local
public interface PqrClasificacionFacadeLocal {

    void create(PqrClasificacion pqrClasificacion);

    void edit(PqrClasificacion pqrClasificacion);

    void remove(PqrClasificacion pqrClasificacion);

    PqrClasificacion find(Object id);

    List<PqrClasificacion> findAll();

    List<PqrClasificacion> findRange(int[] range);

    int count();

    public List<PqrClasificacion> obtenerClasificacionPorIdTipoSubgrupo(String idTipoSubgrupo);
    
}
