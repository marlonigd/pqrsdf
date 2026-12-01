/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.Tiposer;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface TiposerFacadeLocal {

    void create(Tiposer tiposer);

    void edit(Tiposer tiposer);

    void remove(Tiposer tiposer);

    Tiposer find(Object id);

    List<Tiposer> findAll();

    List<Tiposer> findRange(int[] range);

    int count();
    
}
