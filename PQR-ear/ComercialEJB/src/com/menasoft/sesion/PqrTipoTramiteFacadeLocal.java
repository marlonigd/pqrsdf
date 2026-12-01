/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrTipoTramite;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author Administrador
 */
@Local
public interface PqrTipoTramiteFacadeLocal {

    void create(PqrTipoTramite pqrTipoTramite);

    void edit(PqrTipoTramite pqrTipoTramite);

    void remove(PqrTipoTramite pqrTipoTramite);

    PqrTipoTramite find(Object id);

    List<PqrTipoTramite> findAll();

    List<PqrTipoTramite> findRange(int[] range);

    int count();
    
}
