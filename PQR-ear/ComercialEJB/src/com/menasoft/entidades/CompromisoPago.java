/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author Administrador
 */
@Entity
@NamedNativeQuery(name = "CompromisoPago.ponerCompromiso", query = "SELECT CODIGOUSUARIO,FECHACOMPROMISO,MENSAJE FROM COMPROMISO_PAGO(:codigoUsuario,:fechaCompromiso)", resultSetMapping = "mapeoCP")
@SqlResultSetMapping(name = "mapeoCP", entities = {
    @EntityResult(entityClass = CompromisoPago.class, fields = {
        @FieldResult(name = "codigoUsuario",column = "CODIGOUSUARIO"),
        @FieldResult(name = "fechaCompromiso",column = "FECHACOMPROMISO"),
        @FieldResult(name = "mensaje", column = "MENSAJE")
    })
})
public class CompromisoPago implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    private String codigoUsuario;
    @Temporal(TemporalType.DATE)
    private Date fechaCompromiso;
    private String mensaje;

    public String getId() {
        return codigoUsuario;
    }

    public void setId(String id) {
        this.codigoUsuario = id;
    }

    public Date getFechaCompromiso() {
        return fechaCompromiso;
    }

    public void setFechaCompromiso(Date fechaCompromiso) {
        this.fechaCompromiso = fechaCompromiso;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (codigoUsuario != null ? codigoUsuario.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the codigoUsuario fields are not set
        if (!(object instanceof CompromisoPago)) {
            return false;
        }
        CompromisoPago other = (CompromisoPago) object;
        if ((this.codigoUsuario == null && other.codigoUsuario != null) || (this.codigoUsuario != null && !this.codigoUsuario.equals(other.codigoUsuario))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.CompromisoPago[ id=" + codigoUsuario + " ]";
    }
}
