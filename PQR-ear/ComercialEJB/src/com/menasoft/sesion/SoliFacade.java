/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.Soli;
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
public class SoliFacade extends AbstractFacade<Soli> implements SoliFacadeLocal {
    
    static Logger log = Logger.getLogger(SoliFacade.class);
    
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public SoliFacade() {
        super(Soli.class);
    }
    
    /**
     * Obtiene la orden de trabajo asociada al IDPROCESO de PQR
     * @param idProceso
     * @return
     */
    @Override
    public Soli findByIdPRoceso(String idProceso){
        Soli soli = null;
        try {
            Query q = em.createNamedQuery("Soli.findByIdproceso");
            q.setParameter("idproceso", idProceso);
            soli = (Soli) q.getResultList();
        } catch (Exception e) {
            log.error("Error al obtener solicitud por ID_PROCESO", e);
        }finally{
            return soli;
        }
    }
}
