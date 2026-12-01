/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.Soli;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author Administrador
 */
@Local
public interface SoliFacadeLocal {

    void create(Soli soli);

    void edit(Soli soli);

    void remove(Soli soli);

    Soli find(Object id);

    List<Soli> findAll();

    List<Soli> findRange(int[] range);

    int count();

    public Soli findByIdPRoceso(String idProceso);
    
}
