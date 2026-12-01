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
@Table(name = "PQR_TIPO_SUBGRUPO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrTipoSubgrupo.findAll", query = "SELECT p FROM PqrTipoSubgrupo p"),
    @NamedQuery(name = "PqrTipoSubgrupo.findByIdTipoSubgrupo", query = "SELECT p FROM PqrTipoSubgrupo p WHERE p.idTipoSubgrupo = :idTipoSubgrupo"),
    @NamedQuery(name = "PqrTipoSubgrupo.findByNombreTipoSbgrp", query = "SELECT p FROM PqrTipoSubgrupo p WHERE p.nombreTipoSbgrp = :nombreTipoSbgrp")})
public class PqrTipoSubgrupo implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "ID_TIPO_SUBGRUPO")
    private String idTipoSubgrupo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "NOMBRE_TIPO_SBGRP")
    private String nombreTipoSbgrp;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idTipoSbgrp")
    private List<PqrClasificacion> pqrClasificacionList;
    @JoinColumn(name = "ID_SUBGRUPO", referencedColumnName = "ID_SUBGRUPO")
    @ManyToOne(optional = false)
    private PqrSubgrupo idSubgrupo;

    public PqrTipoSubgrupo() {
    }

    public PqrTipoSubgrupo(String idTipoSubgrupo) {
        this.idTipoSubgrupo = idTipoSubgrupo;
    }

    public PqrTipoSubgrupo(String idTipoSubgrupo, String nombreTipoSbgrp) {
        this.idTipoSubgrupo = idTipoSubgrupo;
        this.nombreTipoSbgrp = nombreTipoSbgrp;
    }

    public String getIdTipoSubgrupo() {
        return idTipoSubgrupo;
    }

    public void setIdTipoSubgrupo(String idTipoSubgrupo) {
        this.idTipoSubgrupo = idTipoSubgrupo;
    }

    public String getNombreTipoSbgrp() {
        return nombreTipoSbgrp;
    }

    public void setNombreTipoSbgrp(String nombreTipoSbgrp) {
        this.nombreTipoSbgrp = nombreTipoSbgrp;
    }

    @XmlTransient
    public List<PqrClasificacion> getPqrClasificacionList() {
        return pqrClasificacionList;
    }

    public void setPqrClasificacionList(List<PqrClasificacion> pqrClasificacionList) {
        this.pqrClasificacionList = pqrClasificacionList;
    }

    public PqrSubgrupo getIdSubgrupo() {
        return idSubgrupo;
    }

    public void setIdSubgrupo(PqrSubgrupo idSubgrupo) {
        this.idSubgrupo = idSubgrupo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipoSubgrupo != null ? idTipoSubgrupo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrTipoSubgrupo)) {
            return false;
        }
        PqrTipoSubgrupo other = (PqrTipoSubgrupo) object;
        if ((this.idTipoSubgrupo == null && other.idTipoSubgrupo != null) || (this.idTipoSubgrupo != null && !this.idTipoSubgrupo.equals(other.idTipoSubgrupo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrTipoSubgrupo[ idTipoSubgrupo=" + idTipoSubgrupo + " ]";
    }
    
}
