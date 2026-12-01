/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.CompromisoPago;
import java.util.Date;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author Administrador
 */
@Local
public interface CompromisoPagoFacadeLocal {

    void create(CompromisoPago compromisoPago);

    void edit(CompromisoPago compromisoPago);

    void remove(CompromisoPago compromisoPago);

    CompromisoPago find(Object id);

    List<CompromisoPago> findAll();

    List<CompromisoPago> findRange(int[] range);

    int count();

    public CompromisoPago actualizarCompromisoPago(String usuario, Date fechaCompromiso);
    
}
