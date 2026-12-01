/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrVersionPqr;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author casa
 */
@Local
public interface PqrVersionPqrFacadeLocal {

    void create(PqrVersionPqr pqrVersionPqr);

    void edit(PqrVersionPqr pqrVersionPqr);

    void remove(PqrVersionPqr pqrVersionPqr);

    PqrVersionPqr find(Object id);

    List<PqrVersionPqr> findAll();

    List<PqrVersionPqr> findRange(int[] range);

    int count();

    public java.util.List<com.menasoft.entidades.PqrVersionPqr> findByIdProceso(java.lang.String idProceso);

    public Integer contarVersiones(String idProceso);

    public PqrVersionPqr findLastVersion(String idProceso);

    public List<PqrVersionPqr> findLastVersionByGrupoTecnico(Integer grupoTecnico);
    
}
