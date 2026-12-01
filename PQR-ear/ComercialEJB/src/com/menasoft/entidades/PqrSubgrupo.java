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
@Table(name = "PQR_SUBGRUPO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrSubgrupo.findAll", query = "SELECT p FROM PqrSubgrupo p"),
    @NamedQuery(name = "PqrSubgrupo.findByIdSubgrupo", query = "SELECT p FROM PqrSubgrupo p WHERE p.idSubgrupo = :idSubgrupo"),
    @NamedQuery(name = "PqrSubgrupo.findByNombreSubgrupo", query = "SELECT p FROM PqrSubgrupo p WHERE p.nombreSubgrupo = :nombreSubgrupo"),
    @NamedQuery(name = "PqrSubgrupo.findByDescripcionSubgrupo", query = "SELECT p FROM PqrSubgrupo p WHERE p.descripcionSubgrupo = :descripcionSubgrupo")})
public class PqrSubgrupo implements Serializable {
    @OneToMany(mappedBy = "idSubgrupo")
    private List<PqrPqr> pqrPqrList;
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 18)
    @Column(name = "ID_SUBGRUPO")
    private String idSubgrupo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "NOMBRE_SUBGRUPO")
    private String nombreSubgrupo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 250)
    @Column(name = "DESCRIPCION_SUBGRUPO")
    private String descripcionSubgrupo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idSubgrupo")
    private List<PqrTipoSubgrupo> pqrTipoSubgrupoList;
    @JoinColumn(name = "ID_GRUPO", referencedColumnName = "ID_GRUPO")
    @ManyToOne
    private PqrGrupo idGrupo;

    public PqrSubgrupo() {
    }

    public PqrSubgrupo(String idSubgrupo) {
        this.idSubgrupo = idSubgrupo;
    }

    public PqrSubgrupo(String idSubgrupo, String nombreSubgrupo, String descripcionSubgrupo) {
        this.idSubgrupo = idSubgrupo;
        this.nombreSubgrupo = nombreSubgrupo;
        this.descripcionSubgrupo = descripcionSubgrupo;
    }

    public String getIdSubgrupo() {
        return idSubgrupo;
    }

    public void setIdSubgrupo(String idSubgrupo) {
        this.idSubgrupo = idSubgrupo;
    }

    public String getNombreSubgrupo() {
        return nombreSubgrupo;
    }

    public void setNombreSubgrupo(String nombreSubgrupo) {
        this.nombreSubgrupo = nombreSubgrupo;
    }

    public String getDescripcionSubgrupo() {
        return descripcionSubgrupo;
    }

    public void setDescripcionSubgrupo(String descripcionSubgrupo) {
        this.descripcionSubgrupo = descripcionSubgrupo;
    }

    @XmlTransient
    public List<PqrTipoSubgrupo> getPqrTipoSubgrupoList() {
        return pqrTipoSubgrupoList;
    }

    public void setPqrTipoSubgrupoList(List<PqrTipoSubgrupo> pqrTipoSubgrupoList) {
        this.pqrTipoSubgrupoList = pqrTipoSubgrupoList;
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
        hash += (idSubgrupo != null ? idSubgrupo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrSubgrupo)) {
            return false;
        }
        PqrSubgrupo other = (PqrSubgrupo) object;
        if ((this.idSubgrupo == null && other.idSubgrupo != null) || (this.idSubgrupo != null && !this.idSubgrupo.equals(other.idSubgrupo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrSubgrupo[ idSubgrupo=" + idSubgrupo + " ]";
    }

    @XmlTransient
    public List<PqrPqr> getPqrPqrList() {
        return pqrPqrList;
    }

    public void setPqrPqrList(List<PqrPqr> pqrPqrList) {
        this.pqrPqrList = pqrPqrList;
    }
    
}
