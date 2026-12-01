/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "PQR_FESTIVOS")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrFestivos.findAll", query = "SELECT p FROM PqrFestivos p"),
    @NamedQuery(name = "PqrFestivos.findByIdFestivo", query = "SELECT p FROM PqrFestivos p WHERE p.idFestivo = :idFestivo"),
    @NamedQuery(name = "PqrFestivos.findByFechaFestivo", query = "SELECT p FROM PqrFestivos p WHERE p.fechaFestivo = :fechaFestivo")})
public class PqrFestivos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_FESTIVO")
    private Integer idFestivo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "FECHA_FESTIVO")
    @Temporal(TemporalType.DATE)
    private Date fechaFestivo;

    public PqrFestivos() {
    }

    public PqrFestivos(Integer idFestivo) {
        this.idFestivo = idFestivo;
    }

    public PqrFestivos(Integer idFestivo, Date fechaFestivo) {
        this.idFestivo = idFestivo;
        this.fechaFestivo = fechaFestivo;
    }

    public Integer getIdFestivo() {
        return idFestivo;
    }

    public void setIdFestivo(Integer idFestivo) {
        this.idFestivo = idFestivo;
    }

    public Date getFechaFestivo() {
        return fechaFestivo;
    }

    public void setFechaFestivo(Date fechaFestivo) {
        this.fechaFestivo = fechaFestivo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idFestivo != null ? idFestivo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrFestivos)) {
            return false;
        }
        PqrFestivos other = (PqrFestivos) object;
        if ((this.idFestivo == null && other.idFestivo != null) || (this.idFestivo != null && !this.idFestivo.equals(other.idFestivo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrFestivos[ idFestivo=" + idFestivo + " ]";
    }
    
}
