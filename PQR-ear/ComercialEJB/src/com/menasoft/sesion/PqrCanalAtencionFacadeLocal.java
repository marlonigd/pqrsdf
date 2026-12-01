/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrCanalAtencion;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrCanalAtencionFacadeLocal {

    void create(PqrCanalAtencion pqrCanalAtencion);

    void edit(PqrCanalAtencion pqrCanalAtencion);

    void remove(PqrCanalAtencion pqrCanalAtencion);

    PqrCanalAtencion find(Object id);

    List<PqrCanalAtencion> findAll();

    List<PqrCanalAtencion> findRange(int[] range);

    int count();

    public List<PqrCanalAtencion> findByTipoPQR(Integer min, Integer max);

    public PqrCanalAtencion findByCanal(Integer canalAtencion);
    
}
