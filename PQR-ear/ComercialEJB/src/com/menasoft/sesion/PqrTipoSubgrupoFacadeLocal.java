/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrTipoSubgrupo;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrTipoSubgrupoFacadeLocal {

    void create(PqrTipoSubgrupo pqrTipoSubgrupo);

    void edit(PqrTipoSubgrupo pqrTipoSubgrupo);

    void remove(PqrTipoSubgrupo pqrTipoSubgrupo);

    PqrTipoSubgrupo find(Object id);

    List<PqrTipoSubgrupo> findAll();

    List<PqrTipoSubgrupo> findRange(int[] range);

    int count();

    public List<PqrTipoSubgrupo> findByTipoPorSugbrupo(String idSubgrupo);
    
}
