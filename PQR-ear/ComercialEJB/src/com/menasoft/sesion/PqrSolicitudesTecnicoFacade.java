/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrSolicitudesTecnico;
import com.menasoft.entidades.PqrVersionPqr;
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
public class PqrSolicitudesTecnicoFacade extends AbstractFacade<PqrSolicitudesTecnico> implements PqrSolicitudesTecnicoFacadeLocal {

    static Logger log = Logger.getLogger(PqrSolicitudesTecnicoFacade.class);
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrSolicitudesTecnicoFacade() {
        super(PqrSolicitudesTecnico.class);
    }

    /**
     * Realiza el conteo de los procesos asignados aun tecnico ejecutor
     *
     * @param usuario: Nombre ó codigo de usuario a realizar el conteo
     * @return Valor del conteo de proceso asigandos aun usuario si retorna 0 es
     * por que no encintro proceso asignados al usuario.
     */
    @Override
    public Integer contarProcesosByUsuario(String usuario) {
        Integer conteo = 0;
        try {
            String consulta = "SELECT COUNT(*) FROM PQR_SOLICITUDES_TECNICO WHERE TECNICO_USUARIO = :tecnicousuario";
            Query q = em.createNativeQuery(consulta);
            q.setParameter("tecnicousuario", usuario);
            conteo = (Integer) q.getSingleResult();
        } catch (Exception e) {
            log.error("Error al contar procesos de usuario: ", e);
        } finally {
            return conteo;
        }
    }

    /**
     * Busca si tiene ya asignado un tecnico ejecutor
     *
     * @param pqr Objeto que contiene la información de la versión
     * @return Objteo con información
     */
    @Override
    public PqrSolicitudesTecnico findByIdProceso(PqrVersionPqr pqr) {
        PqrSolicitudesTecnico pqrSolicitudesTecnico = null;
        try {
 //           String consulta = "SELECT p FROM PqrSolicitudesTecnico p WHERE p.idVersionPqr.idVersionPqr = :pqrVersionPqr ";
 //           consulta += "AND p.idVersionPqr.pqrVersionPqrPK.idproceso = :idProceso";
            String consulta = "SELECT * FROM PQR_SOLICITUDES_TECNICO WHERE ID_VERSION_PQR = :idVersionPqr AND ";
            consulta += "IDPROCESO = :idProceso";
            Query q = em.createNativeQuery(consulta,PqrSolicitudesTecnico.class);
            q.setParameter("idVersionPqr", pqr.getPqrVersionPqrPK().getIdVersionPqr());
            q.setParameter("idProceso", pqr.getPqrVersionPqrPK().getIdproceso());
            pqrSolicitudesTecnico = (PqrSolicitudesTecnico)q.getSingleResult();
        } catch (Exception e) {
            log.error("Error al obtener Solicitud proceso", e);
        } finally {
            return pqrSolicitudesTecnico;
        }
    }
    
    /**
     * Ontiene el listado de Pqr asociado a los técnicos para PQR
     * @param tecnicoUsuario
     * @return
     */
    @Override
    public List<PqrSolicitudesTecnico> findByTecnicoUsuario(String tecnicoUsuario){
        List<PqrSolicitudesTecnico> pqrSolicitudesTecnicos = null;
        try {
            Query q = em.createNamedQuery("PqrSolicitudesTecnico.findByTecnicoUsuario");
            q.setParameter("tecnicousuario", tecnicoUsuario);
            pqrSolicitudesTecnicos = q.getResultList();
        } catch (Exception e) {
            log.error("Error al obtener lista de Solcitiudes por técnico: ", e);
        }finally{
            return pqrSolicitudesTecnicos;
        }
    }
}
