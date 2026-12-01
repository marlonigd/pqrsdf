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
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "TIPOSER")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Tiposer.findAll", query = "SELECT t FROM Tiposer t"),
    @NamedQuery(name = "Tiposer.findByCodigo", query = "SELECT t FROM Tiposer t WHERE t.codigo = :codigo"),
    @NamedQuery(name = "Tiposer.findByDescripcion", query = "SELECT t FROM Tiposer t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "Tiposer.findByCodigosui", query = "SELECT t FROM Tiposer t WHERE t.codigosui = :codigosui")})
public class Tiposer implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "CODIGO")
    private String codigo;
    @Basic(optional = false)
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Column(name = "CODIGOSUI")
    private Short codigosui;

    public Tiposer() {
    }

    public Tiposer(String codigo) {
        this.codigo = codigo;
    }

    public Tiposer(String codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Short getCodigosui() {
        return codigosui;
    }

    public void setCodigosui(Short codigosui) {
        this.codigosui = codigosui;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (codigo != null ? codigo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Tiposer)) {
            return false;
        }
        Tiposer other = (Tiposer) object;
        if ((this.codigo == null && other.codigo != null) || (this.codigo != null && !this.codigo.equals(other.codigo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.Tiposer[ codigo=" + codigo + " ]";
    }
    
}
