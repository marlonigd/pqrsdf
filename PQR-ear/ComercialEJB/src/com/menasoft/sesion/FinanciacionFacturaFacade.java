/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.FinanciacionFactura;
import java.util.List;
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
public class FinanciacionFacturaFacade extends AbstractFacade<FinanciacionFactura> implements FinanciacionFacturaFacadeLocal {
    
    static Logger log = Logger.getLogger(FinanciacionFacturaFacade.class);
    
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public FinanciacionFacturaFacade() {
        super(FinanciacionFactura.class);
    }
    
    /**
     * Obtener cuotas de financiacion asociados a una cuenta
     * @param cuenta: numer de cuenta de usuario
     * @return: Listado de cuotas de financiación.
     */
    @Override
    public List<FinanciacionFactura> findByCuenta(String cuenta){
        List<FinanciacionFactura> facturas = null;
        try {
            Query q = em.createNamedQuery("Financiacion.findByUsuario");
            q.setParameter("Codigousuario", cuenta);
            facturas = q.getResultList();
        } catch (Exception e) {
            log.error("Error al obtener finaciacion cuenta: ", e);
        }finally{
            return facturas;
        }
    }
}
