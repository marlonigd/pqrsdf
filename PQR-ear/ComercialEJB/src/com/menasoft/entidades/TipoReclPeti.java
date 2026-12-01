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
import javax.persistence.Lob;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "TIPO_RECL_PETI")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TipoReclPeti.findAll", query = "SELECT t FROM TipoReclPeti t"),
    @NamedQuery(name = "TipoReclPeti.findByCodigo", query = "SELECT t FROM TipoReclPeti t WHERE t.codigo = :codigo"),
    @NamedQuery(name = "TipoReclPeti.findByCausal", query = "SELECT t FROM TipoReclPeti t WHERE t.causal = :causal"),
    @NamedQuery(name = "TipoReclPeti.findByServicio", query = "SELECT t FROM TipoReclPeti t WHERE t.servicio = :servicio"),
    @NamedQuery(name = "TipoReclPeti.findByTipoTramite", query = "SELECT t FROM TipoReclPeti t WHERE t.tipoTramite = :tipoTramite")})
public class TipoReclPeti implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "CODIGO")
    private Short codigo;
    @Column(name = "CAUSAL")
    private String causal;
    @Basic(optional = false)
    @Column(name = "SERVICIO")
    private int servicio;
    @Lob
    @Column(name = "DEFINICION")
    private String definicion;
    @Basic(optional = false)
    @Column(name = "TIPO_TRAMITE")
    private int tipoTramite;

    public TipoReclPeti() {
    }

    public TipoReclPeti(Short codigo) {
        this.codigo = codigo;
    }

    public TipoReclPeti(Short codigo, int servicio, int tipoTramite) {
        this.codigo = codigo;
        this.servicio = servicio;
        this.tipoTramite = tipoTramite;
    }

    public Short getCodigo() {
        return codigo;
    }

    public void setCodigo(Short codigo) {
        this.codigo = codigo;
    }

    public String getCausal() {
        return causal;
    }

    public void setCausal(String causal) {
        this.causal = causal;
    }

    public int getServicio() {
        return servicio;
    }

    public void setServicio(int servicio) {
        this.servicio = servicio;
    }

    public String getDefinicion() {
        return definicion;
    }

    public void setDefinicion(String definicion) {
        this.definicion = definicion;
    }

    public int getTipoTramite() {
        return tipoTramite;
    }

    public void setTipoTramite(int tipoTramite) {
        this.tipoTramite = tipoTramite;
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
        if (!(object instanceof TipoReclPeti)) {
            return false;
        }
        TipoReclPeti other = (TipoReclPeti) object;
        if ((this.codigo == null && other.codigo != null) || (this.codigo != null && !this.codigo.equals(other.codigo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.TipoReclPeti[ codigo=" + codigo + " ]";
    }
    
}
