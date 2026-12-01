/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.Conceptos;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import org.jboss.ejb3.annotation.LocalBinding;

/**
 *
 * @author USUARIO
 */
@Stateless
@LocalBinding(jndiBinding = "Conceptos/Local")
public class ConceptosFacade extends AbstractFacade<Conceptos> implements ConceptosFacadeLocal {

   @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public ConceptosFacade() {
        super(Conceptos.class);
    }

}
