/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrCanalAtencion;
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
public class PqrCanalAtencionFacade extends AbstractFacade<PqrCanalAtencion> implements PqrCanalAtencionFacadeLocal {
    
    static Logger log = Logger.getLogger(PqrCanalAtencionFacade.class);
    
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrCanalAtencionFacade() {
        super(PqrCanalAtencion.class);
    }
    
    /**
     * Busca el rango dependiendo del grupo de la petición.
     * @param min: valor minimo
     * @param max: valor maximo
     * @return Lista de los canales de atencion solicitados de a cuerdo al grupo
     * de la atención.
     */
    @Override
    public List<PqrCanalAtencion> findByTipoPQR(Integer min,Integer max){
        List<PqrCanalAtencion> canalAtencions = null;
        try {
            String consulta = "SELECT p FROM PqrCanalAtencion p WHERE p.idCanalAtencion BETWEEN :min AND :max";
            Query q = em.createQuery(consulta);
            q.setParameter("min", min);
            q.setParameter("max", max);
            canalAtencions=q.getResultList();
        } catch (Exception e) {
            log.error("Errro al obneter catalogo de Tipo de Canal: ", e);
        }finally{
            return canalAtencions;
        }
    }
    
    /**
     * Busca canla por Id Canal Atencion, utilizado para obtener las opciones
     * del menu asociado a este canal
     * @param canalAtencion: Id canal de atención Integer
     * @return: objeto Entoty PqrCanalAtencion
     */
    @Override
    public PqrCanalAtencion findByCanal(Integer canalAtencion){
        PqrCanalAtencion pqrCanalAtencion = null;
        try {
            Query q = em.createNamedQuery("PqrCanalAtencion.findByIdCanalAtencion");
            q.setParameter("idCanalAtencion", canalAtencion);
            pqrCanalAtencion = (PqrCanalAtencion) q.getSingleResult();
        } catch (Exception e) {
            log.error("Error al obtner canales", e);
        }finally{
            return pqrCanalAtencion;
        }
    }
}
