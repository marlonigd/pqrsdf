/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.EncabezadoFactura;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author Administrador
 */
@Local
public interface EncabezadoFacturaFacadeLocal {

    void create(EncabezadoFactura encabezadoFactura);

    void edit(EncabezadoFactura encabezadoFactura);

    void remove(EncabezadoFactura encabezadoFactura);

    EncabezadoFactura find(Object id);

    List<EncabezadoFactura> findAll();

    List<EncabezadoFactura> findRange(int[] range);

    int count();

    public EncabezadoFactura findByCuenta(String cuenta);
    
}
