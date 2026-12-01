/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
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
@Table(name = "PQR_VERSION_PQR")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrVersionPqr.findAll", query = "SELECT p FROM PqrVersionPqr p"),
    @NamedQuery(name = "PqrVersionPqr.findByIdVersionPqr", query = "SELECT p FROM PqrVersionPqr p WHERE p.pqrVersionPqrPK.idVersionPqr = :idVersionPqr"),
    @NamedQuery(name = "PqrVersionPqr.findByIdproceso", query = "SELECT p FROM PqrVersionPqr p WHERE p.pqrVersionPqrPK.idproceso = :idproceso"),
    @NamedQuery(name = "PqrVersionPqr.findByIdprocesoOrdenadoPorRevision", query = "SELECT p FROM PqrVersionPqr p WHERE p.pqrVersionPqrPK.idproceso = :idproceso ORDER BY p.pqrVersionPqrPK.idVersionPqr"),
    @NamedQuery(name = "PqrVersionPqr.findByTipoSoporteVerpqr", query = "SELECT p FROM PqrVersionPqr p WHERE p.tipoSoporteVerpqr = :tipoSoporteVerpqr"),
    @NamedQuery(name = "PqrVersionPqr.findByFechaRegistroVerpqr", query = "SELECT p FROM PqrVersionPqr p WHERE p.fechaRegistroVerpqr = :fechaRegistroVerpqr"),
    @NamedQuery(name = "PqrVersionPqr.findByFechaFinalVerpqr", query = "SELECT p FROM PqrVersionPqr p WHERE p.fechaFinalVerpqr = :fechaFinalVerpqr"),
    @NamedQuery(name = "PqrVersionPqr.findByObservacionesVerpqr", query = "SELECT p FROM PqrVersionPqr p WHERE p.observacionesVerpqr = :observacionesVerpqr"),
    @NamedQuery(name = "PqrVersionPqr.findByRequierePruebasVerpqr", query = "SELECT p FROM PqrVersionPqr p WHERE p.requierePruebasVerpqr = :requierePruebasVerpqr")})
public class PqrVersionPqr implements Serializable {
    @JoinColumn(name = "ID_TIPO_NOTIFICACION", referencedColumnName = "ID_TIPO_NOTIFICACION")
    @ManyToOne
    private PqrTipoNotificacion idTipoNotificacion;

    @Basic(optional = false)
    @NotNull
    @Column(name = "ESTADO")
    private char estado;
    @Column(name = "ID_PASOS")
    private Integer idPasos;
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected PqrVersionPqrPK pqrVersionPqrPK;
    @Basic(optional = false)
    @NotNull
    @Column(name = "TIPO_SOPORTE_VERPQR")
    private int tipoSoporteVerpqr;
    @Basic(optional = false)
    @NotNull
    @Column(name = "FECHA_REGISTRO_VERPQR")
    @Temporal(TemporalType.DATE)
    private Date fechaRegistroVerpqr;
    @Basic(optional = false)
    @NotNull
    @Column(name = "FECHA_FINAL_VERPQR")
    @Temporal(TemporalType.DATE)
    private Date fechaFinalVerpqr;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 2147483647)
    @Column(name = "OBSERVACIONES_VERPQR")
    private String observacionesVerpqr;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "REQUIERE_PRUEBAS_VERPQR")
    private String requierePruebasVerpqr;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "pqrVersionPqr")
    private List<PqrComunicaout> pqrComunicaoutList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "pqrVersionPqr")
    private List<PqrComunicain> pqrComunicainList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "pqrVersionPqr")
    private List<PqrPasos> pqrPasosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "pqrVersionPqr")
    private List<PqrVersionpqrEstado> pqrVersionpqrEstadoList;
    @JoinColumn(name = "IDPROCESO", referencedColumnName = "IDPROCESO", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private PqrPqr pqrPqr;

    public PqrVersionPqr() {
    }

    public PqrVersionPqr(PqrVersionPqrPK pqrVersionPqrPK) {
        this.pqrVersionPqrPK = pqrVersionPqrPK;
    }

    public PqrVersionPqr(PqrVersionPqrPK pqrVersionPqrPK, int tipoSoporteVerpqr, Date fechaRegistroVerpqr, Date fechaFinalVerpqr, String observacionesVerpqr) {
        this.pqrVersionPqrPK = pqrVersionPqrPK;
        this.tipoSoporteVerpqr = tipoSoporteVerpqr;
        this.fechaRegistroVerpqr = fechaRegistroVerpqr;
        this.fechaFinalVerpqr = fechaFinalVerpqr;
        this.observacionesVerpqr = observacionesVerpqr;
    }

    public PqrVersionPqr(int idVersionPqr, String idproceso) {
        this.pqrVersionPqrPK = new PqrVersionPqrPK(idVersionPqr, idproceso);
    }

    public PqrVersionPqrPK getPqrVersionPqrPK() {
        return pqrVersionPqrPK;
    }

    public void setPqrVersionPqrPK(PqrVersionPqrPK pqrVersionPqrPK) {
        this.pqrVersionPqrPK = pqrVersionPqrPK;
    }

    public int getTipoSoporteVerpqr() {
        return tipoSoporteVerpqr;
    }

    public void setTipoSoporteVerpqr(int tipoSoporteVerpqr) {
        this.tipoSoporteVerpqr = tipoSoporteVerpqr;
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

    public String getRequierePruebasVerpqr() {
        return requierePruebasVerpqr;
    }

    public void setRequierePruebasVerpqr(String requierePruebasVerpqr) {
        this.requierePruebasVerpqr = requierePruebasVerpqr;
    }

    @XmlTransient
    public List<PqrComunicaout> getPqrComunicaoutList() {
        return pqrComunicaoutList;
    }

    public void setPqrComunicaoutList(List<PqrComunicaout> pqrComunicaoutList) {
        this.pqrComunicaoutList = pqrComunicaoutList;
    }

    @XmlTransient
    public List<PqrComunicain> getPqrComunicainList() {
        return pqrComunicainList;
    }

    public void setPqrComunicainList(List<PqrComunicain> pqrComunicainList) {
        this.pqrComunicainList = pqrComunicainList;
    }

    @XmlTransient
    public List<PqrPasos> getPqrPasosList() {
        return pqrPasosList;
    }

    public void setPqrPasosList(List<PqrPasos> pqrPasosList) {
        this.pqrPasosList = pqrPasosList;
    }

    @XmlTransient
    public List<PqrVersionpqrEstado> getPqrVersionpqrEstadoList() {
        return pqrVersionpqrEstadoList;
    }

    public void setPqrVersionpqrEstadoList(List<PqrVersionpqrEstado> pqrVersionpqrEstadoList) {
        this.pqrVersionpqrEstadoList = pqrVersionpqrEstadoList;
    }

    public PqrPqr getPqrPqr() {
        return pqrPqr;
    }

    public void setPqrPqr(PqrPqr pqrPqr) {
        this.pqrPqr = pqrPqr;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (pqrVersionPqrPK != null ? pqrVersionPqrPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrVersionPqr)) {
            return false;
        }
        PqrVersionPqr other = (PqrVersionPqr) object;
        if ((this.pqrVersionPqrPK == null && other.pqrVersionPqrPK != null) || (this.pqrVersionPqrPK != null && !this.pqrVersionPqrPK.equals(other.pqrVersionPqrPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrVersionPqr[ pqrVersionPqrPK=" + pqrVersionPqrPK + " ]";
    }

    public Integer getIdPasos() {
        return idPasos;
    }

    public void setIdPasos(Integer idPasos) {
        this.idPasos = idPasos;
    }

    public char getEstado() {
        return estado;
    }

    public void setEstado(char estado) {
        this.estado = estado;
    }

    public PqrTipoNotificacion getIdTipoNotificacion() {
        return idTipoNotificacion;
    }

    public void setIdTipoNotificacion(PqrTipoNotificacion idTipoNotificacion) {
        this.idTipoNotificacion = idTipoNotificacion;
    }
}
