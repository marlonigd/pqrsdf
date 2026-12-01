/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.FinanciacionFactura;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author Administrador
 */
@Local
public interface FinanciacionFacturaFacadeLocal {

    void create(FinanciacionFactura financiacionFactura);

    void edit(FinanciacionFactura financiacionFactura);

    void remove(FinanciacionFactura financiacionFactura);

    FinanciacionFactura find(Object id);

    List<FinanciacionFactura> findAll();

    List<FinanciacionFactura> findRange(int[] range);

    int count();

    public List<FinanciacionFactura> findByCuenta(String cuenta);
    
}
