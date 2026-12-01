/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrMenus;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrMenusFacadeLocal {

    void create(PqrMenus pqrMenus);

    void edit(PqrMenus pqrMenus);

    void remove(PqrMenus pqrMenus);

    PqrMenus find(Object id);

    List<PqrMenus> findAll();

    List<PqrMenus> findRange(int[] range);

    int count();

    public List<PqrMenus> findByUsuario(String usuario);
    
}
