/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrAuditoria;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrAuditoriaFacadeLocal {

    void create(PqrAuditoria pqrAuditoria);

    void edit(PqrAuditoria pqrAuditoria);

    void remove(PqrAuditoria pqrAuditoria);

    PqrAuditoria find(Object id);

    List<PqrAuditoria> findAll();

    List<PqrAuditoria> findRange(int[] range);

    int count();
    
}
