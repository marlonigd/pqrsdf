/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrServicioPrestado;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author Administrador
 */
@Local
public interface PqrServicioPrestadoFacadeLocal {

    void create(PqrServicioPrestado pqrServicioPrestado);

    void edit(PqrServicioPrestado pqrServicioPrestado);

    void remove(PqrServicioPrestado pqrServicioPrestado);

    PqrServicioPrestado find(Object id);

    List<PqrServicioPrestado> findAll();

    List<PqrServicioPrestado> findRange(int[] range);

    int count();
    
}
