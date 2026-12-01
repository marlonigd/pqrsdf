/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrAlertaPqr;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrAlertaPqrFacadeLocal {

    void create(PqrAlertaPqr pqrAlertaPqr);

    void edit(PqrAlertaPqr pqrAlertaPqr);

    void remove(PqrAlertaPqr pqrAlertaPqr);

    PqrAlertaPqr find(Object id);

    List<PqrAlertaPqr> findAll();

    List<PqrAlertaPqr> findRange(int[] range);

    int count();

    public List<PqrAlertaPqr> obtenerAlertasPorNivel(String nivelAlerta);
    
    public List<PqrAlertaPqr> obtenerListaAlertasPorNivelyUsuario(String nivelAlerta, String usuario);
    
}
