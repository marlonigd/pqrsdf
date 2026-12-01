/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrVersionpqrEstado;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author casa
 */
@Stateless
public class PqrVersionpqrEstadoFacade extends AbstractFacade<PqrVersionpqrEstado> implements PqrVersionpqrEstadoFacadeLocal {
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrVersionpqrEstadoFacade() {
        super(PqrVersionpqrEstado.class);
    }
    
}
