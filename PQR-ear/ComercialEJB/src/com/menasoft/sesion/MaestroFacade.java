/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.Maestro;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 *
 * @author USUARIO
 */
@Stateless
public class MaestroFacade extends AbstractFacade<Maestro> implements MaestroFacadeLocal {

    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public MaestroFacade() {
        super(Maestro.class);
    }

    public Maestro obtenerUsuarioPorNombreUsuario(String nombreUsuario) {

        Query query = em.createNamedQuery("Maestro.findByNombre");
        query.setParameter("nombre", nombreUsuario);
        Maestro m = (Maestro) query.getSingleResult();
        if (m != null) {
            return m;
        } else {
            return null;
        }
    }

    
    /**
     * obtiene el maestroUsuario por codigo de cuenta. 
     * @param codigoCuenta
     * @return 
     */
    public Maestro obtenerUsuarioPorCodigoCuenta(String codigoCuenta) {
         Query query = em.createNamedQuery("Maestro.findByCodigo").setParameter("codigo", codigoCuenta);
        List<Maestro> listam = query.getResultList();
        if (listam != null && !listam.isEmpty()) {
            return listam.get(0);
        } else {
            return null;
        }
    }
}
