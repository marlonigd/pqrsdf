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
@Table(name = "PQR_SECUENCIA_PASOS")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrSecuenciaPasos.findAll", query = "SELECT p FROM PqrSecuenciaPasos p"),
    @NamedQuery(name = "PqrSecuenciaPasos.findByIdPaso", query = "SELECT p FROM PqrSecuenciaPasos p WHERE p.idPaso = :idPaso"),
    @NamedQuery(name = "PqrSecuenciaPasos.findByDescripcion", query = "SELECT p FROM PqrSecuenciaPasos p WHERE p.descripcion = :descripcion"),
    @NamedQuery(name = "PqrSecuenciaPasos.findByDuracion", query = "SELECT p FROM PqrSecuenciaPasos p WHERE p.duracion = :duracion")})
public class PqrSecuenciaPasos implements Serializable {
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 9)
    @Column(name = "ID_GRUPO_PQR")
    private String idGrupoPqr;
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID_PASO")
    private Integer idPaso;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Column(name = "DURACION")
    private Integer duracion;
    @OneToMany(mappedBy = "pasoAnterior")
    private List<PqrSecuenciaPasos> pqrSecuenciaPasosList;
    @JoinColumn(name = "PASO_ANTERIOR", referencedColumnName = "ID_PASO")
    @ManyToOne
    private PqrSecuenciaPasos pasoAnterior;
    @OneToMany(mappedBy = "pasoSiguiente")
    private List<PqrSecuenciaPasos> pqrSecuenciaPasosList1;
    @JoinColumn(name = "PASO_SIGUIENTE", referencedColumnName = "ID_PASO")
    @ManyToOne
    private PqrSecuenciaPasos pasoSiguiente;
    @OneToMany(mappedBy = "pasoOpcional")
    private List<PqrSecuenciaPasos> pqrSecuenciaPasosList2;
    @JoinColumn(name = "PASO_OPCIONAL", referencedColumnName = "ID_PASO")
    @ManyToOne
    private PqrSecuenciaPasos pasoOpcional;
    @OneToMany(mappedBy = "pasoAntOp")
    private List<PqrSecuenciaPasos> pqrSecuenciaPasosList3;
    @JoinColumn(name = "PASO_ANT_OP", referencedColumnName = "ID_PASO")
    @ManyToOne
    private PqrSecuenciaPasos pasoAntOp;

    public PqrSecuenciaPasos() {
    }

    public PqrSecuenciaPasos(Integer idPaso) {
        this.idPaso = idPaso;
    }

    public PqrSecuenciaPasos(Integer idPaso, String descripcion) {
        this.idPaso = idPaso;
        this.descripcion = descripcion;
    }

    public Integer getIdPaso() {
        return idPaso;
    }

    public void setIdPaso(Integer idPaso) {
        this.idPaso = idPaso;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getDuracion() {
        return duracion;
    }

    public void setDuracion(Integer duracion) {
        this.duracion = duracion;
    }

    @XmlTransient
    public List<PqrSecuenciaPasos> getPqrSecuenciaPasosList() {
        return pqrSecuenciaPasosList;
    }

    public void setPqrSecuenciaPasosList(List<PqrSecuenciaPasos> pqrSecuenciaPasosList) {
        this.pqrSecuenciaPasosList = pqrSecuenciaPasosList;
    }

    public PqrSecuenciaPasos getPasoAnterior() {
        return pasoAnterior;
    }

    public void setPasoAnterior(PqrSecuenciaPasos pasoAnterior) {
        this.pasoAnterior = pasoAnterior;
    }

    @XmlTransient
    public List<PqrSecuenciaPasos> getPqrSecuenciaPasosList1() {
        return pqrSecuenciaPasosList1;
    }

    public void setPqrSecuenciaPasosList1(List<PqrSecuenciaPasos> pqrSecuenciaPasosList1) {
        this.pqrSecuenciaPasosList1 = pqrSecuenciaPasosList1;
    }

    public PqrSecuenciaPasos getPasoSiguiente() {
        return pasoSiguiente;
    }

    public void setPasoSiguiente(PqrSecuenciaPasos pasoSiguiente) {
        this.pasoSiguiente = pasoSiguiente;
    }

    public List<PqrSecuenciaPasos> getPqrSecuenciaPasosList2() {
        return pqrSecuenciaPasosList2;
    }

    public void setPqrSecuenciaPasosList2(List<PqrSecuenciaPasos> pqrSecuenciaPasosList2) {
        this.pqrSecuenciaPasosList2 = pqrSecuenciaPasosList2;
    }

    public PqrSecuenciaPasos getPasoOpcional() {
        return pasoOpcional;
    }

    public void setPasoOpcional(PqrSecuenciaPasos pasoOpcional) {
        this.pasoOpcional = pasoOpcional;
    }

    public List<PqrSecuenciaPasos> getPqrSecuenciaPasosList3() {
        return pqrSecuenciaPasosList3;
    }

    public void setPqrSecuenciaPasosList3(List<PqrSecuenciaPasos> pqrSecuenciaPasosList3) {
        this.pqrSecuenciaPasosList3 = pqrSecuenciaPasosList3;
    }

    public PqrSecuenciaPasos getPasoAntOp() {
        return pasoAntOp;
    }

    public void setPasoAntOp(PqrSecuenciaPasos pasoAntOp) {
        this.pasoAntOp = pasoAntOp;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPaso != null ? idPaso.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrSecuenciaPasos)) {
            return false;
        }
        PqrSecuenciaPasos other = (PqrSecuenciaPasos) object;
        if ((this.idPaso == null && other.idPaso != null) || (this.idPaso != null && !this.idPaso.equals(other.idPaso))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrSecuenciaPasos[ idPaso=" + idPaso + " ]";
    }

    public String getIdGrupoPqr() {
        return idGrupoPqr;
    }

    public void setIdGrupoPqr(String idGrupoPqr) {
        this.idGrupoPqr = idGrupoPqr;
    }
    
}
