/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrMenus;
import java.util.ArrayList;
import java.util.Iterator;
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
public class PqrMenusFacade extends AbstractFacade<PqrMenus> implements PqrMenusFacadeLocal {
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrMenusFacade() {
        super(PqrMenus.class);
    }

    @Override
    public List<PqrMenus> findByUsuario(String usuario) {
        String consulta = "SELECT " +
        "  PQR_MENUS.OPCION_MENU " +
        " FROM " +
        " PQR_MENUS " +
        " INNER JOIN PQR_ROLESMENUS ON (PQR_MENUS.OPCION_MENU=PQR_ROLESMENUS.OPCION_MENU) " +
        " INNER JOIN PQR_ROLES ON (PQR_ROLESMENUS.ID_ROL=PQR_ROLES.ID_ROL) " +
        " INNER JOIN PQR_USUARIOSROLES ON (PQR_USUARIOSROLES.ID_ROL=PQR_ROLES.ID_ROL) " +  
        " INNER JOIN PQR_DATOSADICIONALES_USUARIOS ON (PQR_USUARIOSROLES.CODIGO_DETAUSU=PQR_DATOSADICIONALES_USUARIOS.CODIGO_DETAUSU) " +
        " WHERE " +
        " (PQR_DATOSADICIONALES_USUARIOS.CODIGO_DETAUSU = :usuario) " + 
        " GROUP BY PQR_MENUS.OPCION_MENU";
        Query  query = em.createNativeQuery(consulta);
        query.setParameter("usuario", usuario);
        List<Integer> resultados = query.getResultList();
        List<PqrMenus> salida = new ArrayList<PqrMenus>();
        for (Iterator<Integer> it = resultados.iterator(); it.hasNext();) {
            Integer integer = it.next();
            PqrMenus objeto = this.find(integer);
            if(objeto!= null)
                salida.add(objeto);
        }
        
        return salida;
    }
    
}
