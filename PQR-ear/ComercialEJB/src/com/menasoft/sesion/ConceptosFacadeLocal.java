/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.Conceptos;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface ConceptosFacadeLocal {
    void create(Conceptos conceptos);

    void edit(Conceptos conceptos);

    void remove(Conceptos conceptos);

    Conceptos find(Object id);

    List<Conceptos> findAll();

    List<Conceptos> findRange(int[] range);

    int count();
}
