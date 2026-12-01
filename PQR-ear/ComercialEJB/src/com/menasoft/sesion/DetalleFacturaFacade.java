/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.DetalleFactura;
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
public class DetalleFacturaFacade extends AbstractFacade<DetalleFactura> implements DetalleFacturaFacadeLocal {
    
    static Logger log = Logger.getLogger(DetafacFacadeLocal.class);
    
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public DetalleFacturaFacade() {
        super(DetalleFactura.class);
    }
    
    /**
     * obtener los items de detalle de las facturas
     * @param xnumero: numero de factura
     * @return: Lista de los item del detalle de la factura
     */
    @Override
    public List<DetalleFactura> findByFactura(Integer xnumero){
        List<DetalleFactura> detalleFacturas = null;
        try {
            Query q = em.createNamedQuery("DetalleFactura.findByFactura");
            q.setParameter("FACTURA", xnumero);
            detalleFacturas = q.getResultList();
        } catch (Exception e) {
            log.error("Error al consultar por factura: ", e);
        }finally{
            return detalleFacturas;
        }
    }
}
