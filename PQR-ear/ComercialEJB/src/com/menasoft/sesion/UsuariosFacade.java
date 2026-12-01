/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.Usuarios;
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
public class UsuariosFacade extends AbstractFacade<Usuarios> implements UsuariosFacadeLocal {

    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;
    static Logger log = Logger.getLogger(UsuariosFacade.class);

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public UsuariosFacade() {
        super(Usuarios.class);
    }

    @Override
    public Usuarios obtenerUsuarioPorCodigo(String codigoUsuario) {
        Query query = null;
        List<Usuarios> lstUsu = null;
        Usuarios usuario = null;
        try {
            query = em.createNamedQuery("Usuarios.findByCodigo");
            query.setParameter("codigo", codigoUsuario);
            //Este metodo getSingleResult
            lstUsu = (List<Usuarios>) query.getResultList();
            if (!lstUsu.isEmpty()) {
                usuario = lstUsu.get(0);
            }
        } catch (Exception e) {
            log.error("Error al consultar los usuarios:\n" + e.getMessage(), e);
        }
        return usuario;
    }

    @Override
    public Usuarios obtenerUsuarioPorCedula(String cedula) {
        Query query = null;
        List<Usuarios> lstUsu = null;
        Usuarios usuario = null;
        try {
            query = em.createNamedQuery("Usuarios.findByCedula");
            query.setParameter("cedula", cedula);
            lstUsu = (List<Usuarios>) query.getResultList();
            if (!lstUsu.isEmpty()) {
                usuario = lstUsu.get(0);
            }
        } catch (Exception e) {
            log.error("Error al consultar los usuarios:\n" + e.getMessage(), e);
        }
        return usuario;
    }
}
