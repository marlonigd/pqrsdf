/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrFestivos;
import java.util.Date;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrFestivosFacadeLocal {

    void create(PqrFestivos pqrFestivos);

    void edit(PqrFestivos pqrFestivos);

    void remove(PqrFestivos pqrFestivos);

    PqrFestivos find(Object id);

    List<PqrFestivos> findAll();

    List<PqrFestivos> findRange(int[] range);

    int count();

    public PqrFestivos findByFechaFestivo(Date fechaFestivo);
    
    public List<PqrFestivos> findRangoFestivos(Date fechaInicio, Date fechaFin);
    
}
