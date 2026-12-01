/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrSolicitante;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import org.apache.log4j.Logger;

/**
 *
 * @author casa
 */
@Stateless
public class PqrSolicitanteFacade extends AbstractFacade<PqrSolicitante> implements PqrSolicitanteFacadeLocal {
    
    static Logger log = Logger.getLogger(PqrSolicitanteFacade.class);
    
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrSolicitanteFacade() {
        super(PqrSolicitante.class);
    }
 
    /**
     * Permite realizar la busqueda de solictante por cédula
     * @param cedula: 
     * @return
     */
    @Override
    public PqrSolicitante findByCedula(Integer cedula){
        PqrSolicitante pqrSolicitante = null;
        try {
            Query q = em.createNamedQuery("PqrSolicitante.findByCedula");
            q.setParameter("cedula", cedula);
            pqrSolicitante = (PqrSolicitante) q.getSingleResult();
        } catch (Exception e) {
            log.error("Error al obtner solictante por cedula",e);
        } finally {
            return pqrSolicitante;
        }
    }
}
