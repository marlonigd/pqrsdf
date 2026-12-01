/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrClasificacion;
import java.util.ArrayList;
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
public class PqrClasificacionFacade extends AbstractFacade<PqrClasificacion> implements PqrClasificacionFacadeLocal {
    
    static Logger log = Logger.getLogger(PqrClasificacionFacade.class);
    
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrClasificacionFacade() {
        super(PqrClasificacion.class);
    }
    
    public List<PqrClasificacion> obtenerClasificacionPorIdTipoSubgrupo(String idTipoSubgrupo){
        List<PqrClasificacion> clasificacions = null;
        try {
            String jpql="SELECT pc FROM PqrClasificacion pc WHERE pc.idTipoSbgrp.idTipoSubgrupo = :idTipoSubgrupo";
            Query q = em.createQuery(jpql);
            q.setParameter("idTipoSubgrupo", idTipoSubgrupo);
            clasificacions = q.getResultList();
        } catch (Exception e) {
            log.error("Error al consultar clasificacion por tipo: ", e);
        }finally{
            return clasificacions;
        }
    }
}
