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
public class SolicitudBuscarSolicitudVO implements Serializable {
    
    private PqrPqrVO solicitud;
    private VersionPqrVO ultimaVersion;

    public PqrPqrVO getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(PqrPqrVO solicitud) {
        this.solicitud = solicitud;
    }

    public VersionPqrVO getUltimaVersion() {
        return ultimaVersion;
    }

    public void setUltimaVersion(VersionPqrVO ultimaVersion) {
        this.ultimaVersion = ultimaVersion;
    }
    
}
