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
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "PQR_DATOSADICIONALES_USUARIOS")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrDatosadicionalesUsuarios.findAll", query = "SELECT p FROM PqrDatosadicionalesUsuarios p"),
    @NamedQuery(name = "PqrDatosadicionalesUsuarios.findByCodigoDetausu", query = "SELECT p FROM PqrDatosadicionalesUsuarios p WHERE p.codigoDetausu = :codigoDetausu"),
    @NamedQuery(name = "PqrDatosadicionalesUsuarios.findByDireccionDetausu", query = "SELECT p FROM PqrDatosadicionalesUsuarios p WHERE p.direccionDetausu = :direccionDetausu"),
    @NamedQuery(name = "PqrDatosadicionalesUsuarios.findByTelefonoDetausu", query = "SELECT p FROM PqrDatosadicionalesUsuarios p WHERE p.telefonoDetausu = :telefonoDetausu"),
    @NamedQuery(name = "PqrDatosadicionalesUsuarios.findByCelularDetausu", query = "SELECT p FROM PqrDatosadicionalesUsuarios p WHERE p.celularDetausu = :celularDetausu"),
    @NamedQuery(name = "PqrDatosadicionalesUsuarios.findByEmailDetausu", query = "SELECT p FROM PqrDatosadicionalesUsuarios p WHERE p.emailDetausu = :emailDetausu"),
    @NamedQuery(name = "PqrDatosadicionalesUsuarios.findByEstadoDetausu", query = "SELECT p FROM PqrDatosadicionalesUsuarios p WHERE p.estadoDetausu = :estadoDetausu"),
    @NamedQuery(name = "PqrDatosadicionalesUsuarios.findByVacacionesDetausu", query = "SELECT p FROM PqrDatosadicionalesUsuarios p WHERE p.vacacionesDetausu = :vacacionesDetausu"),
    @NamedQuery(name = "PqrDatosadicionalesUsuarios.findByIncapacidadDetausu", query = "SELECT p FROM PqrDatosadicionalesUsuarios p WHERE p.incapacidadDetausu = :incapacidadDetausu")})
public class PqrDatosadicionalesUsuarios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "CODIGO_DETAUSU")
    private String codigoDetausu;
    @Column(name = "DIRECCION_DETAUSU")
    private String direccionDetausu;
    @Column(name = "TELEFONO_DETAUSU")
    private String telefonoDetausu;
    @Column(name = "CELULAR_DETAUSU")
    private String celularDetausu;
    @Column(name = "EMAIL_DETAUSU")
    private String emailDetausu;
    @Column(name = "ESTADO_DETAUSU")
    private Short estadoDetausu;
    @Column(name = "VACACIONES_DETAUSU")
    private Short vacacionesDetausu;
    @Column(name = "INCAPACIDAD_DETAUSU")
    private Short incapacidadDetausu;
    @JoinTable(name = "PQR_USUARIOSROLES", joinColumns = {
        @JoinColumn(name = "CODIGO_DETAUSU", referencedColumnName = "CODIGO_DETAUSU")}, inverseJoinColumns = {
        @JoinColumn(name = "ID_ROL", referencedColumnName = "ID_ROL")})
    @ManyToMany(fetch = FetchType.LAZY)
    private List<PqrRoles> pqrRolesList;
    @JoinTable(name = "RESPONSABLES_SOLICITUD", joinColumns = {
        @JoinColumn(name = "CODIGO_DETAUSU", referencedColumnName = "CODIGO_DETAUSU")}, inverseJoinColumns = {
        @JoinColumn(name = "ID_SOLICITUD_TECNICO", referencedColumnName = "ID_SOLICITUD_TECNICO")})
    @ManyToMany(fetch = FetchType.LAZY)
    private List<PqrSolicitudesTecnico> pqrSolicitudesTecnicoList;
    @JoinColumn(name = "CODIGO_DETAUSU", referencedColumnName = "CODIGO", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private Usuarios usuarios;
    @JoinColumn(name = "ROL_DETAUSU", referencedColumnName = "ID_ROL")
    @ManyToOne(optional = false)
    private PqrRoles rolDetausu;
    @JoinColumn(name = "GRUPO_TECNICO", referencedColumnName = "ID_GRUPO_TECNICO")
    @ManyToOne
    private PqrGruposTecnicos grupoTecnico;
    @JoinColumn(name = "CANAL_ATENCION", referencedColumnName = "ID_CANAL_ATENCION")
    @ManyToOne
    private PqrCanalAtencion canalAtencion;
    @Column(name = "ES_OPERADOR")
    private String esOperador;

    public PqrDatosadicionalesUsuarios() {
    }

    public PqrDatosadicionalesUsuarios(String codigoDetausu) {
        this.codigoDetausu = codigoDetausu;
    }

    public String getCodigoDetausu() {
        return codigoDetausu;
    }

    public void setCodigoDetausu(String codigoDetausu) {
        this.codigoDetausu = codigoDetausu;
    }

    public String getDireccionDetausu() {
        return direccionDetausu;
    }

    public void setDireccionDetausu(String direccionDetausu) {
        this.direccionDetausu = direccionDetausu;
    }

    public String getTelefonoDetausu() {
        return telefonoDetausu;
    }

    public void setTelefonoDetausu(String telefonoDetausu) {
        this.telefonoDetausu = telefonoDetausu;
    }

    public String getCelularDetausu() {
        return celularDetausu;
    }

    public void setCelularDetausu(String celularDetausu) {
        this.celularDetausu = celularDetausu;
    }

    public String getEmailDetausu() {
        return emailDetausu;
    }

    public void setEmailDetausu(String emailDetausu) {
        this.emailDetausu = emailDetausu;
    }

    public Short getEstadoDetausu() {
        return estadoDetausu;
    }

    public void setEstadoDetausu(Short estadoDetausu) {
        this.estadoDetausu = estadoDetausu;
    }

    public Short getVacacionesDetausu() {
        return vacacionesDetausu;
    }

    public void setVacacionesDetausu(Short vacacionesDetausu) {
        this.vacacionesDetausu = vacacionesDetausu;
    }

    public Short getIncapacidadDetausu() {
        return incapacidadDetausu;
    }

    public void setIncapacidadDetausu(Short incapacidadDetausu) {
        this.incapacidadDetausu = incapacidadDetausu;
    }

    public PqrCanalAtencion getCanalAtencion() {
        return canalAtencion;
    }

    public void setCanalAtencion(PqrCanalAtencion canalAtencion) {
        this.canalAtencion = canalAtencion;
    }

    @XmlTransient
    public List<PqrRoles> getPqrRolesList() {
        return pqrRolesList;
    }

    public void setPqrRolesList(List<PqrRoles> pqrRolesList) {
        this.pqrRolesList = pqrRolesList;
    }

    public Usuarios getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(Usuarios usuarios) {
        this.usuarios = usuarios;
    }

    public PqrRoles getRolDetausu() {
        return rolDetausu;
    }

    public void setRolDetausu(PqrRoles rolDetausu) {
        this.rolDetausu = rolDetausu;
    }

    public PqrGruposTecnicos getGrupoTecnico() {
        return grupoTecnico;
    }

    public void setGrupoTecnico(PqrGruposTecnicos grupoTecnico) {
        this.grupoTecnico = grupoTecnico;
    }

    public String getEsOperador() {
        return esOperador;
    }

    public void setEsOperador(String esOperador) {
        this.esOperador = esOperador;
    }

    @XmlTransient
    public List<PqrSolicitudesTecnico> getPqrSolicitudesTecnicoList() {
        return pqrSolicitudesTecnicoList;
    }

    public void setPqrSolicitudesTecnicoList(List<PqrSolicitudesTecnico> pqrSolicitudesTecnicoList) {
        this.pqrSolicitudesTecnicoList = pqrSolicitudesTecnicoList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (codigoDetausu != null ? codigoDetausu.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrDatosadicionalesUsuarios)) {
            return false;
        }
        PqrDatosadicionalesUsuarios other = (PqrDatosadicionalesUsuarios) object;
        if ((this.codigoDetausu == null && other.codigoDetausu != null) || (this.codigoDetausu != null && !this.codigoDetausu.equals(other.codigoDetausu))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrDatosadicionalesUsuarios[ codigoDetausu=" + codigoDetausu + " ]";
    }
}
