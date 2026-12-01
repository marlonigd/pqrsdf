/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrDatosadicionalesUsuarios;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrDatosadicionalesUsuariosFacadeLocal {

    void create(PqrDatosadicionalesUsuarios pqrDatosadicionalesUsuarios);

    void edit(PqrDatosadicionalesUsuarios pqrDatosadicionalesUsuarios);

    void remove(PqrDatosadicionalesUsuarios pqrDatosadicionalesUsuarios);

    PqrDatosadicionalesUsuarios find(Object id);

    List<PqrDatosadicionalesUsuarios> findAll();

    List<PqrDatosadicionalesUsuarios> findRange(int[] range);

    int count();

    public List<PqrDatosadicionalesUsuarios> findByUserRol(Integer rol);

    public List<PqrDatosadicionalesUsuarios> findByUserRolGrupoTecnico(Integer grupoTecnico);

    public Integer findRolByUser(String usuario);

    public PqrDatosadicionalesUsuarios findByEmail(String emailDetausu);
    
}
