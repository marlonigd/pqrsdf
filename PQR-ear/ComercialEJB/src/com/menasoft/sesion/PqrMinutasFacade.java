/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrClasificacion;
import com.menasoft.entidades.PqrMinutas;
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
public class PqrMinutasFacade extends AbstractFacade<PqrMinutas> implements PqrMinutasFacadeLocal {
    
    static Logger log = Logger.getLogger(PqrMinutasFacade.class);
    
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrMinutasFacade() {
        super(PqrMinutas.class);
    }
    
    /**
     * Consulta las minutas por clase.
     * @param idPqrClasificacion
     * @return
     */
    @Override
    public List<PqrMinutas> findbyClase(PqrClasificacion idPqrClasificacion){
        List<PqrMinutas> minutases = null;
        try {
            String consulta = "SELECT p FROM PqrMinutas p WHERE p.idPqrClasificacion = :idPqrClasificacion";
            Query q = em.createNamedQuery(consulta);
            q.setParameter("idPqrClasificacion", idPqrClasificacion);
            minutases = q.getResultList();
        } catch (Exception e) {
            log.error("Error al Obtener Minustas por Clase", e);
        }finally{
            return minutases;
        }
    }
}
