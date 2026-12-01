/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrPasos;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author casa
 */
@Local
public interface PqrPasosFacadeLocal {

    void create(PqrPasos pqrPasos);

    void edit(PqrPasos pqrPasos);

    void remove(PqrPasos pqrPasos);

    PqrPasos find(Object id);

    List<PqrPasos> findAll();

    List<PqrPasos> findRange(int[] range);

    int count();

    public PqrPasos obtenerUltimoPaso(String idProceso);
    
}
