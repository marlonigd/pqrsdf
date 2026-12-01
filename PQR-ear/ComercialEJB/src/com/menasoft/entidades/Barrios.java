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
@Table(name = "BARRIOS")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Barrios.findAll", query = "SELECT b FROM Barrios b"),
    @NamedQuery(name = "Barrios.findByBarrio", query = "SELECT b FROM Barrios b WHERE b.barrio = :barrio"),
    @NamedQuery(name = "Barrios.findByNombre", query = "SELECT b FROM Barrios b WHERE b.nombre = :nombre"),
    @NamedQuery(name = "Barrios.findByPromedio", query = "SELECT b FROM Barrios b WHERE b.promedio = :promedio"),
    @NamedQuery(name = "Barrios.findBySector", query = "SELECT b FROM Barrios b WHERE b.sector = :sector"),
    @NamedQuery(name = "Barrios.findByRutaInicial", query = "SELECT b FROM Barrios b WHERE b.rutaInicial = :rutaInicial"),
    @NamedQuery(name = "Barrios.findByRutaFinal", query = "SELECT b FROM Barrios b WHERE b.rutaFinal = :rutaFinal"),
    @NamedQuery(name = "Barrios.findByComuna", query = "SELECT b FROM Barrios b WHERE b.comuna = :comuna")})
public class Barrios implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 6)
    @Column(name = "BARRIO")
    private String barrio;
    @Size(max = 35)
    @Column(name = "NOMBRE")
    private String nombre;
    @Column(name = "PROMEDIO")
    private Integer promedio;
    @Size(max = 2)
    @Column(name = "SECTOR")
    private String sector;
    @Size(max = 20)
    @Column(name = "RUTA_INICIAL")
    private String rutaInicial;
    @Size(max = 20)
    @Column(name = "RUTA_FINAL")
    private String rutaFinal;
    @Column(name = "COMUNA")
    private Integer comuna;

    public Barrios() {
    }

    public Barrios(String barrio) {
        this.barrio = barrio;
    }

    public String getBarrio() {
        return barrio;
    }

    public void setBarrio(String barrio) {
        this.barrio = barrio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getPromedio() {
        return promedio;
    }

    public void setPromedio(Integer promedio) {
        this.promedio = promedio;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getRutaInicial() {
        return rutaInicial;
    }

    public void setRutaInicial(String rutaInicial) {
        this.rutaInicial = rutaInicial;
    }

    public String getRutaFinal() {
        return rutaFinal;
    }

    public void setRutaFinal(String rutaFinal) {
        this.rutaFinal = rutaFinal;
    }

    public Integer getComuna() {
        return comuna;
    }

    public void setComuna(Integer comuna) {
        this.comuna = comuna;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (barrio != null ? barrio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Barrios)) {
            return false;
        }
        Barrios other = (Barrios) object;
        if ((this.barrio == null && other.barrio != null) || (this.barrio != null && !this.barrio.equals(other.barrio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.Barrios[ barrio=" + barrio + " ]";
    }
    
}
