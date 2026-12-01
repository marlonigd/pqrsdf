/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrDocumento;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrDocumentoFacadeLocal {

    void create(PqrDocumento pqrDocumento);

    void edit(PqrDocumento pqrDocumento);

    void remove(PqrDocumento pqrDocumento);

    PqrDocumento find(Object id);

    List<PqrDocumento> findAll();

    List<PqrDocumento> findRange(int[] range);

    int count();
    
}
