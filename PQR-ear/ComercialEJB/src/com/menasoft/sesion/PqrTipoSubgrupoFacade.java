/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrTipoSubgrupo;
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
public class PqrTipoSubgrupoFacade extends AbstractFacade<PqrTipoSubgrupo> implements PqrTipoSubgrupoFacadeLocal {

    static Logger log = Logger.getLogger(PqrTipoSubgrupoFacade.class);
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrTipoSubgrupoFacade() {
        super(PqrTipoSubgrupo.class);
    }

    /**
     * Consulta los tipo por subgrupo
     * @param idSubgrupo: Strin}g del id de subgrupo
     * @return Lista de tipo asocuiado al subgrupo
     */
    @Override
    public List<PqrTipoSubgrupo> findByTipoPorSugbrupo(String idSubgrupo) {
        List<PqrTipoSubgrupo> pqrTipoSubgrupos = null;
        try {
            String consulta = "SELECT p FROM PqrTipoSubgrupo p WHERE p.idSubgrupo.idSubgrupo = :idSubgrupo";
            Query q = em.createQuery(consulta);
            q.setParameter("idSubgrupo", idSubgrupo);
            pqrTipoSubgrupos = q.getResultList();
        } catch (Exception e) {
            log.error("Error al obtener tipo por subgrupo Sesion: ", e);
        } finally {
            return pqrTipoSubgrupos;
        }
    }
}
