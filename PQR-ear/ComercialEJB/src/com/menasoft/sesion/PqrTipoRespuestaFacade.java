/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrTipoRespuesta;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author Administrador
 */
@Stateless
public class PqrTipoRespuestaFacade extends AbstractFacade<PqrTipoRespuesta> implements PqrTipoRespuestaFacadeLocal {
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrTipoRespuestaFacade() {
        super(PqrTipoRespuesta.class);
    }
    
}
