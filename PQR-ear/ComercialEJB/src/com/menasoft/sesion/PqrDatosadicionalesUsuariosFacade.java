/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrDatosadicionalesUsuarios;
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
public class PqrDatosadicionalesUsuariosFacade extends AbstractFacade<PqrDatosadicionalesUsuarios> implements PqrDatosadicionalesUsuariosFacadeLocal {

    static Logger log = Logger.getLogger(PqrDatosadicionalesUsuariosFacade.class);
    @PersistenceContext(unitName = "ComercialesEJBPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PqrDatosadicionalesUsuariosFacade() {
        super(PqrDatosadicionalesUsuarios.class);
    }

    /**
     * Consulta los usuarios por ROl para PQR
     *
     * @param rol: codigo del rol a buscar
     * @return Listas de usuarios asociados al rol
     */
    @Override
    public List<PqrDatosadicionalesUsuarios> findByUserRol(Integer rol) {
        List<PqrDatosadicionalesUsuarios> pdu = null;
        try {
            String consulta = "SELECT p FROM PqrDatosadicionalesUsuarios p WHERE p.rolDetausu.idRol = :rolDetausu";
            consulta += " AND p.vacacionesDetausu=0 AND p.incapacidadDetausu=0 AND p.estadoDetausu<>0 ";
            consulta += " ORDER by p.codigoDetausu";
            Query q = em.createQuery(consulta);
            q.setParameter("rolDetausu", rol);
            pdu = q.getResultList();
        } catch (Exception e) {
            log.error("Error al obtener usuarios por ROl: ", e);
        } finally {
            return pdu;
        }
    }

    /**
     * Obtenei el listado de usuarios diferentes al rol 1 asociados al grupo
     * @param grupoTecnico: Codigo del grupo técnico a buscar
     * @return Listado de usuario de PQR.
     */
    @Override
    public List<PqrDatosadicionalesUsuarios> findByUserRolGrupoTecnico(Integer grupoTecnico) {
        List<PqrDatosadicionalesUsuarios> pdu = null;
        try {
            String consulta = "SELECT p FROM PqrDatosadicionalesUsuarios p WHERE p.rolDetausu <> 1";
            consulta += " AND p.grupoTecnico.idGrupoTecnico=:grupoTecnico";
            consulta += " AND p.vacacionesDetausu=0 AND p.incapacidadDetausu=0 AND p.estadoDetausu<>0 ";
            consulta += " ORDER by p.codigoDetausu";
            Query q = em.createQuery(consulta);
            q.setParameter("grupoTecnico", grupoTecnico);
            pdu = q.getResultList();
        } catch (Exception e) {
            log.error("Error al obtener usuarios por ROl y grupo Tecnico: ", e);
        } finally {
            return pdu;
        }
    }
    
    /**
     * Obtiene el Rol del usuario a partir del codigo
     * @param usuario: código d eusuario
     * @return Rol del usuario
     */
    @Override
    public Integer findRolByUser(String usuario){
        Integer rol = null;
        try {
            Query q = em.createNamedQuery("PqrDatosadicionalesUsuarios.findByCodigoDetausu");
            q.setParameter("codigoDetausu", usuario);
            PqrDatosadicionalesUsuarios pdu = (PqrDatosadicionalesUsuarios) q.getSingleResult();
            if(pdu!=null){
                rol = pdu.getRolDetausu().getIdRol();
            }
        } catch (Exception e) {
            log.error("Error al obtener rol de usuario", e);
        }finally{
            return rol;
        }
    }
    
    /**
     * Obtener usuario por correo elecrónico
     * @param emailDetausu: correo electrónico usuario
     * @return Usuari asociado al email
     */
    @Override
    public  PqrDatosadicionalesUsuarios findByEmail(String emailDetausu){
        PqrDatosadicionalesUsuarios usuarios = null;
        try {
            Query q = em.createNamedQuery("PqrDatosadicionalesUsuarios.findByEmailDetausu");
            q.setParameter("emailDetausu", emailDetausu);
            usuarios = (PqrDatosadicionalesUsuarios) q.getSingleResult();
        } catch (Exception e) {
            log.error("Error al obtener usuario por EMAIL", e);
        }finally{
            return usuarios;
        }
    }
}
