/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrSecuenciaPasos;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import org.apache.log4j.Logger;

/**
 *
 * @author casa
 */
@Stateless
public class PqrSecuenciaPasosFacade extends AbstractFacade<PqrSecuenciaPasos> implements PqrSecuenciaPasosFacadeLocal {

    static Logger log = Logger.getLogger(PqrSecuenciaPasosFacade.class);
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrSecuenciaPasosFacade() {
        super(PqrSecuenciaPasos.class);
    }

    /**
     * Obtiene el primer paso para la asignacion inicial del técnico
     *
     * @param grupo: codigo del grupo al cual se le va a iniciar
     * @param pasoAnterior: paso anterior en este caos es 0
     * @return Objeto dle paso siguiente a ejecutar y guardar en el PQR.
     */
    @Override
    public PqrSecuenciaPasos findFirstStep(String grupo, Integer pasoAnterior) {
        PqrSecuenciaPasos pasos = null;
        try {
            String consulta = "SELECT p FROM PqrSecuenciaPasos p ";
            if (pasoAnterior != null) {
                consulta += "WHERE p.idGrupoPqr = :idGrupoPqr AND p.pasoAnterior.idPaso = :pasoAnterior AND NOT p.pasoSiguiente IS NULL";
            } else {
                consulta += "WHERE p.idGrupoPqr = :idGrupoPqr AND p.pasoAnterior.idPaso IS NULL AND NOT p.pasoSiguiente IS NULL";
            }
            Query q = em.createQuery(consulta);
            q.setParameter("idGrupoPqr", grupo);
            if (pasoAnterior != null) {
                q.setParameter("pasoAnterior", pasoAnterior);
            }
            if( q.getResultList()!=null && !q.getResultList().isEmpty())
            pasos = (PqrSecuenciaPasos)q.getResultList().get(0);
        } catch (Exception e) {
            log.error("Error al obtner paso inicial", e);
        } finally {
            return pasos;
        }
    }

    /**
     * Obtiene el siguiente paso basado en el eanterior y el grupo selecionado
     *
     * @param grupo: codigo grupo selecionado
     * @param pasoAnterior: pasos dle cual proviene
     * @return: el objeto con el paso que sigue
     */
    @Override
    public PqrSecuenciaPasos findNextStep(String grupo, Integer pasoAnterior) {
        PqrSecuenciaPasos pasos = null;
        try {
            String consulta = "SELECT p FROM PqrSecuenciaPasos p "
                    + "WHERE p.idGrupoPqr = :idGrupoPqr AND p.pasoAnterior.idPaso = :pasoAnterior AND p.pasoSiguiente.idPaso <> 0";
            Query q = em.createQuery(consulta);
            q.setParameter("idGrupoPqr", grupo);
            q.setParameter("pasoAnterior", pasoAnterior);
            pasos = (PqrSecuenciaPasos) q.getSingleResult();
        } catch (Exception e) {
            log.error("Error al obtner paso inicial", e);
        } finally {
            return pasos;
        }
    }

    /**
     * Encontra el paso de cierre
     *
     * @param grupo: codigo de grupo
     * @param pasoAnterior: paso anterior
     * @return Objeto con el paso de cierre
     */
    @Override
    public PqrSecuenciaPasos findLastStep(String grupo, Integer pasoAnterior) {
        PqrSecuenciaPasos pasos = null;
        try {
            String consulta = "SELECT p FROM PqrSecuenciaPasos p "
                    + "WHERE p.idGrupoPqr = :idGrupoPqr AND p.pasoAnterior.idPaso = :pasoAnterior AND p.pasoSiguiente.idPaso = 0";
            Query q = em.createQuery(consulta);
            q.setParameter("idGrupoPqr", grupo);
            q.setParameter("pasoAnterior", pasoAnterior);
            pasos = (PqrSecuenciaPasos) q.getSingleResult();
        } catch (Exception e) {
            log.error("Error al obtner paso inicial", e);
        } finally {
            return pasos;
        }
    }
}
