/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrAlertaPqr;
import com.menasoft.entidades.PqrPqr;
import com.menasoft.entidades.PqrVersionPqr;
import com.menasoft.entidades.PqrSolicitudesTecnico;
import java.util.ArrayList;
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
public class PqrAlertaPqrFacade extends AbstractFacade<PqrAlertaPqr> implements PqrAlertaPqrFacadeLocal {

    static Logger log = Logger.getLogger(PqrAlertaPqrFacade.class);
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrAlertaPqrFacade() {
        super(PqrAlertaPqr.class);
    }

    @Override
    public List<PqrAlertaPqr> obtenerAlertasPorNivel(String nivelAlerta) {
        List<PqrAlertaPqr> listaAlertas = new ArrayList<PqrAlertaPqr>();
        String sql = "SELECT pa FROM PqrAlertaPqr pa WHERE pa.nivelAlerta.nombreAlerta = :nivelAlerta";
        Query query = em.createQuery(sql);
        query.setParameter("nivelAlerta", nivelAlerta);
        listaAlertas = query.getResultList();
        if (listaAlertas != null && !listaAlertas.isEmpty()) {
            return listaAlertas;
        } else {
            return null;
        }


    }

    @Override
    public List<PqrAlertaPqr> obtenerListaAlertasPorNivelyUsuario(String nivelAlerta, String usuario) {

        List<PqrAlertaPqr> listaAlertas = null;
        try {
//         String sql = "select st.idVersionPqr.pqrPqr.pqrAlertaPqr from PqrSolicitudesTecnico st where st.tecnicoUsuario =:usuario "
//         + "and st.idVersionPqr.pqrPqr.pqrAlertaPqr.nivelAlerta.nombreAlerta = :nivelAlerta";
            String sql = "select a.idproceso,a.dias_faltantes,a.nivel_alerta "
                    + "from pqr_alerta_pqr a, pqr_pqr p, pqr_solicitudes_tecnico t,pqr_version_pqr v "
                    + "where a.idproceso=p.idproceso "
                    + "and (p.idproceso=t.idproceso "
                    + "and (p.idproceso=v.idproceso "
                    + "and v.id_version_pqr=t.id_version_pqr) "
                    + "and v.estado='A') "
                    + "and t.tecnico_usuario=:usuario "
                    + "and a.nivel_alerta=:nivelAlerta";
            /*     String sql = "SELECT pa FROM PqrSolicitudesTecnico st "
             + "JOIN st.idVersionPqr pqrV "
             + "JOIN pqrV.pqrVersionPqrPK pk "
             + "JOIN PqrPqr pqr "
             + "JOIN pqr.pqrAlertaPqr pa"
             + "WHERE pqr.idproceso = pk.idproceso"
             + "and st.tecnicoUsuario =:usuario "
             + "and pa.nivelAlerta.nombreAlerta = :nivelAlerta ";
            
             String sql  ="SELECT pa FROM PqrAlertaPqr pa "
             + "JOIN pa.pqrPqr pqr"
             + "JOIN pqr."
                    
             */ /* String sql = "select pa from "+PqrAlertaPqr.class.getSimpleName()+" pa "
             + " join "+PqrPqr.class.getSimpleName() +" pqr where pa.idproceso = pqr.idproceso "
             + "inner join "+PqrVersionPqr.class.getSimpleName()+" pv on (pa.idproceso = pv.pqrVersionPqrPK.idproceso) "
             + "inner join "+PqrSolicitudesTecnico.class.getSimpleName()+" st on (st.idVersionPqr.pqrVersionPqrPK.idproceso=pv.pqrVersionPqrPK.idproceso) "
             + "where pa.nivelAlerta.nombreAlerta = :nivelAlerta "
             + "and st.tecnicoUsuario =:usuario";*/
            //Query query = em.createQuery(sql);
            Query query = em.createNativeQuery(sql, PqrAlertaPqr.class);
            query.setParameter("usuario", usuario);
            query.setParameter("nivelAlerta", nivelAlerta);

            listaAlertas = query.getResultList();
            if (listaAlertas != null && !listaAlertas.isEmpty()) {
                return listaAlertas;
            } else {
                return null;
            }
        } catch (Exception e) {
            log.error("Error al obtenerListaAlertasPorNivelyUsuario: ", e);
            e.printStackTrace();
        } finally {
            return listaAlertas;
        }



    }
}
