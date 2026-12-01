/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;

/**
 *
 * @author diegof
 */


/**
 * clase para almacenar u obtener el paso actual de la PQR
 * 
 */
public class PasoActualVO implements Serializable{
    
    private String idProceso;
    private String idPasoActual;
    private String nombrePasoActual;
    private String idPasoSiguiente;
    private String nombrePasoSiguiente;

    public String getIdProceso() {
        return idProceso;
    }

    public void setIdProceso(String idProceso) {
        this.idProceso = idProceso;
    }

    public String getIdPasoActual() {
        return idPasoActual;
    }

    public void setIdPasoActual(String idPasoActual) {
        this.idPasoActual = idPasoActual;
    }

    public String getNombrePasoActual() {
        return nombrePasoActual;
    }

    public void setNombrePasoActual(String nombrePasoActual) {
        this.nombrePasoActual = nombrePasoActual;
    }

    public String getIdPasoSiguiente() {
        return idPasoSiguiente;
    }

    public void setIdPasoSiguiente(String idPasoSiguiente) {
        this.idPasoSiguiente = idPasoSiguiente;
    }

    public String getNombrePasoSiguiente() {
        return nombrePasoSiguiente;
    }

    public void setNombrePasoSiguiente(String nombrePasoSiguiente) {
        this.nombrePasoSiguiente = nombrePasoSiguiente;
    }
    
    
}
