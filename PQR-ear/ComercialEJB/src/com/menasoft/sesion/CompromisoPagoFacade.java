/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.CompromisoPago;
import java.util.Date;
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
public class CompromisoPagoFacade extends AbstractFacade<CompromisoPago> implements CompromisoPagoFacadeLocal {
    
    static Logger log = Logger.getLogger(CompromisoPagoFacade.class);
    
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CompromisoPagoFacade() {
        super(CompromisoPago.class);
    }
    
    /**
     * Ejecuta el procedimiento almacenado COMPROMISO_PAGO, actualiza la fecha 
     * de pago
     * @param usuario: Numero de cuenta del usuario
     * @param fechaCompromiso: Fecha en que se compromete a cancelar
     * @return Objeto Compromiso de pago con el mensaje de resultaod de 
     * la operacion
     */
    @Override
    public CompromisoPago actualizarCompromisoPago(String usuario,Date fechaCompromiso){
        CompromisoPago cp = null;
        try {
            Query q = em.createNamedQuery("CompromisoPago.ponerCompromiso");
            q.setParameter("codigoUsuario", usuario);
            q.setParameter("fechaCompromiso", fechaCompromiso);
            cp = (CompromisoPago) q.getSingleResult();
        } catch (Exception e) {
            log.error("Error al catualizar compromisos de pago: ", e);
        }finally{
            return cp;
        }
    }
}
