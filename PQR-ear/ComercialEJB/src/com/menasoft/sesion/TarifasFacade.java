/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.Tarifas;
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
public class TarifasFacade extends AbstractFacade<Tarifas> implements TarifasFacadeLocal {

    static Logger log = Logger.getLogger(TarifasFacade.class);
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public TarifasFacade() {
        super(Tarifas.class);
    }

    /**
     * Obtiene el Consumo y cargo fijo de acueducto y alcantarillado para la 
     * factura del servicio en un periodo dado
     * @param uso
     * @param estrato
     * @param periodo
     * @param mes
     * @param concepto
     * @return datos de las tarifas.
     */
    @Override
    public Tarifas findConsumoCargoFijoAcueducto(String uso, String estrato, Integer periodo, String mes,String concepto) {
        Tarifas tarifas = null;
        try {
            String consulta = "select t from Tarifas t where t.tarifasPK.uso = :uso and t.tarifasPK.estrato = :estrato and t.tarifasPK.concepto = :concepto "
                    + "and t.tarifasPK.periodo = :periodo and t.tarifasPK.mes = :mes";
            Query q = em.createQuery(consulta,Tarifas.class);
            q.setParameter("uso", uso);
            q.setParameter("estrato", estrato);
            q.setParameter("periodo", periodo.intValue());
            q.setParameter("mes", mes);
            q.setParameter("concepto", concepto);
            tarifas = (Tarifas) q.getSingleResult();
        } catch (Exception e) {
            log.error("Error al obtener ConsumoAcueducto", e);
        } finally {
            return tarifas;
        }
    }
}
