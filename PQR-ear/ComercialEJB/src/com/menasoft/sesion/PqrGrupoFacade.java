/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrGrupo;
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
public class PqrGrupoFacade extends AbstractFacade<PqrGrupo> implements PqrGrupoFacadeLocal {
    
    static Logger log = Logger.getLogger(PqrCanalAtencionFacade.class);
    
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrGrupoFacade() {
        super(PqrGrupo.class);
    }
    
    @Override
    public List<PqrGrupo> obtenerGruposPR(String grupoReclamos , String grupoPeticiones){
        List<PqrGrupo> gruposPRBD = null;
        try {
            String consulta = "SELECT p FROM PqrGrupo p WHERE p.idGrupo IN (:idReclamos , :idPeticiones)";
            Query q = em.createQuery(consulta);
            q.setParameter("idReclamos", grupoReclamos);
            q.setParameter("idPeticiones", grupoPeticiones);
            gruposPRBD = q.getResultList();
        } catch (Exception e) {
            log.error("No se pudieron obtener los grupos de Peticiones y Reclamos", e);
        } finally {
            return gruposPRBD;
        }
    }
    
}
