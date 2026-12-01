/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.tareas;

import javax.ejb.Local;

/**
 *
 * @author USUARIO
 */
@Local
public interface GenerarAlertasDiariasLocal {

    public void shutDownTimer();

    public void startUpTimer();
    
}
