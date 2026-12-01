/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrClasificacion;
import com.menasoft.entidades.PqrMinutas;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrMinutasFacadeLocal {

    void create(PqrMinutas pqrMinutas);

    void edit(PqrMinutas pqrMinutas);

    void remove(PqrMinutas pqrMinutas);

    PqrMinutas find(Object id);

    List<PqrMinutas> findAll();

    List<PqrMinutas> findRange(int[] range);

    int count();

    public List<PqrMinutas> findbyClase(PqrClasificacion idPqrClasificacion);
    
}
