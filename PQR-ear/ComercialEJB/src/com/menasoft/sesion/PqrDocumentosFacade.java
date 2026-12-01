/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrDocumentos;
import static com.menasoft.sesion.PqrVersionPqrFacade.log;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 *
 * @author Administrador
 */
@Stateless
public class PqrDocumentosFacade extends AbstractFacade<PqrDocumentos> implements PqrDocumentosFacadeLocal {
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;
    
    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
    public PqrDocumentosFacade(){
        super(PqrDocumentos.class);
    }

    @Override
    public Integer contarDocumentos() {
                Integer conteo = 0;
        try {
            //String consulta = "SELECT COUNT(p) FROM PqrVersionPqr p WHERE p.pqrVersionPqrPK.idproceso = :idproceso";
            String consulta = "SELECT COUNT(*) FROM PQR_DOCUMENTOS";
            Query q = em.createNativeQuery(consulta);
            conteo = (Integer) q.getSingleResult();
        } catch (Exception e) {
            log.error("Error al obtener Numero d eversiones de PQR", e);
        } finally {
            return conteo;
        }

    }

}
