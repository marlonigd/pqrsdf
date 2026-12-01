/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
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
 * @author Administrador
 */
@Entity
@Table(name = "LEC2004")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Lec2004.findAll", query = "SELECT l FROM Lec2004 l"),
    @NamedQuery(name = "Lec2004.findByCodigo", query = "SELECT l FROM Lec2004 l WHERE l.lec2004PK.codigo = :codigo"),
    @NamedQuery(name = "Lec2004.findByLectura", query = "SELECT l FROM Lec2004 l WHERE l.lectura = :lectura"),
    @NamedQuery(name = "Lec2004.findByTerminal", query = "SELECT l FROM Lec2004 l WHERE l.terminal = :terminal"),
    @NamedQuery(name = "Lec2004.findByNolectura", query = "SELECT l FROM Lec2004 l WHERE l.nolectura = :nolectura"),
    @NamedQuery(name = "Lec2004.findByCiclo", query = "SELECT l FROM Lec2004 l WHERE l.ciclo = :ciclo"),
    @NamedQuery(name = "Lec2004.findByPeriodo", query = "SELECT l FROM Lec2004 l WHERE l.lec2004PK.periodo = :periodo"),
    @NamedQuery(name = "Lec2004.findByConsumo", query = "SELECT l FROM Lec2004 l WHERE l.consumo = :consumo"),
    @NamedQuery(name = "Lec2004.findByLant", query = "SELECT l FROM Lec2004 l WHERE l.lant = :lant"),
    @NamedQuery(name = "Lec2004.findByRuta", query = "SELECT l FROM Lec2004 l WHERE l.ruta = :ruta"),
    @NamedQuery(name = "Lec2004.findByFecha", query = "SELECT l FROM Lec2004 l WHERE l.fecha = :fecha"),
    @NamedQuery(name = "Lec2004.findByConsumoAlcant", query = "SELECT l FROM Lec2004 l WHERE l.consumoAlcant = :consumoAlcant"),
    @NamedQuery(name = "Lec2004.findByLecturaReal", query = "SELECT l FROM Lec2004 l WHERE l.lecturaReal = :lecturaReal"),
    @NamedQuery(name = "Lec2004.findByFormaCalculo", query = "SELECT l FROM Lec2004 l WHERE l.formaCalculo = :formaCalculo"),
    @NamedQuery(name = "Lec2004.findByLecturaTomada", query = "SELECT l FROM Lec2004 l WHERE l.lecturaTomada = :lecturaTomada"),
    @NamedQuery(name = "Lec2004.findByObsTomada", query = "SELECT l FROM Lec2004 l WHERE l.obsTomada = :obsTomada"),
    @NamedQuery(name = "Lec2004.findByLecturaVerificada", query = "SELECT l FROM Lec2004 l WHERE l.lecturaVerificada = :lecturaVerificada"),
    @NamedQuery(name = "Lec2004.findByObsVerificada", query = "SELECT l FROM Lec2004 l WHERE l.obsVerificada = :obsVerificada"),
    @NamedQuery(name = "Lec2004.findByEstado", query = "SELECT l FROM Lec2004 l WHERE l.estado = :estado"),
    @NamedQuery(name = "Lec2004.findByPromedio", query = "SELECT l FROM Lec2004 l WHERE l.promedio = :promedio"),
    @NamedQuery(name = "Lec2004.findByAccion", query = "SELECT l FROM Lec2004 l WHERE l.accion = :accion"),
    @NamedQuery(name = "Lec2004.findByTecnico", query = "SELECT l FROM Lec2004 l WHERE l.tecnico = :tecnico"),
    @NamedQuery(name = "Lec2004.findByAuxiliar", query = "SELECT l FROM Lec2004 l WHERE l.auxiliar = :auxiliar"),
    @NamedQuery(name = "Lec2004.findByCausalVerificada", query = "SELECT l FROM Lec2004 l WHERE l.causalVerificada = :causalVerificada"),
    @NamedQuery(name = "Lec2004.findByTieneMedidor", query = "SELECT l FROM Lec2004 l WHERE l.tieneMedidor = :tieneMedidor"),
    @NamedQuery(name = "Lec2004.findByCodTecnico", query = "SELECT l FROM Lec2004 l WHERE l.codTecnico = :codTecnico"),
    @NamedQuery(name = "Lec2004.findByCodAuxiliar", query = "SELECT l FROM Lec2004 l WHERE l.codAuxiliar = :codAuxiliar")})
public class Lec2004 implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected Lec2004PK lec2004PK;
    @Column(name = "LECTURA")
    private Integer lectura;
    @Size(max = 2)
    @Column(name = "TERMINAL")
    private String terminal;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 4)
    @Column(name = "NOLECTURA")
    private String nolectura;
    @Size(max = 2)
    @Column(name = "CICLO")
    private String ciclo;
    @Column(name = "CONSUMO")
    private Integer consumo;
    @Column(name = "LANT")
    private Integer lant;
    @Size(max = 20)
    @Column(name = "RUTA")
    private String ruta;
    @Column(name = "FECHA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    @Basic(optional = false)
    @NotNull
    @Column(name = "CONSUMO_ALCANT")
    private int consumoAlcant;
    @Column(name = "LECTURA_REAL")
    private Integer lecturaReal;
    @Size(max = 3)
    @Column(name = "FORMA_CALCULO")
    private String formaCalculo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "LECTURA_TOMADA")
    private int lecturaTomada;
    @Size(max = 150)
    @Column(name = "OBS_TOMADA")
    private String obsTomada;
    @Basic(optional = false)
    @NotNull
    @Column(name = "LECTURA_VERIFICADA")
    private int lecturaVerificada;
    @Size(max = 150)
    @Column(name = "OBS_VERIFICADA")
    private String obsVerificada;
    @Size(max = 3)
    @Column(name = "ESTADO")
    private String estado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "PROMEDIO")
    private int promedio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "ACCION")
    private int accion;
    @Size(max = 40)
    @Column(name = "TECNICO")
    private String tecnico;
    @Size(max = 40)
    @Column(name = "AUXILIAR")
    private String auxiliar;
    @Size(max = 2)
    @Column(name = "CAUSAL_VERIFICADA")
    private String causalVerificada;
    @Column(name = "TIENE_MEDIDOR")
    private Character tieneMedidor;
    @Column(name = "COD_TECNICO")
    private Integer codTecnico;
    @Column(name = "COD_AUXILIAR")
    private Integer codAuxiliar;

    public Lec2004() {
    }

    public Lec2004(Lec2004PK lec2004PK) {
        this.lec2004PK = lec2004PK;
    }

    public Lec2004(Lec2004PK lec2004PK, String nolectura, int consumoAlcant, int lecturaTomada, int lecturaVerificada, int promedio, int accion) {
        this.lec2004PK = lec2004PK;
        this.nolectura = nolectura;
        this.consumoAlcant = consumoAlcant;
        this.lecturaTomada = lecturaTomada;
        this.lecturaVerificada = lecturaVerificada;
        this.promedio = promedio;
        this.accion = accion;
    }

    public Lec2004(String codigo, String periodo) {
        this.lec2004PK = new Lec2004PK(codigo, periodo);
    }

    public Lec2004PK getLec2004PK() {
        return lec2004PK;
    }

    public void setLec2004PK(Lec2004PK lec2004PK) {
        this.lec2004PK = lec2004PK;
    }

    public Integer getLectura() {
        return lectura;
    }

    public void setLectura(Integer lectura) {
        this.lectura = lectura;
    }

    public String getTerminal() {
        return terminal;
    }

    public void setTerminal(String terminal) {
        this.terminal = terminal;
    }

    public String getNolectura() {
        return nolectura;
    }

    public void setNolectura(String nolectura) {
        this.nolectura = nolectura;
    }

    public String getCiclo() {
        return ciclo;
    }

    public void setCiclo(String ciclo) {
        this.ciclo = ciclo;
    }

    public Integer getConsumo() {
        return consumo;
    }

    public void setConsumo(Integer consumo) {
        this.consumo = consumo;
    }

    public Integer getLant() {
        return lant;
    }

    public void setLant(Integer lant) {
        this.lant = lant;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public int getConsumoAlcant() {
        return consumoAlcant;
    }

    public void setConsumoAlcant(int consumoAlcant) {
        this.consumoAlcant = consumoAlcant;
    }

    public Integer getLecturaReal() {
        return lecturaReal;
    }

    public void setLecturaReal(Integer lecturaReal) {
        this.lecturaReal = lecturaReal;
    }

    public String getFormaCalculo() {
        return formaCalculo;
    }

    public void setFormaCalculo(String formaCalculo) {
        this.formaCalculo = formaCalculo;
    }

    public int getLecturaTomada() {
        return lecturaTomada;
    }

    public void setLecturaTomada(int lecturaTomada) {
        this.lecturaTomada = lecturaTomada;
    }

    public String getObsTomada() {
        return obsTomada;
    }

    public void setObsTomada(String obsTomada) {
        this.obsTomada = obsTomada;
    }

    public int getLecturaVerificada() {
        return lecturaVerificada;
    }

    public void setLecturaVerificada(int lecturaVerificada) {
        this.lecturaVerificada = lecturaVerificada;
    }

    public String getObsVerificada() {
        return obsVerificada;
    }

    public void setObsVerificada(String obsVerificada) {
        this.obsVerificada = obsVerificada;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getPromedio() {
        return promedio;
    }

    public void setPromedio(int promedio) {
        this.promedio = promedio;
    }

    public int getAccion() {
        return accion;
    }

    public void setAccion(int accion) {
        this.accion = accion;
    }

    public String getTecnico() {
        return tecnico;
    }

    public void setTecnico(String tecnico) {
        this.tecnico = tecnico;
    }

    public String getAuxiliar() {
        return auxiliar;
    }

    public void setAuxiliar(String auxiliar) {
        this.auxiliar = auxiliar;
    }

    public String getCausalVerificada() {
        return causalVerificada;
    }

    public void setCausalVerificada(String causalVerificada) {
        this.causalVerificada = causalVerificada;
    }

    public Character getTieneMedidor() {
        return tieneMedidor;
    }

    public void setTieneMedidor(Character tieneMedidor) {
        this.tieneMedidor = tieneMedidor;
    }

    public Integer getCodTecnico() {
        return codTecnico;
    }

    public void setCodTecnico(Integer codTecnico) {
        this.codTecnico = codTecnico;
    }

    public Integer getCodAuxiliar() {
        return codAuxiliar;
    }

    public void setCodAuxiliar(Integer codAuxiliar) {
        this.codAuxiliar = codAuxiliar;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (lec2004PK != null ? lec2004PK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Lec2004)) {
            return false;
        }
        Lec2004 other = (Lec2004) object;
        if ((this.lec2004PK == null && other.lec2004PK != null) || (this.lec2004PK != null && !this.lec2004PK.equals(other.lec2004PK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.Lec2004[ lec2004PK=" + lec2004PK + " ]";
    }
    
}
