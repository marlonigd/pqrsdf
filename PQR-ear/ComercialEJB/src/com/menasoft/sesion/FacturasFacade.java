/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.Facturas;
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
public class FacturasFacade extends AbstractFacade<Facturas> implements FacturasFacadeLocal {

    static Logger log = Logger.getLogger(FacturasFacade.class);
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public FacturasFacade() {
        super(Facturas.class);
    }

    /**
     * Conuslta la factura de un periodo especifico par aun usuario consultado
     * @param usuario: Numeor de cuenta
     * @param periodo: PEriod en el cual se va a consultar la factura
     * @return Facturas
     */
    @Override
    public Facturas findByPeriodo(String usuario, String periodo) {
        Facturas facturas = null;
        try {
            String consulta = "SELECT f FROM Facturas f WHERE f.usuario=:codigo "
                    + "AND f.periodo=:periodo AND f.estado<>'A' AND f.tipo='F'";
            Query q = em.createQuery(consulta);
            q.setParameter("codigo", usuario);
            q.setParameter("periodo", periodo);
            facturas = (Facturas) q.getSingleResult();
        } catch (Exception e) {
            log.error("Error al obtener factura por periodo: ", e);
        } finally {
            return facturas;
        }
    }
}
