/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.TipoSoli;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import org.apache.log4j.Logger;

/**
 *
 * @author Administrador
 */
@Stateless
public class TipoSoliFacade extends AbstractFacade<TipoSoli> implements TipoSoliFacadeLocal {
    
    static Logger log = Logger.getLogger(TipoSoliFacade.class);
    
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public TipoSoliFacade() {
        super(TipoSoli.class);
    }
    
    /**
     * Obtener el tipo solicitud por codigo
     * @param codigo: codigo d ela solicitud
     * @return Objeto con los daots de Tipo Solicitud
     */
    @Override
    public TipoSoli findByCodigo(String codigo){
        TipoSoli soli = null;
        try {
            Query q = em.createNamedQuery("TipoSoli.findByCodigo");
            q.setParameter("codigo", codigo);
            soli = (TipoSoli) q.getSingleResult();
        } catch (Exception e) {
            log.error("Error al obtener Tipo de Solicitud: ", e);
        }finally{
            return soli;
        }
    }
}
