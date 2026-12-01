/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.Detafac;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface DetafacFacadeLocal {

    void create(Detafac detafac);

    void edit(Detafac detafac);

    void remove(Detafac detafac);

    Detafac find(Object id);

    List<Detafac> findAll();

    List<Detafac> findRange(int[] range);

    int count();

    public List<Detafac> findByNumero(Double numero);
    
}
