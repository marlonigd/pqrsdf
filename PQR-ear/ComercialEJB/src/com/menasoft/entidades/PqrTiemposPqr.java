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
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "PQR_TIEMPOS_PQR")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrTiemposPqr.findAll", query = "SELECT p FROM PqrTiemposPqr p"),
    @NamedQuery(name = "PqrTiemposPqr.findByIdTiemposPqr", query = "SELECT p FROM PqrTiemposPqr p WHERE p.idTiemposPqr = :idTiemposPqr"),
    @NamedQuery(name = "PqrTiemposPqr.findByDuracionDias", query = "SELECT p FROM PqrTiemposPqr p WHERE p.duracionDias = :duracionDias")})
public class PqrTiemposPqr implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_TIEMPOS_PQR")
    private Integer idTiemposPqr;
    @Basic(optional = false)
    @NotNull
    @Column(name = "DURACION_DIAS")
    private int duracionDias;
    @JoinColumn(name = "ID_GRUPO", referencedColumnName = "ID_GRUPO")
    @ManyToOne(optional = false)
    private PqrGrupo idGrupo;

    public PqrTiemposPqr() {
    }

    public PqrTiemposPqr(Integer idTiemposPqr) {
        this.idTiemposPqr = idTiemposPqr;
    }

    public PqrTiemposPqr(Integer idTiemposPqr, int duracionDias) {
        this.idTiemposPqr = idTiemposPqr;
        this.duracionDias = duracionDias;
    }

    public Integer getIdTiemposPqr() {
        return idTiemposPqr;
    }

    public void setIdTiemposPqr(Integer idTiemposPqr) {
        this.idTiemposPqr = idTiemposPqr;
    }

    public int getDuracionDias() {
        return duracionDias;
    }

    public void setDuracionDias(int duracionDias) {
        this.duracionDias = duracionDias;
    }

    public PqrGrupo getIdGrupo() {
        return idGrupo;
    }

    public void setIdGrupo(PqrGrupo idGrupo) {
        this.idGrupo = idGrupo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTiemposPqr != null ? idTiemposPqr.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrTiemposPqr)) {
            return false;
        }
        PqrTiemposPqr other = (PqrTiemposPqr) object;
        if ((this.idTiemposPqr == null && other.idTiemposPqr != null) || (this.idTiemposPqr != null && !this.idTiemposPqr.equals(other.idTiemposPqr))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrTiemposPqr[ idTiemposPqr=" + idTiemposPqr + " ]";
    }
    
}
