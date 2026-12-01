/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrRoles;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrRolesFacadeLocal {

    void create(PqrRoles pqrRoles);

    void edit(PqrRoles pqrRoles);

    void remove(PqrRoles pqrRoles);

    PqrRoles find(Object id);

    List<PqrRoles> findAll();

    List<PqrRoles> findRange(int[] range);

    int count();
    
}
