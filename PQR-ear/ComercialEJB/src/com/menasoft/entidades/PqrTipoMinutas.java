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
@Table(name = "PQR_TIPO_MINUTAS")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrTipoMinutas.findAll", query = "SELECT p FROM PqrTipoMinutas p"),
    @NamedQuery(name = "PqrTipoMinutas.findByIdTipoMinuta", query = "SELECT p FROM PqrTipoMinutas p WHERE p.idTipoMinuta = :idTipoMinuta"),
    @NamedQuery(name = "PqrTipoMinutas.findByNombreTipoMinuta", query = "SELECT p FROM PqrTipoMinutas p WHERE p.nombreTipoMinuta = :nombreTipoMinuta")})
public class PqrTipoMinutas implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_TIPO_MINUTA")
    private Integer idTipoMinuta;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 250)
    @Column(name = "NOMBRE_TIPO_MINUTA")
    private String nombreTipoMinuta;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idTipoMinuta")
    private List<PqrMinutas> pqrMinutasList;

    public PqrTipoMinutas() {
    }

    public PqrTipoMinutas(Integer idTipoMinuta) {
        this.idTipoMinuta = idTipoMinuta;
    }

    public PqrTipoMinutas(Integer idTipoMinuta, String nombreTipoMinuta) {
        this.idTipoMinuta = idTipoMinuta;
        this.nombreTipoMinuta = nombreTipoMinuta;
    }

    public Integer getIdTipoMinuta() {
        return idTipoMinuta;
    }

    public void setIdTipoMinuta(Integer idTipoMinuta) {
        this.idTipoMinuta = idTipoMinuta;
    }

    public String getNombreTipoMinuta() {
        return nombreTipoMinuta;
    }

    public void setNombreTipoMinuta(String nombreTipoMinuta) {
        this.nombreTipoMinuta = nombreTipoMinuta;
    }

    @XmlTransient
    public List<PqrMinutas> getPqrMinutasList() {
        return pqrMinutasList;
    }

    public void setPqrMinutasList(List<PqrMinutas> pqrMinutasList) {
        this.pqrMinutasList = pqrMinutasList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipoMinuta != null ? idTipoMinuta.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrTipoMinutas)) {
            return false;
        }
        PqrTipoMinutas other = (PqrTipoMinutas) object;
        if ((this.idTipoMinuta == null && other.idTipoMinuta != null) || (this.idTipoMinuta != null && !this.idTipoMinuta.equals(other.idTipoMinuta))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrTipoMinutas[ idTipoMinuta=" + idTipoMinuta + " ]";
    }
    
}
