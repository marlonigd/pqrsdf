/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public class VersionPqrVO implements Serializable {

    private int idVersionPqr;
    private String idproceso;
    private int idPasos;
    private int tipoSoporteVerpqr;
    private String nombreTipoSoporteVerPQR;
    private String nombreTipoSoporte;
    private Date fechaRegistroVerpqr;
    private Date fechaFinalVerpqr;
    private String observacionesVerpqr;
    private String codigoTecnico;
    private String nombreTecnico;
    private String nombreEstadoTecnico;
    private String nombreGrupoTecnico;
    private Boolean requierePruebas;
    private List<DatosCuentaVO> anexos;

    //    private List<PqrComunicaout> pqrComunicaoutList;
    //
    //    private List<PqrComunicain> pqrComunicainList;
    //
    //    private List<PqrPasos> pqrPasosList;
    //
    //    private List<PqrVersionpqrEstado> pqrVersionpqrEstadoList;
    public VersionPqrVO() {
    }

    public VersionPqrVO(int idVersionPqr, String idproceso, int idPasos, int tipoSoporteVerpqr, Date fechaRegistroVerpqr, Date fechaFinalVerpqr, String observacionesVerpqr, String codigoTecnico, String nombreTecnico) {
        this.idVersionPqr = idVersionPqr;
        this.idproceso = idproceso;
        this.idPasos = idPasos;
        this.tipoSoporteVerpqr = tipoSoporteVerpqr;
        this.fechaRegistroVerpqr = fechaRegistroVerpqr;
        this.fechaFinalVerpqr = fechaFinalVerpqr;
        this.observacionesVerpqr = observacionesVerpqr;
        this.codigoTecnico = codigoTecnico;
        this.nombreTecnico = nombreTecnico;
    }

    public int getIdVersionPqr() {
        return idVersionPqr;
    }

    public void setIdVersionPqr(int idVersionPqr) {
        this.idVersionPqr = idVersionPqr;
    }

    public String getIdproceso() {
        return idproceso;
    }

    public void setIdproceso(String idproceso) {
        this.idproceso = idproceso;
    }

    public int getIdPasos() {
        return idPasos;
    }

    public void setIdPasos(int idPasos) {
        this.idPasos = idPasos;
    }

    public int getTipoSoporteVerpqr() {
        return tipoSoporteVerpqr;
    }

    public void setTipoSoporteVerpqr(int tipoSoporteVerpqr) {
        this.tipoSoporteVerpqr = tipoSoporteVerpqr;
    }

    public String getNombreTipoSoporteVerPQR() {
        return nombreTipoSoporteVerPQR;
    }

    public void setNombreTipoSoporteVerPQR(String nombreTipoSoporteVerPQR) {
        this.nombreTipoSoporteVerPQR = nombreTipoSoporteVerPQR;
    }

    public Date getFechaRegistroVerpqr() {
        return fechaRegistroVerpqr;
    }

    public void setFechaRegistroVerpqr(Date fechaRegistroVerpqr) {
        this.fechaRegistroVerpqr = fechaRegistroVerpqr;
    }

    public Date getFechaFinalVerpqr() {
        return fechaFinalVerpqr;
    }

    public void setFechaFinalVerpqr(Date fechaFinalVerpqr) {
        this.fechaFinalVerpqr = fechaFinalVerpqr;
    }

    public String getObservacionesVerpqr() {
        return observacionesVerpqr;
    }

    public void setObservacionesVerpqr(String observacionesVerpqr) {
        this.observacionesVerpqr = observacionesVerpqr;
    }

    public String getCodigoTecnico() {
        return codigoTecnico;
    }

    public void setCodigoTecnico(String codigoTecnico) {
        this.codigoTecnico = codigoTecnico;
    }

    public String getNombreTecnico() {
        return nombreTecnico;
    }

    public void setNombreTecnico(String nombreTecnico) {
        this.nombreTecnico = nombreTecnico;
    }

    public String getNombreEstadoTecnico() {
        return nombreEstadoTecnico;
    }

    public void setNombreEstadoTecnico(String nombreEstadoTecnico) {
        this.nombreEstadoTecnico = nombreEstadoTecnico;
    }

    public String getNombreTipoSoporte() {
        return nombreTipoSoporte;
    }

    public void setNombreTipoSoporte(String nombreTipoSoporte) {
        this.nombreTipoSoporte = nombreTipoSoporte;
    }

    public String getNombreGrupoTecnico() {
        return nombreGrupoTecnico;
    }

    public void setNombreGrupoTecnico(String nombreGrupoTecnico) {
        this.nombreGrupoTecnico = nombreGrupoTecnico;
    }

    public Boolean getRequierePruebas() {
        return requierePruebas;
    }

    public void setRequierePruebas(Boolean requierePruebas) {
        this.requierePruebas = requierePruebas;
    }

    public List<DatosCuentaVO> getAnexos() {
        return anexos;
    }

    public void setAnexos(List<DatosCuentaVO> anexos) {
        this.anexos = anexos;
    }
    
    
    
}
