/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrCalcularAlertas;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrCalcularAlertasFacadeLocal {

    void create(PqrCalcularAlertas pqrCalcularAlertas);

    void edit(PqrCalcularAlertas pqrCalcularAlertas);

    void remove(PqrCalcularAlertas pqrCalcularAlertas);

    PqrCalcularAlertas find(Object id);

    List<PqrCalcularAlertas> findAll();

    List<PqrCalcularAlertas> findRange(int[] range);

    int count();

    public List<PqrCalcularAlertas> pqrCalcularAlertas();
    
}
