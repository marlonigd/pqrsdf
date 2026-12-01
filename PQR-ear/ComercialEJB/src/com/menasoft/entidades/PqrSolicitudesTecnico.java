/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "PQR_SOLICITUDES_TECNICO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrSolicitudesTecnico.findAll", query = "SELECT p FROM PqrSolicitudesTecnico p"),
    @NamedQuery(name = "PqrSolicitudesTecnico.findByFechaInicio", query = "SELECT p FROM PqrSolicitudesTecnico p WHERE p.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "PqrSolicitudesTecnico.findByFechaFinal", query = "SELECT p FROM PqrSolicitudesTecnico p WHERE p.fechaFinal = :fechaFinal"),
    @NamedQuery(name = "PqrSolicitudesTecnico.findByDetalle", query = "SELECT p FROM PqrSolicitudesTecnico p WHERE p.detalle = :detalle"),
    @NamedQuery(name = "PqrSolicitudesTecnico.findByTecnicoUsuario", query = "SELECT p FROM PqrSolicitudesTecnico p WHERE p.tecnicoUsuario = :tecnicousuario"),
    @NamedQuery(name = "PqrSolicitudesTecnico.findByIdSolicitudTecnico", query = "SELECT p FROM PqrSolicitudesTecnico p WHERE p.idSolicitudTecnico = :idSolicitudTecnico")})
public class PqrSolicitudesTecnico implements Serializable {

    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @Column(name = "FECHA_INICIO")
    @Temporal(TemporalType.DATE)
    private Date fechaInicio;
    @Basic(optional = false)
    @Column(name = "FECHA_FINAL")
    @Temporal(TemporalType.DATE)
    private Date fechaFinal;
    @Basic(optional = false)
    @Column(name = "DETALLE")
    private String detalle;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_SOLICITUD_TECNICO")
    private Integer idSolicitudTecnico;
    @ManyToMany(mappedBy = "pqrSolicitudesTecnicoList", fetch = FetchType.LAZY)
    private List<PqrDatosadicionalesUsuarios> pqrDatosadicionalesUsuariosList;
    @JoinColumns({
        @JoinColumn(name = "ID_VERSION_PQR", referencedColumnName = "ID_VERSION_PQR"),
        @JoinColumn(name = "IDPROCESO", referencedColumnName = "IDPROCESO")})
    @ManyToOne(fetch = FetchType.LAZY)
    private PqrVersionPqr idVersionPqr;
    @OneToMany(mappedBy = "idSolicitudTecnico", fetch = FetchType.LAZY)
    private List<PqrDocumento> pqrDocumentoList;
    @Basic(optional = false)
    @Column(name = "TECNICO_USUARIO")
    private String tecnicoUsuario;
    
    public PqrSolicitudesTecnico() {
    }

    public PqrSolicitudesTecnico(Integer idSolicitudTecnico) {
        this.idSolicitudTecnico = idSolicitudTecnico;
    }

    public PqrSolicitudesTecnico(Integer idSolicitudTecnico, Date fechaInicio, Date fechaFinal, String detalle) {
        this.idSolicitudTecnico = idSolicitudTecnico;
        this.fechaInicio = fechaInicio;
        this.fechaFinal = fechaFinal;
        this.detalle = detalle;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFinal() {
        return fechaFinal;
    }

    public void setFechaFinal(Date fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public Integer getIdSolicitudTecnico() {
        return idSolicitudTecnico;
    }

    public void setIdSolicitudTecnico(Integer idSolicitudTecnico) {
        this.idSolicitudTecnico = idSolicitudTecnico;
    }

    public String getTecnicoUsuario() {
        return tecnicoUsuario;
    }

    public void setTecnicoUsuario(String tecnicoUsuario) {
        this.tecnicoUsuario = tecnicoUsuario;
    }

    @XmlTransient
    public List<PqrDatosadicionalesUsuarios> getPqrDatosadicionalesUsuariosList() {
        return pqrDatosadicionalesUsuariosList;
    }

    public void setPqrDatosadicionalesUsuariosList(List<PqrDatosadicionalesUsuarios> pqrDatosadicionalesUsuariosList) {
        this.pqrDatosadicionalesUsuariosList = pqrDatosadicionalesUsuariosList;
    }

    public PqrVersionPqr getIdVersionPqr() {
        return idVersionPqr;
    }

    public void setIdVersionPqr(PqrVersionPqr idVersionPqr) {
        this.idVersionPqr = idVersionPqr;
    }

    @XmlTransient
    public List<PqrDocumento> getPqrDocumentoList() {
        return pqrDocumentoList;
    }

    public void setPqrDocumentoList(List<PqrDocumento> pqrDocumentoList) {
        this.pqrDocumentoList = pqrDocumentoList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idSolicitudTecnico != null ? idSolicitudTecnico.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrSolicitudesTecnico)) {
            return false;
        }
        PqrSolicitudesTecnico other = (PqrSolicitudesTecnico) object;
        if ((this.idSolicitudTecnico == null && other.idSolicitudTecnico != null) || (this.idSolicitudTecnico != null && !this.idSolicitudTecnico.equals(other.idSolicitudTecnico))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrSolicitudesTecnico[ idSolicitudTecnico=" + idSolicitudTecnico + " ]";
    }
}
