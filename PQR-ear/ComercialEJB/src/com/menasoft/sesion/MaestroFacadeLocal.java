/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.Maestro;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface MaestroFacadeLocal {

    void create(Maestro maestro);

    void edit(Maestro maestro);

    void remove(Maestro maestro);

    Maestro find(Object id);

    List<Maestro> findAll();

    List<Maestro> findRange(int[] range);

    int count();

    public Maestro obtenerUsuarioPorNombreUsuario(String nombreUsuario);

    public Maestro obtenerUsuarioPorCodigoCuenta(String codigoCuenta);
}
