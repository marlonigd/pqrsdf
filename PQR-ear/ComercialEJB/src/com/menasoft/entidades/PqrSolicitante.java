/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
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
@Table(name = "PQR_SOLICITANTE")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrSolicitante.findAll", query = "SELECT p FROM PqrSolicitante p"),
    @NamedQuery(name = "PqrSolicitante.findByIdSolicitante", query = "SELECT p FROM PqrSolicitante p WHERE p.idSolicitante = :idSolicitante"),
    @NamedQuery(name = "PqrSolicitante.findByNombresSolicitante", query = "SELECT p FROM PqrSolicitante p WHERE p.nombresSolicitante = :nombresSolicitante"),
    @NamedQuery(name = "PqrSolicitante.findByApellidosSolicitante", query = "SELECT p FROM PqrSolicitante p WHERE p.apellidosSolicitante = :apellidosSolicitante"),
    @NamedQuery(name = "PqrSolicitante.findByDireccionSolicitante", query = "SELECT p FROM PqrSolicitante p WHERE p.direccionSolicitante = :direccionSolicitante"),
    @NamedQuery(name = "PqrSolicitante.findByTelefonoSolicitante", query = "SELECT p FROM PqrSolicitante p WHERE p.telefonoSolicitante = :telefonoSolicitante"),
    @NamedQuery(name = "PqrSolicitante.findByCelularSolictante", query = "SELECT p FROM PqrSolicitante p WHERE p.celularSolictante = :celularSolictante"),
    @NamedQuery(name = "PqrSolicitante.findByCedula", query = "SELECT p FROM PqrSolicitante p WHERE p.cedula = :cedula")})
public class PqrSolicitante implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_SOLICITANTE")
    private Integer idSolicitante;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "NOMBRES_SOLICITANTE")
    private String nombresSolicitante;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "APELLIDOS_SOLICITANTE")
    private String apellidosSolicitante;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 150)
    @Column(name = "DIRECCION_SOLICITANTE")
    private String direccionSolicitante;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "TELEFONO_SOLICITANTE")
    private String telefonoSolicitante;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "CELULAR_SOLICTANTE")
    private String celularSolictante;
    @Basic(optional = false)
    @NotNull
    @Column(name = "CEDULA")
    private int cedula;
    @Basic(optional = true)
    @Size(min = 1, max = 250)
    @Column(name = "EMAIL_SOLICITANTE")
    private String emailSolicitante;
    @OneToMany(mappedBy = "idSolicitante")
    private List<PqrPqr> pqrPqrList;

    public PqrSolicitante() {
    }

    public PqrSolicitante(Integer idSolicitante) {
        this.idSolicitante = idSolicitante;
    }

    public PqrSolicitante(Integer idSolicitante, String nombresSolicitante, String apellidosSolicitante, String direccionSolicitante, String telefonoSolicitante, String celularSolictante, int cedula) {
        this.idSolicitante = idSolicitante;
        this.nombresSolicitante = nombresSolicitante;
        this.apellidosSolicitante = apellidosSolicitante;
        this.direccionSolicitante = direccionSolicitante;
        this.telefonoSolicitante = telefonoSolicitante;
        this.celularSolictante = celularSolictante;
        this.cedula = cedula;
    }

    public Integer getIdSolicitante() {
        return idSolicitante;
    }

    public void setIdSolicitante(Integer idSolicitante) {
        this.idSolicitante = idSolicitante;
    }

    public String getNombresSolicitante() {
        return nombresSolicitante;
    }

    public void setNombresSolicitante(String nombresSolicitante) {
        this.nombresSolicitante = nombresSolicitante;
    }

    public String getApellidosSolicitante() {
        return apellidosSolicitante;
    }

    public void setApellidosSolicitante(String apellidosSolicitante) {
        this.apellidosSolicitante = apellidosSolicitante;
    }

    public String getDireccionSolicitante() {
        return direccionSolicitante;
    }

    public void setDireccionSolicitante(String direccionSolicitante) {
        this.direccionSolicitante = direccionSolicitante;
    }

    public String getTelefonoSolicitante() {
        return telefonoSolicitante;
    }

    public void setTelefonoSolicitante(String telefonoSolicitante) {
        this.telefonoSolicitante = telefonoSolicitante;
    }

    public String getCelularSolictante() {
        return celularSolictante;
    }

    public void setCelularSolictante(String celularSolictante) {
        this.celularSolictante = celularSolictante;
    }

    public int getCedula() {
        return cedula;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }

    public String getEmailSolicitante() {
        return emailSolicitante;
    }

    public void setEmailSolicitante(String emailSolicitante) {
        this.emailSolicitante = emailSolicitante;
    }
    
    

    @XmlTransient
    public List<PqrPqr> getPqrPqrList() {
        return pqrPqrList;
    }

    public void setPqrPqrList(List<PqrPqr> pqrPqrList) {
        this.pqrPqrList = pqrPqrList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idSolicitante != null ? idSolicitante.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrSolicitante)) {
            return false;
        }
        PqrSolicitante other = (PqrSolicitante) object;
        if ((this.idSolicitante == null && other.idSolicitante != null) || (this.idSolicitante != null && !this.idSolicitante.equals(other.idSolicitante))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrSolicitante[ idSolicitante=" + idSolicitante + " ]";
    }
    
}
