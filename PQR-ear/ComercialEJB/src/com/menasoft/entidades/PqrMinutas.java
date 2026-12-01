/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "PQR_MINUTAS")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrMinutas.findAll", query = "SELECT p FROM PqrMinutas p"),
    @NamedQuery(name = "PqrMinutas.findByIdMinuta", query = "SELECT p FROM PqrMinutas p WHERE p.idMinuta = :idMinuta")})
public class PqrMinutas implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_MINUTA")
    private Integer idMinuta;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 2147483647)
    @Column(name = "CUERPO_MINUTA")
    private String cuerpoMinuta;
    @Lob
    @Size(max = 2147483647)
    @Column(name = "OBSERVACION_MINUTA")
    private String observacionMinuta;
    @JoinColumn(name = "ID_TIPO_MINUTA", referencedColumnName = "ID_TIPO_MINUTA")
    @ManyToOne(optional = false)
    private PqrTipoMinutas idTipoMinuta;
    @JoinColumn(name = "ID_PQR_CLASIFICACION", referencedColumnName = "ID_CLASE")
    @ManyToOne(optional = false)
    private PqrClasificacion idPqrClasificacion;

    public PqrMinutas() {
    }

    public PqrMinutas(Integer idMinuta) {
        this.idMinuta = idMinuta;
    }

    public PqrMinutas(Integer idMinuta, String cuerpoMinuta) {
        this.idMinuta = idMinuta;
        this.cuerpoMinuta = cuerpoMinuta;
    }

    public Integer getIdMinuta() {
        return idMinuta;
    }

    public void setIdMinuta(Integer idMinuta) {
        this.idMinuta = idMinuta;
    }

    public String getCuerpoMinuta() {
        return cuerpoMinuta;
    }

    public void setCuerpoMinuta(String cuerpoMinuta) {
        this.cuerpoMinuta = cuerpoMinuta;
    }

    public String getObservacionMinuta() {
        return observacionMinuta;
    }

    public void setObservacionMinuta(String observacionMinuta) {
        this.observacionMinuta = observacionMinuta;
    }

    public PqrTipoMinutas getIdTipoMinuta() {
        return idTipoMinuta;
    }

    public void setIdTipoMinuta(PqrTipoMinutas idTipoMinuta) {
        this.idTipoMinuta = idTipoMinuta;
    }

    public PqrClasificacion getIdPqrClasificacion() {
        return idPqrClasificacion;
    }

    public void setIdPqrClasificacion(PqrClasificacion idPqrClasificacion) {
        this.idPqrClasificacion = idPqrClasificacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idMinuta != null ? idMinuta.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrMinutas)) {
            return false;
        }
        PqrMinutas other = (PqrMinutas) object;
        if ((this.idMinuta == null && other.idMinuta != null) || (this.idMinuta != null && !this.idMinuta.equals(other.idMinuta))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrMinutas[ idMinuta=" + idMinuta + " ]";
    }
    
}
