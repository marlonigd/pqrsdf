/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.TipoReclPeti;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface TipoReclPetiFacadeLocal {

    void create(TipoReclPeti tipoReclPeti);

    void edit(TipoReclPeti tipoReclPeti);

    void remove(TipoReclPeti tipoReclPeti);

    TipoReclPeti find(Object id);

    List<TipoReclPeti> findAll();

    List<TipoReclPeti> findRange(int[] range);

    int count();
    
}
