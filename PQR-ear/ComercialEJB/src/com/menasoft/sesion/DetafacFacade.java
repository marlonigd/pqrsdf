/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.Detafac;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import org.apache.log4j.Logger;

/**
 *
 * @author USUARIO
 */
@Stateless
public class DetafacFacade extends AbstractFacade<Detafac> implements DetafacFacadeLocal {
    
    static Logger log = Logger.getLogger(DetafacFacade.class);
    
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public DetafacFacade() {
        super(Detafac.class);
    }
    
    /**
     * Consulta el detalle de una factur especifica.
     * @param numero: numero de la factura a consultar
     * @return Lista con el detalle
     */
    @Override
    public List<Detafac> findByNumero(Double numero){
        List<Detafac> detafacs = null;
        try {
            Query q = em.createNamedQuery("Detafac.findByNumero");
            q.setParameter("numero", numero);
            detafacs = q.getResultList();
        } catch (Exception e) {
            log.error("Error al obtener detalle de factura: ", e);
        }finally{
            return detafacs;
        }
    }
}
