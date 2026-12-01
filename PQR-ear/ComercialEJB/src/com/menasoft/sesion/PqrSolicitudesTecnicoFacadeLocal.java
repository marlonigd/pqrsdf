/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrSolicitudesTecnico;
import com.menasoft.entidades.PqrVersionPqr;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrSolicitudesTecnicoFacadeLocal {

    void create(PqrSolicitudesTecnico pqrSolicitudesTecnico);

    void edit(PqrSolicitudesTecnico pqrSolicitudesTecnico);

    void remove(PqrSolicitudesTecnico pqrSolicitudesTecnico);

    PqrSolicitudesTecnico find(Object id);

    List<PqrSolicitudesTecnico> findAll();

    List<PqrSolicitudesTecnico> findRange(int[] range);

    int count();

    public Integer contarProcesosByUsuario(String usuario);

    public PqrSolicitudesTecnico findByIdProceso(PqrVersionPqr pqr);

    public List<PqrSolicitudesTecnico> findByTecnicoUsuario(String tecnicoUsuario);
    
}
