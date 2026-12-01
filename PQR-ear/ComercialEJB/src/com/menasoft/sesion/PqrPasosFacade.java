/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrPasos;
import java.util.List;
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
public class PqrPasosFacade extends AbstractFacade<PqrPasos> implements PqrPasosFacadeLocal {

    static Logger log = Logger.getLogger(PqrPasosFacade.class);
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrPasosFacade() {
        super(PqrPasos.class);
    }

    /**
     * Obtiene el ultimo pasos asociado auna PQR
     * @param idProceso: numeor dle pprcoedo
     * @return Objeto con los pasos ultimos
     */
    @Override
    public PqrPasos obtenerUltimoPaso(String idProceso) {
        PqrPasos pasos = null;
        try {
            String consulta = "SELECT p "
                    + "FROM PqrPasos p WHERE p.pqrVersionPqr.pqrVersionPqrPK.idproceso = :idproceso "
                    + "ORDER BY p.pqrVersionPqr.pqrVersionPqrPK.idVersionPqr";
            Query q = em.createQuery(consulta);
            q.setParameter("idproceso", idProceso);
            List<PqrPasos> pasoslst  = q.getResultList();
            if(pasoslst!=null && !pasoslst.isEmpty()){
                pasos = pasoslst.get(pasoslst.size()-1);
            }
        } catch (Exception e) {
            log.error("Error al obtenr ultimo paso ", e);
        } finally {
            return pasos;
        }
    }
}
