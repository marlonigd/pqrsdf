/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.tareas;

import javax.ejb.Remote;

/**
 *
 * @author USUARIO
 */
@Remote
public interface GenerarAlertasDiariasRemote {

    public void shutDownTimer();

    public void startUpTimer();
    
}
