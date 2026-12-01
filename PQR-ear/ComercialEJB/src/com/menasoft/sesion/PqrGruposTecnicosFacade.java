/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrGruposTecnicos;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author USUARIO
 */
@Stateless
public class PqrGruposTecnicosFacade extends AbstractFacade<PqrGruposTecnicos> implements PqrGruposTecnicosFacadeLocal {
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrGruposTecnicosFacade() {
        super(PqrGruposTecnicos.class);
    }
    
}
