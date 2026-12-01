/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrTipoMinutas;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author USUARIO
 */
@Stateless
public class PqrTipoMinutasFacade extends AbstractFacade<PqrTipoMinutas> implements PqrTipoMinutasFacadeLocal {
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrTipoMinutasFacade() {
        super(PqrTipoMinutas.class);
    }
    
}
