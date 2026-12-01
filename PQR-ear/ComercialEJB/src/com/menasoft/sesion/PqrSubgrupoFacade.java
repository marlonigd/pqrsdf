/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrSubgrupo;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author casa
 */
@Stateless
public class PqrSubgrupoFacade extends AbstractFacade<PqrSubgrupo> implements PqrSubgrupoFacadeLocal {
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrSubgrupoFacade() {
        super(PqrSubgrupo.class);
    }
    
}
