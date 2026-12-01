/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.Barrios;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author Administrador
 */
@Local
public interface BarriosFacadeLocal {

    void create(Barrios barrios);

    void edit(Barrios barrios);

    void remove(Barrios barrios);

    Barrios find(Object id);

    List<Barrios> findAll();

    List<Barrios> findRange(int[] range);

    int count();
    
}
