/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrTiemposPqr;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrTiemposPqrFacadeLocal {

    void create(PqrTiemposPqr pqrTiemposPqr);

    void edit(PqrTiemposPqr pqrTiemposPqr);

    void remove(PqrTiemposPqr pqrTiemposPqr);

    PqrTiemposPqr find(Object id);

    List<PqrTiemposPqr> findAll();

    List<PqrTiemposPqr> findRange(int[] range);

    int count();
    
}
