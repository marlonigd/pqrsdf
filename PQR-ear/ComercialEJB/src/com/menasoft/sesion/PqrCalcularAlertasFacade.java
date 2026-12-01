/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrCalcularAlertas;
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
public class PqrCalcularAlertasFacade extends AbstractFacade<PqrCalcularAlertas> implements PqrCalcularAlertasFacadeLocal {

    static Logger log = Logger.getLogger(PqrCalcularAlertasFacade.class);
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrCalcularAlertasFacade() {
        super(PqrCalcularAlertas.class);
    }

    /**
     * Ejecuta el procediemitno almacenado para calcular las alertas.
     *
     * @return Lsita de respuesta con IDPROCESO y dias faltantes
     */
    @Override
    public List<PqrCalcularAlertas> pqrCalcularAlertas() {
        List<PqrCalcularAlertas> calcularAlertases = null;
        try {
            String consulta = "SELECT * FROM PQR_CALCULAR_ALERTAS";
            //Query q = em.createNamedQuery("PqrCalcularAlertas.pqrCalcularAlertas");
            Query q = em.createNativeQuery(consulta, PqrCalcularAlertas.class);
            calcularAlertases = q.getResultList();
        } catch (Exception e) {
            log.error("Erro al Calcular Alertas", e);
        } finally {
            return calcularAlertases;
        }
    }
}
