/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrVersionPqr;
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
public class PqrVersionPqrFacade extends AbstractFacade<PqrVersionPqr> implements PqrVersionPqrFacadeLocal {

    static Logger log = Logger.getLogger(PqrVersionPqr.class);
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrVersionPqrFacade() {
        super(PqrVersionPqr.class);
    }

    /**
     * permite obtene rproceso y sus revisiones ordenadas cronologicamente
     *
     * @param idProceso: identiifcacion del proceso principal
     * @return
     */
    @Override
    public List<PqrVersionPqr> findByIdProceso(String idProceso) {
        List<PqrVersionPqr> versionPqr = null;
        try {
            Query q = em.createNamedQuery("PqrVersionPqr.findByIdprocesoOrdenadoPorRevision");
            q.setParameter("idProceso", idProceso);
            versionPqr = q.getResultList();
        } catch (Exception e) {
            log.error("error al obtener versión", e);
        } finally {
            return versionPqr;
        }
    }

    /**
     * Obtiene l consecutivo de la versión para el PQR
     *
     * @param idProceso : número de proceso asociado
     * @return Número de versiones asociadas al proceso
     */
    @Override
    public Integer contarVersiones(String idProceso) {
        Integer conteo = 0;
        try {
            //String consulta = "SELECT COUNT(p) FROM PqrVersionPqr p WHERE p.pqrVersionPqrPK.idproceso = :idproceso";
            String consulta = "SELECT COUNT(*) FROM PQR_VERSION_PQR WHERE IDPROCESO = :idproceso";
            Query q = em.createNativeQuery(consulta);
            q.setParameter("idproceso", idProceso);
            conteo = (Integer) q.getSingleResult();
        } catch (Exception e) {
            log.error("Error al obtener Numero d eversiones de PQR", e);
        } finally {
            return conteo;
        }
    }

    /**
     * Obtiene la ultima version asociada a un PQR
     *
     * @param idProceso: Numero de proceso de PQR
     * @return la información de la última version del PQR
     */
    @Override
    public PqrVersionPqr findLastVersion(String idProceso) {
        PqrVersionPqr pqrVersionPqr = null;
        try {
            Query q = em.createNamedQuery("PqrVersionPqr.findByIdprocesoOrdenadoPorRevision");
            q.setParameter("idproceso", idProceso);
            List<PqrVersionPqr> pvps = q.getResultList();
            if (pvps != null && !pvps.isEmpty()) {
                pqrVersionPqr = pvps.get(pvps.size()-1);
            }
        } catch (Exception e) {
            log.error("Error al obtener ultima version", e);
        } finally {
            return pqrVersionPqr;
        }
    }

    /**
     * Retorna la lista de las ultimas versiones del grupo tecnico de cada proceso
     * @param grupoTecnico
     * @return
     */
    @Override
    public List<PqrVersionPqr> findLastVersionByGrupoTecnico(Integer grupoTecnico) {
        List<PqrVersionPqr> pqrVersionPqr = null;
        try {
            String consulta = "SELECT V.* FROM pqr_version_pqr V "
                    + "INNER JOIN "
                    + "pqr_solicitudes_tecnico S "
                    + "ON V.IDPROCESO = S.IDPROCESO "
                    + "INNER JOIN pqr_datosadicionales_usuarios U "
                    + "ON S.TECNICO_USUARIO=U.CODIGO_DETAUSU "
                    + "WHERE U.GRUPO_TECNICO = :grupoTecnico "
                    + "AND V.ESTADO='A'";
            Query q = em.createNativeQuery(consulta,PqrVersionPqr.class);
            q.setParameter("grupoTecnico", grupoTecnico);
            pqrVersionPqr = q.getResultList();
        } catch (Exception e) {
            log.error("Error al obtener ultima version por grupo tecnico", e);
        }finally{
            return pqrVersionPqr;
        }
    }
}
