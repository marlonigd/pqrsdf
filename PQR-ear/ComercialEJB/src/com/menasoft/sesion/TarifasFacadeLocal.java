/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.Tarifas;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author Administrador
 */
@Local
public interface TarifasFacadeLocal {

    void create(Tarifas tarifas);

    void edit(Tarifas tarifas);

    void remove(Tarifas tarifas);

    Tarifas find(Object id);

    List<Tarifas> findAll();

    List<Tarifas> findRange(int[] range);

    int count();

    public Tarifas findConsumoCargoFijoAcueducto(String uso, String estrato, Integer periodo, String mes, String concepto);
    
}
