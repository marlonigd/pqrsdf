/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrGrupo;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrGrupoFacadeLocal {

    void create(PqrGrupo pqrGrupo);

    void edit(PqrGrupo pqrGrupo);

    void remove(PqrGrupo pqrGrupo);

    PqrGrupo find(Object id);

    List<PqrGrupo> findAll();

    List<PqrGrupo> findRange(int[] range);

    int count();
    
    public List<PqrGrupo> obtenerGruposPR(String grupoReclamos , String grupoPeticiones);
    
}
