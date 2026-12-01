/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrSecuenciaPasos;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author casa
 */
@Local
public interface PqrSecuenciaPasosFacadeLocal {

    void create(PqrSecuenciaPasos pqrSecuenciaPasos);

    void edit(PqrSecuenciaPasos pqrSecuenciaPasos);

    void remove(PqrSecuenciaPasos pqrSecuenciaPasos);

    PqrSecuenciaPasos find(Object id);

    List<PqrSecuenciaPasos> findAll();

    List<PqrSecuenciaPasos> findRange(int[] range);

    int count();

    public PqrSecuenciaPasos findFirstStep(String grupo, Integer pasoAnterior);

    public PqrSecuenciaPasos findNextStep(String grupo, Integer pasoAnterior);

    public PqrSecuenciaPasos findLastStep(String grupo, Integer pasoAnterior);
    
}
