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
@Table(name = "PQR_NIVEL_ALERTA")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrNivelAlerta.findAll", query = "SELECT p FROM PqrNivelAlerta p"),
    @NamedQuery(name = "PqrNivelAlerta.findByIdAlerta", query = "SELECT p FROM PqrNivelAlerta p WHERE p.idAlerta = :idAlerta"),
    @NamedQuery(name = "PqrNivelAlerta.findByNombreAlerta", query = "SELECT p FROM PqrNivelAlerta p WHERE p.nombreAlerta = :nombreAlerta")})
public class PqrNivelAlerta implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_ALERTA")
    private Character idAlerta;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 15)
    @Column(name = "NOMBRE_ALERTA")
    private String nombreAlerta;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "nivelAlerta")
    private List<PqrAlertaPqr> pqrAlertaPqrList;

    public PqrNivelAlerta() {
    }

    public PqrNivelAlerta(Character idAlerta) {
        this.idAlerta = idAlerta;
    }

    public PqrNivelAlerta(Character idAlerta, String nombreAlerta) {
        this.idAlerta = idAlerta;
        this.nombreAlerta = nombreAlerta;
    }

    public Character getIdAlerta() {
        return idAlerta;
    }

    public void setIdAlerta(Character idAlerta) {
        this.idAlerta = idAlerta;
    }

    public String getNombreAlerta() {
        return nombreAlerta;
    }

    public void setNombreAlerta(String nombreAlerta) {
        this.nombreAlerta = nombreAlerta;
    }

    @XmlTransient
    public List<PqrAlertaPqr> getPqrAlertaPqrList() {
        return pqrAlertaPqrList;
    }

    public void setPqrAlertaPqrList(List<PqrAlertaPqr> pqrAlertaPqrList) {
        this.pqrAlertaPqrList = pqrAlertaPqrList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAlerta != null ? idAlerta.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrNivelAlerta)) {
            return false;
        }
        PqrNivelAlerta other = (PqrNivelAlerta) object;
        if ((this.idAlerta == null && other.idAlerta != null) || (this.idAlerta != null && !this.idAlerta.equals(other.idAlerta))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrNivelAlerta[ idAlerta=" + idAlerta + " ]";
    }
    
}
