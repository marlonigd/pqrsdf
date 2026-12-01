/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrPqr;
import com.menasoft.VO.BuscarSolicitudVO;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author casa
 */
@Local
public interface PqrPqrFacadeLocal {

    void create(PqrPqr pqrPqr);

    void edit(PqrPqr pqrPqr);

    void remove(PqrPqr pqrPqr);

    PqrPqr find(Object id);

    List<PqrPqr> findAll();

    List<PqrPqr> findRange(int[] range);

    int count();
    
    public List<PqrPqr> findPQRByFiltro(BuscarSolicitudVO filtro);
    
}
