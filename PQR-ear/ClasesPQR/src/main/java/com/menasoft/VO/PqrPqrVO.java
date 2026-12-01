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
public class PqrPqrVO implements Serializable {
    private String pretensionPqr;

    private String idproceso;

    private Date fechaSolicitudPqr;

    private Date fechaFinalizacion;

    private TipoPqrVO idTipo;

    private SubGrupoVo idSubgrupo;

    private SolicitanteVO idSolicitante;

    private GrupoVO idGrupo;

    private ClaseVO codigoClase;

    private List<VersionPqrVO> pqrVersionPqrList;

    private String codigoCuenta;
    
    private CanalAtencionVO canalAtencion;
    
    private String nombreCanal;

    public String getPretensionPqr() {
        return pretensionPqr;
    }

    public void setPretensionPqr(String pretensionPqr) {
        this.pretensionPqr = pretensionPqr;
    }

    public String getIdproceso() {
        return idproceso;
    }

    public void setIdproceso(String idproceso) {
        this.idproceso = idproceso;
    }

    public Date getFechaSolicitudPqr() {
        return fechaSolicitudPqr;
    }

    public void setFechaSolicitudPqr(Date fechaSolicitudPqr) {
        this.fechaSolicitudPqr = fechaSolicitudPqr;
    }

    public Date getFechaFinalizacion() {
        return fechaFinalizacion;
    }

    public void setFechaFinalizacion(Date fechaFinalizacion) {
        this.fechaFinalizacion = fechaFinalizacion;
    }

    public TipoPqrVO getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(TipoPqrVO idTipo) {
        this.idTipo = idTipo;
    }

    public SubGrupoVo getIdSubgrupo() {
        return idSubgrupo;
    }

    public void setIdSubgrupo(SubGrupoVo idSubgrupo) {
        this.idSubgrupo = idSubgrupo;
    }

    public SolicitanteVO getIdSolicitante() {
        return idSolicitante;
    }

    public void setIdSolicitante(SolicitanteVO idSolicitante) {
        this.idSolicitante = idSolicitante;
    }

    public GrupoVO getIdGrupo() {
        return idGrupo;
    }

    public void setIdGrupo(GrupoVO idGrupo) {
        this.idGrupo = idGrupo;
    }

    public ClaseVO getCodigoClase() {
        return codigoClase;
    }

    public void setCodigoClase(ClaseVO codigoClase) {
        this.codigoClase = codigoClase;
    }

    public List<VersionPqrVO> getPqrVersionPqrList() {
        return pqrVersionPqrList;
    }

    public void setPqrVersionPqrList(List<VersionPqrVO> pqrVersionPqrList) {
        this.pqrVersionPqrList = pqrVersionPqrList;
    }

    public String getCodigoCuenta() {
        return codigoCuenta;
    }

    public void setCodigoCuenta(String codigoCuenta) {
        this.codigoCuenta = codigoCuenta;
    }

    public String getNombreCanal() {
        return nombreCanal;
    }

    public void setNombreCanal(String nombreCanal) {
        this.nombreCanal = nombreCanal;
    }

    public CanalAtencionVO getCanalAtencion() {
        return canalAtencion;
    }

    public void setCanalAtencion(CanalAtencionVO canalAtencion) {
        this.canalAtencion = canalAtencion;
    }
    
    
    
}
