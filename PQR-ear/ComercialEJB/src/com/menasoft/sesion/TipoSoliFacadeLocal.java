/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.TipoSoli;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author Administrador
 */
@Local
public interface TipoSoliFacadeLocal {

    void create(TipoSoli tipoSoli);

    void edit(TipoSoli tipoSoli);

    void remove(TipoSoli tipoSoli);

    TipoSoli find(Object id);

    List<TipoSoli> findAll();

    List<TipoSoli> findRange(int[] range);

    int count();

    public TipoSoli findByCodigo(String codigo);
    
}
