/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrSolicitante;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author casa
 */
@Local
public interface PqrSolicitanteFacadeLocal {

    void create(PqrSolicitante pqrSolicitante);

    void edit(PqrSolicitante pqrSolicitante);

    void remove(PqrSolicitante pqrSolicitante);

    PqrSolicitante find(Object id);

    List<PqrSolicitante> findAll();

    List<PqrSolicitante> findRange(int[] range);

    int count();

    public com.menasoft.entidades.PqrSolicitante findByCedula(java.lang.Integer cedula);
    
}
