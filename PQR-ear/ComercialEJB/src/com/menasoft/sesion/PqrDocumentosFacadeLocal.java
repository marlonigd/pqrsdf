/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrDocumentos;
import com.menasoft.entidades.PqrVersionPqr;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author Administrador
 */
@Local
public interface PqrDocumentosFacadeLocal {
    void create(PqrDocumentos pqrDocumentos);

    void edit(PqrDocumentos pqrDocumentos);

    void remove(PqrDocumentos pqrDocumentos);

    PqrDocumentos find(Object id);

    List<PqrDocumentos> findAll();

    List<PqrDocumentos> findRange(int[] range);

    int count();
    
    public Integer contarDocumentos();    
}
