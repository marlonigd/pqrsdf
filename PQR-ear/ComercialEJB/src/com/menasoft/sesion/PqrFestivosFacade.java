/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrFestivos;
import java.util.Date;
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
public class PqrFestivosFacade extends AbstractFacade<PqrFestivos> implements PqrFestivosFacadeLocal {
    
    static Logger log = Logger.getLogger(PqrFestivosFacade.class);
    
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrFestivosFacade() {
        super(PqrFestivos.class);
    }
    
    /**
     * Método que consulta si la fecha recibida como parámetro corresponde a
     * la de un día festivo
     * 
     * @param fechaFestivo
     * @return
     */
    @Override
    public PqrFestivos findByFechaFestivo(Date fechaFestivo){
        PqrFestivos retoFestivos = null;
        try {
            Query q = em.createNamedQuery("PqrFestivos.findByFechaFestivo");
            q.setParameter("fechaFestivo", fechaFestivo);
            retoFestivos = (PqrFestivos) q.getSingleResult();
        } catch (Exception e) {
            log.error("Error al consultar festivo", e);
        }finally{
            return retoFestivos;
        }
    }
    
    /**
     * Método que obtiene una lista de festivos comprendidos entre las
     * dos fechas recibidas como parámetro.
     * 
     * 
     * @param fechaInicio
     * @param fechaFin
     * @return 
     */
    @Override
    public List<PqrFestivos> findRangoFestivos(Date fechaInicio, Date fechaFin){
        List<PqrFestivos> retoFestivos = null;
        try {
            String consulta = "SELECT p FROM PqrFestivos p WHERE p.fechaFestivo >= :fechaInicioBusqueda AND p.fechaFestivo <= :fechaFinBusqueda";
            Query q = em.createQuery(consulta);
            q.setParameter("fechaInicioBusqueda", fechaInicio);
            q.setParameter("fechaFinBusqueda", fechaFin);
            retoFestivos = (List<PqrFestivos>) q.getResultList();
        } catch (Exception e) {
            log.error("Error al consultar festivos", e);
        }finally{
            return retoFestivos;
        }
    }
    
}
