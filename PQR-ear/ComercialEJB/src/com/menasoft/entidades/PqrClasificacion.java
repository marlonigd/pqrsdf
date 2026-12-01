/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "PQR_CLASIFICACION")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrClasificacion.findAll", query = "SELECT p FROM PqrClasificacion p"),
    @NamedQuery(name = "PqrClasificacion.findByIdClase", query = "SELECT p FROM PqrClasificacion p WHERE p.idClase = :idClase"),
    @NamedQuery(name = "PqrClasificacion.findByNombreClase", query = "SELECT p FROM PqrClasificacion p WHERE p.nombreClase = :nombreClase"),
    @NamedQuery(name = "PqrClasificacion.findByDescripcionClase", query = "SELECT p FROM PqrClasificacion p WHERE p.descripcionClase = :descripcionClase")})
public class PqrClasificacion implements Serializable {
    @Size(max = 100)
    @Column(name = "OTROS_SUI")
    private String otrosSui;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idPqrClasificacion")
    private List<PqrMinutas> pqrMinutasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "codigoClase")
    private List<PqrPqr> pqrPqrList;
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 9)
    @Column(name = "ID_CLASE")
    private String idClase;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 60)
    @Column(name = "NOMBRE_CLASE")
    private String nombreClase;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 250)
    @Column(name = "DESCRIPCION_CLASE")
    private String descripcionClase;
    @JoinColumn(name = "ID_TIPO_SBGRP", referencedColumnName = "ID_TIPO_SUBGRUPO")
    @ManyToOne(optional = false)
    private PqrTipoSubgrupo idTipoSbgrp;
    @Size(min = 1, max = 1)
    @Column(name = "ACCION_OPERACION")
    private String accionOperacion;
    @Size(min = 1, max = 2)
    @Column(name = "TIPO_SERVICIO")
    private String tipoServicio;
    @Column(name = "CODIGO_SUI")
    private Integer codigoSui;
  
    public PqrClasificacion() {
    }

    public PqrClasificacion(String idClase) {
        this.idClase = idClase;
    }

    public PqrClasificacion(String idClase, String nombreClase, String descripcionClase) {
        this.idClase = idClase;
        this.nombreClase = nombreClase;
        this.descripcionClase = descripcionClase;
    }

    public String getIdClase() {
        return idClase;
    }

    public void setIdClase(String idClase) {
        this.idClase = idClase;
    }

    public String getNombreClase() {
        return nombreClase;
    }

    public void setNombreClase(String nombreClase) {
        this.nombreClase = nombreClase;
    }

    public String getDescripcionClase() {
        return descripcionClase;
    }

    public void setDescripcionClase(String descripcionClase) {
        this.descripcionClase = descripcionClase;
    }

    public PqrTipoSubgrupo getIdTipoSbgrp() {
        return idTipoSbgrp;
    }

    public void setIdTipoSbgrp(PqrTipoSubgrupo idTipoSbgrp) {
        this.idTipoSbgrp = idTipoSbgrp;
    }

    public String getAccionOperacion() {
        return accionOperacion;
    }

    public void setAccionOperacion(String accionOperacion) {
        this.accionOperacion = accionOperacion;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public Integer getCodigoSui() {
        return codigoSui;
    }

    public void setCodigoSui(Integer codigoSui) {
        this.codigoSui = codigoSui;
    }

    public String getOtrosSui() {
        return otrosSui;
    }

    public void setOtrosSui(String otrosSui) {
        this.otrosSui = otrosSui;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idClase != null ? idClase.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrClasificacion)) {
            return false;
        }
        PqrClasificacion other = (PqrClasificacion) object;
        if ((this.idClase == null && other.idClase != null) || (this.idClase != null && !this.idClase.equals(other.idClase))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrClasificacion[ idClase=" + idClase + " ]";
    }

    @XmlTransient
    public List<PqrPqr> getPqrPqrList() {
        return pqrPqrList;
    }

    public void setPqrPqrList(List<PqrPqr> pqrPqrList) {
        this.pqrPqrList = pqrPqrList;
    }

    @XmlTransient
    public List<PqrMinutas> getPqrMinutasList() {
        return pqrMinutasList;
    }

    public void setPqrMinutasList(List<PqrMinutas> pqrMinutasList) {
        this.pqrMinutasList = pqrMinutasList;
    }

}
