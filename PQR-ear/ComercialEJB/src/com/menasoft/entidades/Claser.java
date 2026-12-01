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
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "CLASER")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Claser.findAll", query = "SELECT c FROM Claser c"),
    @NamedQuery(name = "Claser.findByCodigo", query = "SELECT c FROM Claser c WHERE c.codigo = :codigo"),
    @NamedQuery(name = "Claser.findByNombre", query = "SELECT c FROM Claser c WHERE c.nombre = :nombre"),
    @NamedQuery(name = "Claser.findByTasaInteres", query = "SELECT c FROM Claser c WHERE c.tasaInteres = :tasaInteres")})
public class Claser implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "CODIGO")
    private String codigo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 25)
    @Column(name = "NOMBRE")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Column(name = "TASA_INTERES")
    private double tasaInteres;

    public Claser() {
    }

    public Claser(String codigo) {
        this.codigo = codigo;
    }

    public Claser(String codigo, String nombre, double tasaInteres) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.tasaInteres = tasaInteres;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getTasaInteres() {
        return tasaInteres;
    }

    public void setTasaInteres(double tasaInteres) {
        this.tasaInteres = tasaInteres;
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
        if (!(object instanceof Claser)) {
            return false;
        }
        Claser other = (Claser) object;
        if ((this.codigo == null && other.codigo != null) || (this.codigo != null && !this.codigo.equals(other.codigo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.Claser[ codigo=" + codigo + " ]";
    }
    
}
