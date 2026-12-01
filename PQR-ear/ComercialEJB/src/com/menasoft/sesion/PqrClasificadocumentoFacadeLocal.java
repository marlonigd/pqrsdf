/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrClasificadocumento;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrClasificadocumentoFacadeLocal {

    void create(PqrClasificadocumento pqrClasificadocumento);

    void edit(PqrClasificadocumento pqrClasificadocumento);

    void remove(PqrClasificadocumento pqrClasificadocumento);

    PqrClasificadocumento find(Object id);

    List<PqrClasificadocumento> findAll();

    List<PqrClasificadocumento> findRange(int[] range);

    int count();
    
}
