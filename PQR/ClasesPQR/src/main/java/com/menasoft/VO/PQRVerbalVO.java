/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author diegof
 */
public class PQRVerbalVO implements Serializable {

    private String procesoID;
    private String DocId;
    private Date fechaSolicitud;
    private Date fechaVencimiento;
    private String grupoCodigo;
    private String subGrupoCodigo;
    private String claseCodigo;
    private String respuesta;
    private Date fechaNoti;
    private String corriIni;
    private String corriFin;
    private String solicita;
    private String idCuenta;
    private String identificacion;
    private String direccion;
    private String pretension;
    private String responsable;
    private String codigoEstadoResponsable;
    private String nombreEstadoResponsable;
    private String fechaIni;
    private String fechaFin;
    private String observaciones;
    private String estado;
    private String nombreEstado;
    private SolicitanteVO solicitante;
    private SolicitanteVO usuarioMaestro;
    private String cedula;
    private String codigoUsuario;
    private String telefono;
    private String tipoCanal;
    private String accionesOrden;
    private String tipoRespuesta;
    private String tipoServicio;
    private String tipoTramite;
    


    public String getProcesoID() {
        return procesoID;
    }

    public void setProcesoID(String procesoID) {
        this.procesoID = procesoID;
    }

    public String getDocId() {
        return DocId;
    }

    public void setDocId(String DocId) {
        this.DocId = DocId;
    }

    public Date getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(Date fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public Date getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getGrupoCodigo() {
        return grupoCodigo;
    }

    public void setGrupoCodigo(String grupoCodigo) {
        this.grupoCodigo = grupoCodigo;
    }

    public String getSubGrupoCodigo() {
        return subGrupoCodigo;
    }

    public void setSubGrupoCodigo(String subGrupoCodigo) {
        this.subGrupoCodigo = subGrupoCodigo;
    }

    public String getClaseCodigo() {
        return claseCodigo;
    }

    public void setClaseCodigo(String claseCodigo) {
        this.claseCodigo = claseCodigo;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }

    public Date getFechaNoti() {
        return fechaNoti;
    }

    public void setFechaNoti(Date fechaNoti) {
        this.fechaNoti = fechaNoti;
    }

    public String getCorriIni() {
        return corriIni;
    }

    public void setCorriIni(String corriIni) {
        this.corriIni = corriIni;
    }

    public String getCorriFin() {
        return corriFin;
    }

    public void setCorriFin(String corriFin) {
        this.corriFin = corriFin;
    }

    public String getSolicita() {
        return solicita;
    }

    public void setSolicita(String solicita) {
        this.solicita = solicita;
    }

    public String getIdCuenta() {
        return idCuenta;
    }

    public void setIdCuenta(String idCuenta) {
        this.idCuenta = idCuenta;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getPretension() {
        return pretension;
    }

    public void setPretension(String pretension) {
        this.pretension = pretension;
    }

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    public String getCodigoEstadoResponsable() {
        return codigoEstadoResponsable;
    }

    public void setCodigoEstadoResponsable(String codigoEstadoResponsable) {
        this.codigoEstadoResponsable = codigoEstadoResponsable;
    }

    public String getNombreEstadoResponsable() {
        return nombreEstadoResponsable;
    }

    public void setNombreEstadoResponsable(String nombreEstadoResponsable) {
        this.nombreEstadoResponsable = nombreEstadoResponsable;
    }   

    public String getFechaIni() {
        return fechaIni;
    }

    public void setFechaIni(String fechaIni) {
        this.fechaIni = fechaIni;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNombreEstado() {
        return nombreEstado;
    }

    public void setNombreEstado(String nombreEstado) {
        this.nombreEstado = nombreEstado;
    }

    public SolicitanteVO getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(SolicitanteVO solicitante) {
        this.solicitante = solicitante;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getCodigoUsuario() {
        return codigoUsuario;
    }

    public void setCodigoUsuario(String codigoUsuario) {
        this.codigoUsuario = codigoUsuario;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public SolicitanteVO getUsuarioMaestro() {
        return usuarioMaestro;
    }

    public void setUsuarioMaestro(SolicitanteVO usuarioMaestro) {
        this.usuarioMaestro = usuarioMaestro;
    }


    public String getTipoCanal() {
        return tipoCanal;
    }

    public void setTipoCanal(String tipoCanal) {
        this.tipoCanal = tipoCanal;
    }

    public String getAccionesOrden() {
        return accionesOrden;
    }

    public void setAccionesOrden(String accionesOrden) {
        this.accionesOrden = accionesOrden;
    }

    public String getTipoRespuesta() {
        return tipoRespuesta;
    }

    public void setTipoRespuesta(String tipoRespuesta) {
        this.tipoRespuesta = tipoRespuesta;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public String getTipoTramite() {
        return tipoTramite;
    }

    public void setTipoTramite(String tipoTramite) {
        this.tipoTramite = tipoTramite;
    }
    
 
    
    
    
}
