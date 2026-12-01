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
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "PQR_ALERTA_PQR")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrAlertaPqr.findAll", query = "SELECT p FROM PqrAlertaPqr p"),
    @NamedQuery(name = "PqrAlertaPqr.findByIdproceso", query = "SELECT p FROM PqrAlertaPqr p WHERE p.idproceso = :idproceso")})
public class PqrAlertaPqr implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "IDPROCESO")
    private String idproceso;
    @JoinColumn(name = "IDPROCESO", referencedColumnName = "IDPROCESO", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private PqrPqr pqrPqr;
    @JoinColumn(name = "NIVEL_ALERTA", referencedColumnName = "ID_ALERTA")
    @ManyToOne(optional = false)
    private PqrNivelAlerta nivelAlerta;
    @Basic(optional = false)
    @Column(name = "DIAS_FALTANTES")
    private Integer diasFaltantes;

    public PqrAlertaPqr() {
    }

    public PqrAlertaPqr(String idproceso) {
        this.idproceso = idproceso;
    }

    public String getIdproceso() {
        return idproceso;
    }

    public void setIdproceso(String idproceso) {
        this.idproceso = idproceso;
    }

    public PqrPqr getPqrPqr() {
        return pqrPqr;
    }

    public void setPqrPqr(PqrPqr pqrPqr) {
        this.pqrPqr = pqrPqr;
    }

    public PqrNivelAlerta getNivelAlerta() {
        return nivelAlerta;
    }

    public void setNivelAlerta(PqrNivelAlerta nivelAlerta) {
        this.nivelAlerta = nivelAlerta;
    }

    public Integer getDiasFaltantes() {
        return diasFaltantes;
    }

    public void setDiasFaltantes(Integer diasFaltantes) {
        this.diasFaltantes = diasFaltantes;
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
        if (!(object instanceof PqrAlertaPqr)) {
            return false;
        }
        PqrAlertaPqr other = (PqrAlertaPqr) object;
        if ((this.idproceso == null && other.idproceso != null) || (this.idproceso != null && !this.idproceso.equals(other.idproceso))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrAlertaPqr[ idproceso=" + idproceso + " ]";
    }
    
}
