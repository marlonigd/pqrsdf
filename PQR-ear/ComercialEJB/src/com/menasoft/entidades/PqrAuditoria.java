/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "PQR_AUDITORIA")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrAuditoria.findAll", query = "SELECT p FROM PqrAuditoria p"),
    @NamedQuery(name = "PqrAuditoria.findByIdAuditoria", query = "SELECT p FROM PqrAuditoria p WHERE p.idAuditoria = :idAuditoria"),
    @NamedQuery(name = "PqrAuditoria.findByUsuario", query = "SELECT p FROM PqrAuditoria p WHERE p.usuario = :usuario"),
    @NamedQuery(name = "PqrAuditoria.findByFechaHoraEvento", query = "SELECT p FROM PqrAuditoria p WHERE p.fechaHoraEvento = :fechaHoraEvento"),
    @NamedQuery(name = "PqrAuditoria.findByDireccion", query = "SELECT p FROM PqrAuditoria p WHERE p.direccion = :direccion"),
    @NamedQuery(name = "PqrAuditoria.findByNombrePc", query = "SELECT p FROM PqrAuditoria p WHERE p.nombrePc = :nombrePc")})
public class PqrAuditoria implements Serializable {
    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_AUDITORIA")
    private Double idAuditoria;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "USUARIO")
    private String usuario;
    @Basic(optional = false)
    @NotNull
    @Column(name = "FECHA_HORA_EVENTO")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraEvento;
    @Lob
    @Size(max = 2147483647)
    @Column(name = "MENSAJE")
    private String mensaje;
    @Size(max = 15)
    @Column(name = "DIRECCION")
    private String direccion;
    @Size(max = 256)
    @Column(name = "NOMBRE_PC")
    private String nombrePc;

    public PqrAuditoria() {
    }

    public PqrAuditoria(Double idAuditoria) {
        this.idAuditoria = idAuditoria;
    }

    public PqrAuditoria(Double idAuditoria, String usuario, Date fechaHoraEvento) {
        this.idAuditoria = idAuditoria;
        this.usuario = usuario;
        this.fechaHoraEvento = fechaHoraEvento;
    }

    public Double getIdAuditoria() {
        return idAuditoria;
    }

    public void setIdAuditoria(Double idAuditoria) {
        this.idAuditoria = idAuditoria;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public Date getFechaHoraEvento() {
        return fechaHoraEvento;
    }

    public void setFechaHoraEvento(Date fechaHoraEvento) {
        this.fechaHoraEvento = fechaHoraEvento;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombrePc() {
        return nombrePc;
    }

    public void setNombrePc(String nombrePc) {
        this.nombrePc = nombrePc;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAuditoria != null ? idAuditoria.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrAuditoria)) {
            return false;
        }
        PqrAuditoria other = (PqrAuditoria) object;
        if ((this.idAuditoria == null && other.idAuditoria != null) || (this.idAuditoria != null && !this.idAuditoria.equals(other.idAuditoria))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrAuditoria[ idAuditoria=" + idAuditoria + " ]";
    }
    
}
