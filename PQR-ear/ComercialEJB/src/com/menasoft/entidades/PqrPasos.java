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
import javax.persistence.JoinColumns;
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
@Table(name = "PQR_PASOS")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrPasos.findAll", query = "SELECT p FROM PqrPasos p"),
    @NamedQuery(name = "PqrPasos.findByIdPasos", query = "SELECT p FROM PqrPasos p WHERE p.idPasos = :idPasos"),
    @NamedQuery(name = "PqrPasos.findByIdEstado", query = "SELECT p FROM PqrPasos p WHERE p.idEstado = :idEstado"),
    @NamedQuery(name = "PqrPasos.findBySiguientePasos", query = "SELECT p FROM PqrPasos p WHERE p.siguientePasos = :siguientePasos")})
public class PqrPasos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_PASOS")
    private Integer idPasos;
    @Size(max = 2)
    @Column(name = "ID_ESTADO")
    private String idEstado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "SIGUIENTE_PASOS")
    private int siguientePasos;
    @JoinColumns({
        @JoinColumn(name = "ID_VERSION_PQR", referencedColumnName = "ID_VERSION_PQR"),
        @JoinColumn(name = "IDPROCESO", referencedColumnName = "IDPROCESO")})
    @ManyToOne(optional = false)
    private PqrVersionPqr pqrVersionPqr;
    @JoinColumn(name = "ID_TIPO", referencedColumnName = "ID_TIPO")
    @ManyToOne
    private PqrTipo idTipo;
    @JoinColumn(name = "ACTUAL_PASOS", referencedColumnName = "ID_PASO")
    @ManyToOne(optional = false)
    private PqrSecuenciaPasos actualPasos;

    public PqrPasos() {
    }

    public PqrPasos(Integer idPasos) {
        this.idPasos = idPasos;
    }

    public PqrPasos(Integer idPasos, int siguientePasos) {
        this.idPasos = idPasos;
        this.siguientePasos = siguientePasos;
    }

    public Integer getIdPasos() {
        return idPasos;
    }

    public void setIdPasos(Integer idPasos) {
        this.idPasos = idPasos;
    }

    public String getIdEstado() {
        return idEstado;
    }

    public void setIdEstado(String idEstado) {
        this.idEstado = idEstado;
    }

    public int getSiguientePasos() {
        return siguientePasos;
    }

    public void setSiguientePasos(int siguientePasos) {
        this.siguientePasos = siguientePasos;
    }

    public PqrVersionPqr getPqrVersionPqr() {
        return pqrVersionPqr;
    }

    public void setPqrVersionPqr(PqrVersionPqr pqrVersionPqr) {
        this.pqrVersionPqr = pqrVersionPqr;
    }

    public PqrTipo getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(PqrTipo idTipo) {
        this.idTipo = idTipo;
    }

    public PqrSecuenciaPasos getActualPasos() {
        return actualPasos;
    }

    public void setActualPasos(PqrSecuenciaPasos actualPasos) {
        this.actualPasos = actualPasos;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPasos != null ? idPasos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrPasos)) {
            return false;
        }
        PqrPasos other = (PqrPasos) object;
        if ((this.idPasos == null && other.idPasos != null) || (this.idPasos != null && !this.idPasos.equals(other.idPasos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrPasos[ idPasos=" + idPasos + " ]";
    }
    
}
