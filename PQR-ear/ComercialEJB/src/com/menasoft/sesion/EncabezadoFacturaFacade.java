/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.EncabezadoFactura;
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
public class EncabezadoFacturaFacade extends AbstractFacade<EncabezadoFactura> implements EncabezadoFacturaFacadeLocal {
    
    static Logger log = Logger.getLogger(EncabezadoFacturaFacade.class);
    
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public EncabezadoFacturaFacade() {
        super(EncabezadoFactura.class);
    }
    
    /**
     *  Obtiene el encabezado de fctura por numero de cuenta de usuario
     * @param cuenta: numero cuenta de usuario
     * @return Encabezado de la factura.
     */
    @Override
    public EncabezadoFactura findByCuenta(String cuenta){
        EncabezadoFactura encabezadoFactura=null;
        try {
            Query q = em.createNamedQuery("EncabezadoFactura.findByCuenta");
            q.setParameter("codigoUsuario", cuenta);
            encabezadoFactura = (EncabezadoFactura) q.getSingleResult();
        } catch (Exception e) {
            log.error("Error al obtener factura por cuenta: ", e);
        }finally{
            return encabezadoFactura;
        }
    }
}
