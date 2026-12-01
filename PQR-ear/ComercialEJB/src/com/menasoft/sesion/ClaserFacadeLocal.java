/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.Claser;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface ClaserFacadeLocal {

    void create(Claser claser);

    void edit(Claser claser);

    void remove(Claser claser);

    Claser find(Object id);

    List<Claser> findAll();

    List<Claser> findRange(int[] range);

    int count();
    
}
