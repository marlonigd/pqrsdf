/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrGruposTecnicos;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrGruposTecnicosFacadeLocal {

    void create(PqrGruposTecnicos pqrGruposTecnicos);

    void edit(PqrGruposTecnicos pqrGruposTecnicos);

    void remove(PqrGruposTecnicos pqrGruposTecnicos);

    PqrGruposTecnicos find(Object id);

    List<PqrGruposTecnicos> findAll();

    List<PqrGruposTecnicos> findRange(int[] range);

    int count();
    
}
