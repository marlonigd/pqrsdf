/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrSubgrupo;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author casa
 */
@Local
public interface PqrSubgrupoFacadeLocal {

    void create(PqrSubgrupo pqrSubgrupo);

    void edit(PqrSubgrupo pqrSubgrupo);

    void remove(PqrSubgrupo pqrSubgrupo);

    PqrSubgrupo find(Object id);

    List<PqrSubgrupo> findAll();

    List<PqrSubgrupo> findRange(int[] range);

    int count();
    
}
