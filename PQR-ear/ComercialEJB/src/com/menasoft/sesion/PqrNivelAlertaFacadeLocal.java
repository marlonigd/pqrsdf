/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.sesion;

import com.menasoft.entidades.PqrNivelAlerta;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface PqrNivelAlertaFacadeLocal {

    void create(PqrNivelAlerta pqrNivelAlerta);

    void edit(PqrNivelAlerta pqrNivelAlerta);

    void remove(PqrNivelAlerta pqrNivelAlerta);

    PqrNivelAlerta find(Object id);

    List<PqrNivelAlerta> findAll();

    List<PqrNivelAlerta> findRange(int[] range);

    int count();
    
}
