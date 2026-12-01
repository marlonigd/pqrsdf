/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrPqr;
import com.menasoft.VO.BuscarSolicitudVO;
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
public class PqrPqrFacade extends AbstractFacade<PqrPqr> implements PqrPqrFacadeLocal {
    
    static Logger log = Logger.getLogger(PqrPqrFacade.class);
    
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrPqrFacade() {
        super(PqrPqr.class);
    }
    
    /**
     * Método que a partir del objeto recibido como parámetro obtiene las
     * solicitudes almacenadas en base de datos usando como filtro para
     * la búsqueda los atributos no nulos de dicho parámetro.
     * 
     * @param filtro Objeto que determina las condiciones para la búsqueda
     * @return La lista de solicitudes obtenida de la base de datos
     */
    @Override
    public List<PqrPqr> findPQRByFiltro(BuscarSolicitudVO filtro){
        //SELECT p FROM PqrPqr p
        List<PqrPqr> listaSolicitudesBD = null;
        try {
            String query = "SELECT p FROM PqrPqr p";
            if(filtro != null){
                //Se adhieren las condiciones de búsqueda
                String where = " WHERE 1=1";
                if(filtro.getNroRad() != null){
                    where += " AND p.idproceso = :idSolicitud";
                }
                if(filtro.getCedPeticionario() != null){
                    where += " AND p.idSolicitante.cedula = :cedulaSolicitante";
                }
                if(filtro.getCtaContrato() != null){
                    where += " AND p.codigoCuenta = :cuentaContrato";
                }
                if(filtro.getFechaSolicitud() != null){
                    where += " AND p.fechaSolicitudPqr = :fechaSolicitud";
                }
                if(filtro.getCodigoUsuario() != null){
                    query += ", PqrSolicitudesTecnico t";
                    where += " AND p.idproceso=t.idVersionPqr.pqrVersionPqrPK.idproceso"
                            + " AND t.tecnicoUsuario=:usuario";
                }
                query += where;
            }
            
            Query q = em.createQuery(query);
            
            //Se adhieren los valores para los parámetros
            if(filtro != null){
                //Se adhieren las condiciones de búsqueda
                if(filtro.getNroRad() != null){
                    //Se pasa el número de radicado a entero para no tener problemas
                    //con valores precedidos por 000...
                    q.setParameter("idSolicitud", "" + Integer.parseInt(filtro.getNroRad()));
                }
                if(filtro.getCedPeticionario() != null){
                    q.setParameter("cedulaSolicitante",Integer.parseInt(filtro.getCedPeticionario()));
                }
                if(filtro.getCtaContrato() != null){
                    q.setParameter("cuentaContrato",filtro.getCtaContrato());
                }
                if(filtro.getFechaSolicitud() != null){
                    q.setParameter("fechaSolicitud",filtro.getFechaSolicitud());
                }
                if(filtro.getCodigoUsuario() != null){
                    q.setParameter("usuario",filtro.getCodigoUsuario());
                }
            }
            
            listaSolicitudesBD = (List<PqrPqr>) q.getResultList();
        } catch (Exception e) {
            log.error("Error al ejecutar la consulta para obtener las solicitudes por filtro ", e);
        } finally {
            return listaSolicitudesBD;
        }
    }
    
}
