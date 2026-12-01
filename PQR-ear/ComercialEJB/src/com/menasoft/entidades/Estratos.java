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
 * @author Administrador
 */
@Entity
@Table(name = "ESTRATOS")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Estratos.findAll", query = "SELECT e FROM Estratos e"),
    @NamedQuery(name = "Estratos.findByCodigo", query = "SELECT e FROM Estratos e WHERE e.codigo = :codigo"),
    @NamedQuery(name = "Estratos.findByNombre", query = "SELECT e FROM Estratos e WHERE e.nombre = :nombre"),
    @NamedQuery(name = "Estratos.findByVlrrecibo", query = "SELECT e FROM Estratos e WHERE e.vlrrecibo = :vlrrecibo"),
    @NamedQuery(name = "Estratos.findByFraude", query = "SELECT e FROM Estratos e WHERE e.fraude = :fraude"),
    @NamedQuery(name = "Estratos.findByReconex", query = "SELECT e FROM Estratos e WHERE e.reconex = :reconex"),
    @NamedQuery(name = "Estratos.findByPorrecon", query = "SELECT e FROM Estratos e WHERE e.porrecon = :porrecon"),
    @NamedQuery(name = "Estratos.findByPorfraud", query = "SELECT e FROM Estratos e WHERE e.porfraud = :porfraud"),
    @NamedQuery(name = "Estratos.findByVlr1", query = "SELECT e FROM Estratos e WHERE e.vlr1 = :vlr1"),
    @NamedQuery(name = "Estratos.findByVlr2", query = "SELECT e FROM Estratos e WHERE e.vlr2 = :vlr2"),
    @NamedQuery(name = "Estratos.findByVlr3", query = "SELECT e FROM Estratos e WHERE e.vlr3 = :vlr3"),
    @NamedQuery(name = "Estratos.findByCon1", query = "SELECT e FROM Estratos e WHERE e.con1 = :con1"),
    @NamedQuery(name = "Estratos.findByCon2", query = "SELECT e FROM Estratos e WHERE e.con2 = :con2"),
    @NamedQuery(name = "Estratos.findByCon3", query = "SELECT e FROM Estratos e WHERE e.con3 = :con3"),
    @NamedQuery(name = "Estratos.findByUso", query = "SELECT e FROM Estratos e WHERE e.uso = :uso")})
public class Estratos implements Serializable {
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
    @Column(name = "VLRRECIBO")
    private Integer vlrrecibo;
    @Column(name = "FRAUDE")
    private Integer fraude;
    @Column(name = "RECONEX")
    private Integer reconex;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "PORRECON")
    private Double porrecon;
    @Column(name = "PORFRAUD")
    private Double porfraud;
    @Column(name = "VLR1")
    private Double vlr1;
    @Column(name = "VLR2")
    private Double vlr2;
    @Column(name = "VLR3")
    private Double vlr3;
    @Column(name = "CON1")
    private Integer con1;
    @Column(name = "CON2")
    private Integer con2;
    @Column(name = "CON3")
    private Integer con3;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "USO")
    private String uso;

    public Estratos() {
    }

    public Estratos(String codigo) {
        this.codigo = codigo;
    }

    public Estratos(String codigo, String nombre, String uso) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.uso = uso;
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

    public Integer getVlrrecibo() {
        return vlrrecibo;
    }

    public void setVlrrecibo(Integer vlrrecibo) {
        this.vlrrecibo = vlrrecibo;
    }

    public Integer getFraude() {
        return fraude;
    }

    public void setFraude(Integer fraude) {
        this.fraude = fraude;
    }

    public Integer getReconex() {
        return reconex;
    }

    public void setReconex(Integer reconex) {
        this.reconex = reconex;
    }

    public Double getPorrecon() {
        return porrecon;
    }

    public void setPorrecon(Double porrecon) {
        this.porrecon = porrecon;
    }

    public Double getPorfraud() {
        return porfraud;
    }

    public void setPorfraud(Double porfraud) {
        this.porfraud = porfraud;
    }

    public Double getVlr1() {
        return vlr1;
    }

    public void setVlr1(Double vlr1) {
        this.vlr1 = vlr1;
    }

    public Double getVlr2() {
        return vlr2;
    }

    public void setVlr2(Double vlr2) {
        this.vlr2 = vlr2;
    }

    public Double getVlr3() {
        return vlr3;
    }

    public void setVlr3(Double vlr3) {
        this.vlr3 = vlr3;
    }

    public Integer getCon1() {
        return con1;
    }

    public void setCon1(Integer con1) {
        this.con1 = con1;
    }

    public Integer getCon2() {
        return con2;
    }

    public void setCon2(Integer con2) {
        this.con2 = con2;
    }

    public Integer getCon3() {
        return con3;
    }

    public void setCon3(Integer con3) {
        this.con3 = con3;
    }

    public String getUso() {
        return uso;
    }

    public void setUso(String uso) {
        this.uso = uso;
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
        if (!(object instanceof Estratos)) {
            return false;
        }
        Estratos other = (Estratos) object;
        if ((this.codigo == null && other.codigo != null) || (this.codigo != null && !this.codigo.equals(other.codigo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.Estratos[ codigo=" + codigo + " ]";
    }
    
}
