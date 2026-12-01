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
@Table(name = "PQR_GRUPOS_TECNICOS")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrGruposTecnicos.findAll", query = "SELECT p FROM PqrGruposTecnicos p"),
    @NamedQuery(name = "PqrGruposTecnicos.findByIdGrupoTecnico", query = "SELECT p FROM PqrGruposTecnicos p WHERE p.idGrupoTecnico = :idGrupoTecnico"),
    @NamedQuery(name = "PqrGruposTecnicos.findByNombreGrupoTecnico", query = "SELECT p FROM PqrGruposTecnicos p WHERE p.nombreGrupoTecnico = :nombreGrupoTecnico")})
public class PqrGruposTecnicos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_GRUPO_TECNICO")
    private Integer idGrupoTecnico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "NOMBRE_GRUPO_TECNICO")
    private String nombreGrupoTecnico;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "grupoTecnico")
    private List<PqrDatosadicionalesUsuarios> pqrDatosadicionalesUsuariosList;

    public PqrGruposTecnicos() {
    }

    public PqrGruposTecnicos(Integer idGrupoTecnico) {
        this.idGrupoTecnico = idGrupoTecnico;
    }

    public PqrGruposTecnicos(Integer idGrupoTecnico, String nombreGrupoTecnico) {
        this.idGrupoTecnico = idGrupoTecnico;
        this.nombreGrupoTecnico = nombreGrupoTecnico;
    }

    public Integer getIdGrupoTecnico() {
        return idGrupoTecnico;
    }

    public void setIdGrupoTecnico(Integer idGrupoTecnico) {
        this.idGrupoTecnico = idGrupoTecnico;
    }

    public String getNombreGrupoTecnico() {
        return nombreGrupoTecnico;
    }

    public void setNombreGrupoTecnico(String nombreGrupoTecnico) {
        this.nombreGrupoTecnico = nombreGrupoTecnico;
    }

    @XmlTransient
    public List<PqrDatosadicionalesUsuarios> getPqrDatosadicionalesUsuariosList() {
        return pqrDatosadicionalesUsuariosList;
    }

    public void setPqrDatosadicionalesUsuariosList(List<PqrDatosadicionalesUsuarios> pqrDatosadicionalesUsuariosList) {
        this.pqrDatosadicionalesUsuariosList = pqrDatosadicionalesUsuariosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idGrupoTecnico != null ? idGrupoTecnico.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrGruposTecnicos)) {
            return false;
        }
        PqrGruposTecnicos other = (PqrGruposTecnicos) object;
        if ((this.idGrupoTecnico == null && other.idGrupoTecnico != null) || (this.idGrupoTecnico != null && !this.idGrupoTecnico.equals(other.idGrupoTecnico))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrGruposTecnicos[ idGrupoTecnico=" + idGrupoTecnico + " ]";
    }
    
}
