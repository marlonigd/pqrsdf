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
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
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
@SequenceGenerator(name = "genSoli",sequenceName = "GEN_SOLICITUD",allocationSize = 1)
@Table(name = "SOLI")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Soli.findAll", query = "SELECT s FROM Soli s"),
    @NamedQuery(name = "Soli.findByNumero", query = "SELECT s FROM Soli s WHERE s.numero = :numero"),
    @NamedQuery(name = "Soli.findByCodigo", query = "SELECT s FROM Soli s WHERE s.codigo = :codigo"),
    @NamedQuery(name = "Soli.findByTiposer", query = "SELECT s FROM Soli s WHERE s.tiposer = :tiposer"),
    @NamedQuery(name = "Soli.findByTiposoli", query = "SELECT s FROM Soli s WHERE s.tiposoli = :tiposoli"),
    @NamedQuery(name = "Soli.findByQueja", query = "SELECT s FROM Soli s WHERE s.queja = :queja"),
    @NamedQuery(name = "Soli.findByFecha", query = "SELECT s FROM Soli s WHERE s.fecha = :fecha"),
    @NamedQuery(name = "Soli.findBySolicitante", query = "SELECT s FROM Soli s WHERE s.solicitante = :solicitante"),
    @NamedQuery(name = "Soli.findByFunciona", query = "SELECT s FROM Soli s WHERE s.funciona = :funciona"),
    @NamedQuery(name = "Soli.findByEstado", query = "SELECT s FROM Soli s WHERE s.estado = :estado"),
    @NamedQuery(name = "Soli.findByCiclo", query = "SELECT s FROM Soli s WHERE s.ciclo = :ciclo"),
    @NamedQuery(name = "Soli.findByPeriodo", query = "SELECT s FROM Soli s WHERE s.periodo = :periodo"),
    @NamedQuery(name = "Soli.findByFechaf", query = "SELECT s FROM Soli s WHERE s.fechaf = :fechaf"),
    @NamedQuery(name = "Soli.findByValor", query = "SELECT s FROM Soli s WHERE s.valor = :valor"),
    @NamedQuery(name = "Soli.findByVerifClectura", query = "SELECT s FROM Soli s WHERE s.verifClectura = :verifClectura"),
    @NamedQuery(name = "Soli.findByRegFecha", query = "SELECT s FROM Soli s WHERE s.regFecha = :regFecha"),
    @NamedQuery(name = "Soli.findByRegUsuario", query = "SELECT s FROM Soli s WHERE s.regUsuario = :regUsuario"),
    @NamedQuery(name = "Soli.findByRepFecha", query = "SELECT s FROM Soli s WHERE s.repFecha = :repFecha"),
    @NamedQuery(name = "Soli.findByRepUsuario", query = "SELECT s FROM Soli s WHERE s.repUsuario = :repUsuario"),
    @NamedQuery(name = "Soli.findByRazoncliente", query = "SELECT s FROM Soli s WHERE s.razoncliente = :razoncliente"),
    @NamedQuery(name = "Soli.findByCedula", query = "SELECT s FROM Soli s WHERE s.cedula = :cedula"),
    @NamedQuery(name = "Soli.findByNombre", query = "SELECT s FROM Soli s WHERE s.nombre = :nombre"),
    @NamedQuery(name = "Soli.findByDir", query = "SELECT s FROM Soli s WHERE s.dir = :dir"),
    @NamedQuery(name = "Soli.findByTel", query = "SELECT s FROM Soli s WHERE s.tel = :tel"),
    @NamedQuery(name = "Soli.findByEmail", query = "SELECT s FROM Soli s WHERE s.email = :email"),
    @NamedQuery(name = "Soli.findByEquipo", query = "SELECT s FROM Soli s WHERE s.equipo = :equipo"),
    @NamedQuery(name = "Soli.findByAcueducto", query = "SELECT s FROM Soli s WHERE s.acueducto = :acueducto"),
    @NamedQuery(name = "Soli.findByAlcantarillado", query = "SELECT s FROM Soli s WHERE s.alcantarillado = :alcantarillado"),
    @NamedQuery(name = "Soli.findByProcesoRc", query = "SELECT s FROM Soli s WHERE s.procesoRc = :procesoRc"),
    @NamedQuery(name = "Soli.findByGrupo", query = "SELECT s FROM Soli s WHERE s.grupo = :grupo"),
    @NamedQuery(name = "Soli.findByBarrio", query = "SELECT s FROM Soli s WHERE s.barrio = :barrio"),
    @NamedQuery(name = "Soli.findByNombarrio", query = "SELECT s FROM Soli s WHERE s.nombarrio = :nombarrio"),
    @NamedQuery(name = "Soli.findByFechaProgramada", query = "SELECT s FROM Soli s WHERE s.fechaProgramada = :fechaProgramada"),
    @NamedQuery(name = "Soli.findByUserPrograma", query = "SELECT s FROM Soli s WHERE s.userPrograma = :userPrograma"),
    @NamedQuery(name = "Soli.findByEquipoPrograma", query = "SELECT s FROM Soli s WHERE s.equipoPrograma = :equipoPrograma"),
    @NamedQuery(name = "Soli.findByIdproceso", query = "SELECT s FROM Soli s WHERE s.idproceso = :idproceso"),
    @NamedQuery(name = "Soli.findByIdVersionPqr", query = "SELECT s FROM Soli s WHERE s.idVersionPqr = :idVersionPqr")})
public class Soli implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "genSoli")
    @Basic(optional = false)
    @NotNull
    @Column(name = "NUMERO")
    private Integer numero;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 6)
    @Column(name = "CODIGO")
    private String codigo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "TIPOSER")
    private String tiposer;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "TIPOSOLI")
    private String tiposoli;
    @Column(name = "QUEJA")
    private Character queja;
    @Lob
    @Size(max = 2147483647)
    @Column(name = "OBSERVACION")
    private String observacion;
    @Column(name = "FECHA",columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON INSERT CURRENT_TIMESTAMP")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    @Size(max = 100)
    @Column(name = "SOLICITANTE")
    private String solicitante;
    @Size(max = 3)
    @Column(name = "FUNCIONA")
    private String funciona;
    @Size(max = 1)
    @Column(name = "ESTADO")
    private String estado;
    @Lob
    @Size(max = 2147483647)
    @Column(name = "OBSERVAF")
    private String observaf;
    @Size(max = 2)
    @Column(name = "CICLO")
    private String ciclo;
    @Size(max = 6)
    @Column(name = "PERIODO")
    private String periodo;
    @Column(name = "FECHAF")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaf;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "VALOR")
    private Double valor;
    @Column(name = "VERIF_CLECTURA")
    private Character verifClectura;
    @Basic(optional = false)
    @NotNull
    @Column(name = "REG_FECHA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date regFecha;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "REG_USUARIO")
    private String regUsuario;
    @Column(name = "REP_FECHA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date repFecha;
    @Size(max = 10)
    @Column(name = "REP_USUARIO")
    private String repUsuario;
    @Column(name = "RAZONCLIENTE")
    private Short razoncliente;
    @Size(max = 15)
    @Column(name = "CEDULA")
    private String cedula;
    @Size(max = 100)
    @Column(name = "NOMBRE")
    private String nombre;
    @Size(max = 150)
    @Column(name = "DIR")
    private String dir;
    @Size(max = 20)
    @Column(name = "TEL")
    private String tel;
    // @Pattern(regexp="[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?", message="Invalid email")//if the field contains email address consider using this annotation to enforce field validation
    @Size(max = 250)
    @Column(name = "EMAIL")
    private String email;
    @Size(max = 40)
    @Column(name = "EQUIPO")
    private String equipo;
    @Column(name = "ACUEDUCTO")
    private Character acueducto;
    @Column(name = "ALCANTARILLADO")
    private Character alcantarillado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "PROCESO_RC")
    private int procesoRc;
    @Lob
    @Size(max = 2147483647)
    @Column(name = "ACCION")
    private String accion;
    @Column(name = "GRUPO")
    private Integer grupo;
    @Size(max = 6)
    @Column(name = "BARRIO")
    private String barrio;
    @Size(max = 100)
    @Column(name = "NOMBARRIO")
    private String nombarrio;
    @Column(name = "FECHA_PROGRAMADA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaProgramada;
    @Lob
    @Size(max = 2147483647)
    @Column(name = "NOTAS")
    private String notas;
    @Size(max = 2)
    @Column(name = "USER_PROGRAMA")
    private String userPrograma;
    @Size(max = 50)
    @Column(name = "EQUIPO_PROGRAMA")
    private String equipoPrograma;
    @Size(max = 10)
    @Column(name = "IDPROCESO")
    private String idproceso;
    @Column(name = "ID_VERSION_PQR")
    private Integer idVersionPqr;

    public Soli() {
    }

    public Soli(Integer numero) {
        this.numero = numero;
    }

    public Soli(Integer numero, String codigo, String tiposer, String tiposoli, Date regFecha, String regUsuario, int procesoRc) {
        this.numero = numero;
        this.codigo = codigo;
        this.tiposer = tiposer;
        this.tiposoli = tiposoli;
        this.regFecha = regFecha;
        this.regUsuario = regUsuario;
        this.procesoRc = procesoRc;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTiposer() {
        return tiposer;
    }

    public void setTiposer(String tiposer) {
        this.tiposer = tiposer;
    }

    public String getTiposoli() {
        return tiposoli;
    }

    public void setTiposoli(String tiposoli) {
        this.tiposoli = tiposoli;
    }

    public Character getQueja() {
        return queja;
    }

    public void setQueja(Character queja) {
        this.queja = queja;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(String solicitante) {
        this.solicitante = solicitante;
    }

    public String getFunciona() {
        return funciona;
    }

    public void setFunciona(String funciona) {
        this.funciona = funciona;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getObservaf() {
        return observaf;
    }

    public void setObservaf(String observaf) {
        this.observaf = observaf;
    }

    public String getCiclo() {
        return ciclo;
    }

    public void setCiclo(String ciclo) {
        this.ciclo = ciclo;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public Date getFechaf() {
        return fechaf;
    }

    public void setFechaf(Date fechaf) {
        this.fechaf = fechaf;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public Character getVerifClectura() {
        return verifClectura;
    }

    public void setVerifClectura(Character verifClectura) {
        this.verifClectura = verifClectura;
    }

    public Date getRegFecha() {
        return regFecha;
    }

    public void setRegFecha(Date regFecha) {
        this.regFecha = regFecha;
    }

    public String getRegUsuario() {
        return regUsuario;
    }

    public void setRegUsuario(String regUsuario) {
        this.regUsuario = regUsuario;
    }

    public Date getRepFecha() {
        return repFecha;
    }

    public void setRepFecha(Date repFecha) {
        this.repFecha = repFecha;
    }

    public String getRepUsuario() {
        return repUsuario;
    }

    public void setRepUsuario(String repUsuario) {
        this.repUsuario = repUsuario;
    }

    public Short getRazoncliente() {
        return razoncliente;
    }

    public void setRazoncliente(Short razoncliente) {
        this.razoncliente = razoncliente;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDir() {
        return dir;
    }

    public void setDir(String dir) {
        this.dir = dir;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEquipo() {
        return equipo;
    }

    public void setEquipo(String equipo) {
        this.equipo = equipo;
    }

    public Character getAcueducto() {
        return acueducto;
    }

    public void setAcueducto(Character acueducto) {
        this.acueducto = acueducto;
    }

    public Character getAlcantarillado() {
        return alcantarillado;
    }

    public void setAlcantarillado(Character alcantarillado) {
        this.alcantarillado = alcantarillado;
    }

    public int getProcesoRc() {
        return procesoRc;
    }

    public void setProcesoRc(int procesoRc) {
        this.procesoRc = procesoRc;
    }

    public String getAccion() {
        return accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

    public Integer getGrupo() {
        return grupo;
    }

    public void setGrupo(Integer grupo) {
        this.grupo = grupo;
    }

    public String getBarrio() {
        return barrio;
    }

    public void setBarrio(String barrio) {
        this.barrio = barrio;
    }

    public String getNombarrio() {
        return nombarrio;
    }

    public void setNombarrio(String nombarrio) {
        this.nombarrio = nombarrio;
    }

    public Date getFechaProgramada() {
        return fechaProgramada;
    }

    public void setFechaProgramada(Date fechaProgramada) {
        this.fechaProgramada = fechaProgramada;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    public String getUserPrograma() {
        return userPrograma;
    }

    public void setUserPrograma(String userPrograma) {
        this.userPrograma = userPrograma;
    }

    public String getEquipoPrograma() {
        return equipoPrograma;
    }

    public void setEquipoPrograma(String equipoPrograma) {
        this.equipoPrograma = equipoPrograma;
    }

    public String getIdproceso() {
        return idproceso;
    }

    public void setIdproceso(String idproceso) {
        this.idproceso = idproceso;
    }

    public Integer getIdVersionPqr() {
        return idVersionPqr;
    }

    public void setIdVersionPqr(Integer idVersionPqr) {
        this.idVersionPqr = idVersionPqr;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numero != null ? numero.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Soli)) {
            return false;
        }
        Soli other = (Soli) object;
        if ((this.numero == null && other.numero != null) || (this.numero != null && !this.numero.equals(other.numero))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.Soli[ numero=" + numero + " ]";
    }
    
}
