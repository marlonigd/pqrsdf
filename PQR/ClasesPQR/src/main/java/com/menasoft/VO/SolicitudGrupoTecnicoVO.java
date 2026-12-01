/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;

/**
 *
 * @author Salvador Limones
 */
public class SolicitudGrupoTecnicoVO implements Serializable {
    
    private VersionPqrVO versionSolicitud;
    private AlertasVO alertaSolicitud;
    private UsuarioVO datosTecnicoSolicitud;

    public VersionPqrVO getVersionSolicitud() {
        return versionSolicitud;
    }

    public void setVersionSolicitud(VersionPqrVO versionSolicitud) {
        this.versionSolicitud = versionSolicitud;
    }

    public AlertasVO getAlertaSolicitud() {
        return alertaSolicitud;
    }

    public void setAlertaSolicitud(AlertasVO alertaSolicitud) {
        this.alertaSolicitud = alertaSolicitud;
    }

    public UsuarioVO getDatosTecnicoSolicitud() {
        return datosTecnicoSolicitud;
    }

    public void setDatosTecnicoSolicitud(UsuarioVO datosTecnicoSolicitud) {
        this.datosTecnicoSolicitud = datosTecnicoSolicitud;
    }
    
    
    
}
