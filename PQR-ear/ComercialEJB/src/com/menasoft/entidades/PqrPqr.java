/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "PQR_PQR")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrPqr.findAll", query = "SELECT p FROM PqrPqr p"),
    @NamedQuery(name = "PqrPqr.findByPretensionPqr", query = "SELECT p FROM PqrPqr p WHERE p.pretensionPqr = :pretensionPqr"),
    @NamedQuery(name = "PqrPqr.findByIdproceso", query = "SELECT p FROM PqrPqr p WHERE p.idproceso = :idproceso"),
    @NamedQuery(name = "PqrPqr.findByFechaSolicitudPqr", query = "SELECT p FROM PqrPqr p WHERE p.fechaSolicitudPqr = :fechaSolicitudPqr"),
    @NamedQuery(name = "PqrPqr.findByFechaFinalizacion", query = "SELECT p FROM PqrPqr p WHERE p.fechaFinalizacion = :fechaFinalizacion")})
public class PqrPqr implements Serializable {
    @JoinColumn(name = "ID_TIPO_TRAMITE", referencedColumnName = "ID_TIPO_TRAMITE")
    @ManyToOne
    private PqrTipoTramite idTipoTramite;
    @JoinColumn(name = "ID_TIPO_RESPUESTA", referencedColumnName = "ID_TIPO_RESPUESTA")
    @ManyToOne
    private PqrTipoRespuesta idTipoRespuesta;
    @JoinColumn(name = "ID_SERVICIO_PRESTADO", referencedColumnName = "ID_SERVICIO_PRESTADO")
    @ManyToOne
    private PqrServicioPrestado idServicioPrestado;
    @OneToMany(mappedBy = "idprocesoOriginal")
    private Collection<PqrPqr> pqrPqrCollection;
    @JoinColumn(name = "IDPROCESO_ORIGINAL", referencedColumnName = "IDPROCESO")
    @ManyToOne
    private PqrPqr idprocesoOriginal;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "pqrPqr")
    private PqrAlertaPqr pqrAlertaPqr;
    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 2147483647)
    @Column(name = "PRETENSION_PQR")
    private String pretensionPqr;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "IDPROCESO")
    private String idproceso;
    @Basic(optional = false)
    @NotNull
    @Column(name = "FECHA_SOLICITUD_PQR")
    @Temporal(TemporalType.DATE)
    private Date fechaSolicitudPqr;
    @Basic(optional = false)
    @NotNull
    @Column(name = "FECHA_FINALIZACION")
    @Temporal(TemporalType.DATE)
    private Date fechaFinalizacion;
    @JoinColumn(name = "ID_TIPO", referencedColumnName = "ID_TIPO")
    @ManyToOne(optional = false)
    private PqrTipo idTipo;
    @JoinColumn(name = "ID_SUBGRUPO", referencedColumnName = "ID_SUBGRUPO")
    @ManyToOne
    private PqrSubgrupo idSubgrupo;
    @JoinColumn(name = "ID_SOLICITANTE", referencedColumnName = "ID_SOLICITANTE")
    @ManyToOne
    private PqrSolicitante idSolicitante;
    @JoinColumn(name = "ID_GRUPO", referencedColumnName = "ID_GRUPO")
    @ManyToOne
    private PqrGrupo idGrupo;
    @JoinColumn(name = "CODIGO_CLASE", referencedColumnName = "ID_CLASE")
    @ManyToOne(optional = false)
    private PqrClasificacion codigoClase;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "pqrPqr")
    private List<PqrVersionPqr> pqrVersionPqrList;
    @Basic(optional = true)
    @NotNull
    @Size(min = 1, max = 6)
    @Column(name = "CODIGO_CUENTA")
    private String codigoCuenta;
    @JoinColumn(name = "TIPO_CANAL",referencedColumnName = "ID_CANAL_ATENCION")
    @OneToOne(optional = false)
    private PqrCanalAtencion tipoCanal;
    
    public PqrPqr() {
    }

    public PqrPqr(String idproceso) {
        this.idproceso = idproceso;
    }

    public PqrPqr(String idproceso, String pretensionPqr, Date fechaSolicitudPqr, Date fechaFinalizacion) {
        this.idproceso = idproceso;
        this.pretensionPqr = pretensionPqr;
        this.fechaSolicitudPqr = fechaSolicitudPqr;
        this.fechaFinalizacion = fechaFinalizacion;
    }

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

    public PqrTipo getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(PqrTipo idTipo) {
        this.idTipo = idTipo;
    }

    public PqrSubgrupo getIdSubgrupo() {
        return idSubgrupo;
    }

    public void setIdSubgrupo(PqrSubgrupo idSubgrupo) {
        this.idSubgrupo = idSubgrupo;
    }

    public PqrSolicitante getIdSolicitante() {
        return idSolicitante;
    }

    public void setIdSolicitante(PqrSolicitante idSolicitante) {
        this.idSolicitante = idSolicitante;
    }

    public PqrGrupo getIdGrupo() {
        return idGrupo;
    }

    public void setIdGrupo(PqrGrupo idGrupo) {
        this.idGrupo = idGrupo;
    }

    public PqrClasificacion getCodigoClase() {
        return codigoClase;
    }

    public void setCodigoClase(PqrClasificacion codigoClase) {
        this.codigoClase = codigoClase;
    }

    @XmlTransient
    public List<PqrVersionPqr> getPqrVersionPqrList() {
        return pqrVersionPqrList;
    }

    public void setPqrVersionPqrList(List<PqrVersionPqr> pqrVersionPqrList) {
        this.pqrVersionPqrList = pqrVersionPqrList;
    }

    public String getCodigoCuenta() {
        return codigoCuenta;
    }

    public void setCodigoCuenta(String codigoCuenta) {
        this.codigoCuenta = codigoCuenta;
    }

    public PqrCanalAtencion getTipoCanal() {
        return tipoCanal;
    }

    public void setTipoCanal(PqrCanalAtencion pqrCanalAtencion) {
        this.tipoCanal = pqrCanalAtencion;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idproceso != null ? idproceso.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrPqr)) {
            return false;
        }
        PqrPqr other = (PqrPqr) object;
        if ((this.idproceso == null && other.idproceso != null) || (this.idproceso != null && !this.idproceso.equals(other.idproceso))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrPqr[ idproceso=" + idproceso + " ]";
    }

    public PqrAlertaPqr getPqrAlertaPqr() {
        return pqrAlertaPqr;
    }

    public void setPqrAlertaPqr(PqrAlertaPqr pqrAlertaPqr) {
        this.pqrAlertaPqr = pqrAlertaPqr;
    }

    public PqrTipoTramite getIdTipoTramite() {
        return idTipoTramite;
    }

    public void setIdTipoTramite(PqrTipoTramite idTipoTramite) {
        this.idTipoTramite = idTipoTramite;
    }

    public PqrTipoRespuesta getIdTipoRespuesta() {
        return idTipoRespuesta;
    }

    public void setIdTipoRespuesta(PqrTipoRespuesta idTipoRespuesta) {
        this.idTipoRespuesta = idTipoRespuesta;
    }

    public PqrServicioPrestado getIdServicioPrestado() {
        return idServicioPrestado;
    }

    public void setIdServicioPrestado(PqrServicioPrestado idServicioPrestado) {
        this.idServicioPrestado = idServicioPrestado;
    }

    @XmlTransient
    public Collection<PqrPqr> getPqrPqrCollection() {
        return pqrPqrCollection;
    }

    public void setPqrPqrCollection(Collection<PqrPqr> pqrPqrCollection) {
        this.pqrPqrCollection = pqrPqrCollection;
    }

    public PqrPqr getIdprocesoOriginal() {
        return idprocesoOriginal;
    }

    public void setIdprocesoOriginal(PqrPqr idprocesoOriginal) {
        this.idprocesoOriginal = idprocesoOriginal;
    }
    
}
