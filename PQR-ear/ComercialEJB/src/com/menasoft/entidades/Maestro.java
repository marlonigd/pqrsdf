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
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "MAESTRO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Maestro.findAll", query = "SELECT m FROM Maestro m"),
    @NamedQuery(name = "Maestro.findByCodigo", query = "SELECT m FROM Maestro m WHERE m.codigo = :codigo"),
    @NamedQuery(name = "Maestro.findByNombre", query = "SELECT m FROM Maestro m WHERE m.nombre = :nombre"),
    @NamedQuery(name = "Maestro.findByDir", query = "SELECT m FROM Maestro m WHERE m.dir = :dir"),
    @NamedQuery(name = "Maestro.findByDirenvio", query = "SELECT m FROM Maestro m WHERE m.direnvio = :direnvio"),
    @NamedQuery(name = "Maestro.findByEstrato", query = "SELECT m FROM Maestro m WHERE m.estrato = :estrato"),
    @NamedQuery(name = "Maestro.findByUso", query = "SELECT m FROM Maestro m WHERE m.uso = :uso"),
    @NamedQuery(name = "Maestro.findByZona", query = "SELECT m FROM Maestro m WHERE m.zona = :zona"),
    @NamedQuery(name = "Maestro.findByBloqueado", query = "SELECT m FROM Maestro m WHERE m.bloqueado = :bloqueado"),
    @NamedQuery(name = "Maestro.findByVlrpagado", query = "SELECT m FROM Maestro m WHERE m.vlrpagado = :vlrpagado"),
    @NamedQuery(name = "Maestro.findByFecpago", query = "SELECT m FROM Maestro m WHERE m.fecpago = :fecpago"),
    @NamedQuery(name = "Maestro.findByRuta", query = "SELECT m FROM Maestro m WHERE m.ruta = :ruta"),
    @NamedQuery(name = "Maestro.findByNolectura", query = "SELECT m FROM Maestro m WHERE m.nolectura = :nolectura"),
    @NamedQuery(name = "Maestro.findByAtrazo", query = "SELECT m FROM Maestro m WHERE m.atrazo = :atrazo"),
    @NamedQuery(name = "Maestro.findByRuta1", query = "SELECT m FROM Maestro m WHERE m.ruta1 = :ruta1"),
    @NamedQuery(name = "Maestro.findBySector", query = "SELECT m FROM Maestro m WHERE m.sector = :sector"),
    @NamedQuery(name = "Maestro.findBySeccion", query = "SELECT m FROM Maestro m WHERE m.seccion = :seccion"),
    @NamedQuery(name = "Maestro.findByManzana", query = "SELECT m FROM Maestro m WHERE m.manzana = :manzana"),
    @NamedQuery(name = "Maestro.findByBarrio", query = "SELECT m FROM Maestro m WHERE m.barrio = :barrio"),
    @NamedQuery(name = "Maestro.findByNmedidor", query = "SELECT m FROM Maestro m WHERE m.nmedidor = :nmedidor"),
    @NamedQuery(name = "Maestro.findByMes1", query = "SELECT m FROM Maestro m WHERE m.mes1 = :mes1"),
    @NamedQuery(name = "Maestro.findByMes2", query = "SELECT m FROM Maestro m WHERE m.mes2 = :mes2"),
    @NamedQuery(name = "Maestro.findByMes3", query = "SELECT m FROM Maestro m WHERE m.mes3 = :mes3"),
    @NamedQuery(name = "Maestro.findByMes4", query = "SELECT m FROM Maestro m WHERE m.mes4 = :mes4"),
    @NamedQuery(name = "Maestro.findByMes5", query = "SELECT m FROM Maestro m WHERE m.mes5 = :mes5"),
    @NamedQuery(name = "Maestro.findByMes6", query = "SELECT m FROM Maestro m WHERE m.mes6 = :mes6"),
    @NamedQuery(name = "Maestro.findByCiclo", query = "SELECT m FROM Maestro m WHERE m.ciclo = :ciclo"),
    @NamedQuery(name = "Maestro.findByConsumo", query = "SELECT m FROM Maestro m WHERE m.consumo = :consumo"),
    @NamedQuery(name = "Maestro.findByPromedio", query = "SELECT m FROM Maestro m WHERE m.promedio = :promedio"),
    @NamedQuery(name = "Maestro.findByLactual", query = "SELECT m FROM Maestro m WHERE m.lactual = :lactual"),
    @NamedQuery(name = "Maestro.findByLanterior", query = "SELECT m FROM Maestro m WHERE m.lanterior = :lanterior"),
    @NamedQuery(name = "Maestro.findByTienealcan", query = "SELECT m FROM Maestro m WHERE m.tienealcan = :tienealcan"),
    @NamedQuery(name = "Maestro.findByAlcanuso", query = "SELECT m FROM Maestro m WHERE m.alcanuso = :alcanuso"),
    @NamedQuery(name = "Maestro.findByAlcanest", query = "SELECT m FROM Maestro m WHERE m.alcanest = :alcanest"),
    @NamedQuery(name = "Maestro.findByTieneaseo", query = "SELECT m FROM Maestro m WHERE m.tieneaseo = :tieneaseo"),
    @NamedQuery(name = "Maestro.findByAseoest", query = "SELECT m FROM Maestro m WHERE m.aseoest = :aseoest"),
    @NamedQuery(name = "Maestro.findByAseouso", query = "SELECT m FROM Maestro m WHERE m.aseouso = :aseouso"),
    @NamedQuery(name = "Maestro.findByTienetasa", query = "SELECT m FROM Maestro m WHERE m.tienetasa = :tienetasa"),
    @NamedQuery(name = "Maestro.findByRefaseo", query = "SELECT m FROM Maestro m WHERE m.refaseo = :refaseo"),
    @NamedQuery(name = "Maestro.findByRefacue", query = "SELECT m FROM Maestro m WHERE m.refacue = :refacue"),
    @NamedQuery(name = "Maestro.findByRefalca", query = "SELECT m FROM Maestro m WHERE m.refalca = :refalca"),
    @NamedQuery(name = "Maestro.findByUsuarioReg", query = "SELECT m FROM Maestro m WHERE m.usuarioReg = :usuarioReg"),
    @NamedQuery(name = "Maestro.findByFechaReg", query = "SELECT m FROM Maestro m WHERE m.fechaReg = :fechaReg"),
    @NamedQuery(name = "Maestro.findByConvenio", query = "SELECT m FROM Maestro m WHERE m.convenio = :convenio"),
    @NamedQuery(name = "Maestro.findByAtrazoCon", query = "SELECT m FROM Maestro m WHERE m.atrazoCon = :atrazoCon"),
    @NamedQuery(name = "Maestro.findByNoconsumo", query = "SELECT m FROM Maestro m WHERE m.noconsumo = :noconsumo"),
    @NamedQuery(name = "Maestro.findByTieneacue", query = "SELECT m FROM Maestro m WHERE m.tieneacue = :tieneacue"),
    @NamedQuery(name = "Maestro.findByCargoalcan", query = "SELECT m FROM Maestro m WHERE m.cargoalcan = :cargoalcan"),
    @NamedQuery(name = "Maestro.findByFechaCont", query = "SELECT m FROM Maestro m WHERE m.fechaCont = :fechaCont"),
    @NamedQuery(name = "Maestro.findByHoraReg", query = "SELECT m FROM Maestro m WHERE m.horaReg = :horaReg"),
    @NamedQuery(name = "Maestro.findByTel", query = "SELECT m FROM Maestro m WHERE m.tel = :tel"),
    @NamedQuery(name = "Maestro.findByPredial", query = "SELECT m FROM Maestro m WHERE m.predial = :predial"),
    @NamedQuery(name = "Maestro.findByCedula", query = "SELECT m FROM Maestro m WHERE m.cedula = :cedula"),
    @NamedQuery(name = "Maestro.findByEstMedidor", query = "SELECT m FROM Maestro m WHERE m.estMedidor = :estMedidor"),
    @NamedQuery(name = "Maestro.findByCedArrendatario", query = "SELECT m FROM Maestro m WHERE m.cedArrendatario = :cedArrendatario"),
    @NamedQuery(name = "Maestro.findByNomArrendatario", query = "SELECT m FROM Maestro m WHERE m.nomArrendatario = :nomArrendatario"),
    @NamedQuery(name = "Maestro.findBySello", query = "SELECT m FROM Maestro m WHERE m.sello = :sello"),
    @NamedQuery(name = "Maestro.findByFechaSello", query = "SELECT m FROM Maestro m WHERE m.fechaSello = :fechaSello"),
    @NamedQuery(name = "Maestro.findByUserCreo", query = "SELECT m FROM Maestro m WHERE m.userCreo = :userCreo"),
    @NamedQuery(name = "Maestro.findByFechaCreo", query = "SELECT m FROM Maestro m WHERE m.fechaCreo = :fechaCreo"),
    @NamedQuery(name = "Maestro.findByEquipoCreo", query = "SELECT m FROM Maestro m WHERE m.equipoCreo = :equipoCreo"),
    @NamedQuery(name = "Maestro.findByFonam", query = "SELECT m FROM Maestro m WHERE m.fonam = :fonam"),
    @NamedQuery(name = "Maestro.findByEstado", query = "SELECT m FROM Maestro m WHERE m.estado = :estado"),
    @NamedQuery(name = "Maestro.findByHogar", query = "SELECT m FROM Maestro m WHERE m.hogar = :hogar"),
    //@NamedQuery(name = "Maestro.findByClave", query = "SELECT m FROM Maestro m WHERE m.clave = :clave"),
    //@NamedQuery(name = "Maestro.findByCorreo", query = "SELECT m FROM Maestro m WHERE m.correo = :correo"),
    @NamedQuery(name = "Maestro.findBySuspendido", query = "SELECT m FROM Maestro m WHERE m.suspendido = :suspendido")})
public class Maestro implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "CODIGO")
    private String codigo;
    @Basic(optional = false)
    @Column(name = "NOMBRE")
    private String nombre;
    @Basic(optional = false)
    @Column(name = "DIR")
    private String dir;
    @Column(name = "DIRENVIO")
    private String direnvio;
    @Basic(optional = false)
    @Column(name = "ESTRATO")
    private String estrato;
    @Basic(optional = false)
    @Column(name = "USO")
    private String uso;
    @Basic(optional = false)
    @Column(name = "ZONA")
    private String zona;
    @Column(name = "BLOQUEADO")
    private Short bloqueado;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "VLRPAGADO")
    private Double vlrpagado;
    @Column(name = "FECPAGO")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecpago;
    @Column(name = "RUTA")
    private String ruta;
    @Column(name = "NOLECTURA")
    private String nolectura;
    @Column(name = "ATRAZO")
    private Short atrazo;
    @Column(name = "RUTA1")
    private String ruta1;
    @Column(name = "SECTOR")
    private String sector;
    @Column(name = "SECCION")
    private String seccion;
    @Column(name = "MANZANA")
    private String manzana;
    @Column(name = "BARRIO")
    private String barrio;
    @Column(name = "NMEDIDOR")
    private Integer nmedidor;
    @Column(name = "MES1")
    private Integer mes1;
    @Column(name = "MES2")
    private Integer mes2;
    @Column(name = "MES3")
    private Integer mes3;
    @Column(name = "MES4")
    private Integer mes4;
    @Column(name = "MES5")
    private Integer mes5;
    @Column(name = "MES6")
    private Integer mes6;
    @Column(name = "CICLO")
    private String ciclo;
    @Column(name = "CONSUMO")
    private Integer consumo;
    @Column(name = "PROMEDIO")
    private Integer promedio;
    @Basic(optional = false)
    @Column(name = "LACTUAL")
    private int lactual;
    @Column(name = "LANTERIOR")
    private Integer lanterior;
    @Basic(optional = false)
    @Column(name = "TIENEALCAN")
    private String tienealcan;
    @Column(name = "ALCANUSO")
    private String alcanuso;
    @Column(name = "ALCANEST")
    private String alcanest;
    @Column(name = "TIENEASEO")
    private Character tieneaseo;
    @Column(name = "ASEOEST")
    private String aseoest;
    @Column(name = "ASEOUSO")
    private String aseouso;
    @Column(name = "TIENETASA")
    private Integer tienetasa;
    @Column(name = "REFASEO")
    private Integer refaseo;
    @Column(name = "REFACUE")
    private Integer refacue;
    @Column(name = "REFALCA")
    private Integer refalca;
    @Column(name = "USUARIO_REG")
    private String usuarioReg;
    @Column(name = "FECHA_REG")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaReg;
    @Column(name = "CONVENIO")
    private Integer convenio;
    @Column(name = "ATRAZO_CON")
    private Short atrazoCon;
    @Column(name = "NOCONSUMO")
    private String noconsumo;
    @Basic(optional = false)
    @Column(name = "TIENEACUE")
    private char tieneacue;
    @Basic(optional = false)
    @Column(name = "CARGOALCAN")
    private char cargoalcan;
    @Column(name = "FECHA_CONT")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCont;
    @Column(name = "HORA_REG")
    @Temporal(TemporalType.TIME)
    private Date horaReg;
    @Column(name = "TEL")
    private String tel;
    @Column(name = "PREDIAL")
    private String predial;
    @Column(name = "CEDULA")
    private String cedula;
    @Basic(optional = false)
    @Column(name = "EST_MEDIDOR")
    private short estMedidor;
    @Column(name = "CED_ARRENDATARIO")
    private String cedArrendatario;
    @Column(name = "NOM_ARRENDATARIO")
    private String nomArrendatario;
    @Column(name = "SELLO")
    private String sello;
    @Column(name = "FECHA_SELLO")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSello;
    @Column(name = "USER_CREO")
    private String userCreo;
    @Column(name = "FECHA_CREO")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreo;
    @Column(name = "EQUIPO_CREO")
    private String equipoCreo;
    @Basic(optional = false)
    @Column(name = "FONAM")
    private char fonam;
    @Basic(optional = false)
    @Column(name = "ESTADO")
    private String estado;
    @Basic(optional = false)
    @Column(name = "HOGAR")
    private short hogar;
//    @Column(name = "CLAVE")
//    private String clave;
//    @Column(name = "CORREO")
//    private String correo;
    @Basic(optional = false)
    @Column(name = "SUSPENDIDO")
    private char suspendido;

    public Maestro() {
    }

    public Maestro(String codigo) {
        this.codigo = codigo;
    }

    public Maestro(String codigo, String nombre, String dir, String estrato, String uso, String zona, int lactual, String tienealcan, char tieneacue, char cargoalcan, short estMedidor, char fonam, String estado, short hogar, char suspendido) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.dir = dir;
        this.estrato = estrato;
        this.uso = uso;
        this.zona = zona;
        this.lactual = lactual;
        this.tienealcan = tienealcan;
        this.tieneacue = tieneacue;
        this.cargoalcan = cargoalcan;
        this.estMedidor = estMedidor;
        this.fonam = fonam;
        this.estado = estado;
        this.hogar = hogar;
        this.suspendido = suspendido;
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

    public String getDir() {
        return dir;
    }

    public void setDir(String dir) {
        this.dir = dir;
    }

    public String getDirenvio() {
        return direnvio;
    }

    public void setDirenvio(String direnvio) {
        this.direnvio = direnvio;
    }

    public String getEstrato() {
        return estrato;
    }

    public void setEstrato(String estrato) {
        this.estrato = estrato;
    }

    public String getUso() {
        return uso;
    }

    public void setUso(String uso) {
        this.uso = uso;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public Short getBloqueado() {
        return bloqueado;
    }

    public void setBloqueado(Short bloqueado) {
        this.bloqueado = bloqueado;
    }

    public Double getVlrpagado() {
        return vlrpagado;
    }

    public void setVlrpagado(Double vlrpagado) {
        this.vlrpagado = vlrpagado;
    }

    public Date getFecpago() {
        return fecpago;
    }

    public void setFecpago(Date fecpago) {
        this.fecpago = fecpago;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getNolectura() {
        return nolectura;
    }

    public void setNolectura(String nolectura) {
        this.nolectura = nolectura;
    }

    public Short getAtrazo() {
        return atrazo;
    }

    public void setAtrazo(Short atrazo) {
        this.atrazo = atrazo;
    }

    public String getRuta1() {
        return ruta1;
    }

    public void setRuta1(String ruta1) {
        this.ruta1 = ruta1;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getSeccion() {
        return seccion;
    }

    public void setSeccion(String seccion) {
        this.seccion = seccion;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public String getBarrio() {
        return barrio;
    }

    public void setBarrio(String barrio) {
        this.barrio = barrio;
    }

    public Integer getNmedidor() {
        return nmedidor;
    }

    public void setNmedidor(Integer nmedidor) {
        this.nmedidor = nmedidor;
    }

    public Integer getMes1() {
        return mes1;
    }

    public void setMes1(Integer mes1) {
        this.mes1 = mes1;
    }

    public Integer getMes2() {
        return mes2;
    }

    public void setMes2(Integer mes2) {
        this.mes2 = mes2;
    }

    public Integer getMes3() {
        return mes3;
    }

    public void setMes3(Integer mes3) {
        this.mes3 = mes3;
    }

    public Integer getMes4() {
        return mes4;
    }

    public void setMes4(Integer mes4) {
        this.mes4 = mes4;
    }

    public Integer getMes5() {
        return mes5;
    }

    public void setMes5(Integer mes5) {
        this.mes5 = mes5;
    }

    public Integer getMes6() {
        return mes6;
    }

    public void setMes6(Integer mes6) {
        this.mes6 = mes6;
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

    public Integer getPromedio() {
        return promedio;
    }

    public void setPromedio(Integer promedio) {
        this.promedio = promedio;
    }

    public int getLactual() {
        return lactual;
    }

    public void setLactual(int lactual) {
        this.lactual = lactual;
    }

    public Integer getLanterior() {
        return lanterior;
    }

    public void setLanterior(Integer lanterior) {
        this.lanterior = lanterior;
    }

    public String getTienealcan() {
        return tienealcan;
    }

    public void setTienealcan(String tienealcan) {
        this.tienealcan = tienealcan;
    }

    public String getAlcanuso() {
        return alcanuso;
    }

    public void setAlcanuso(String alcanuso) {
        this.alcanuso = alcanuso;
    }

    public String getAlcanest() {
        return alcanest;
    }

    public void setAlcanest(String alcanest) {
        this.alcanest = alcanest;
    }

    public Character getTieneaseo() {
        return tieneaseo;
    }

    public void setTieneaseo(Character tieneaseo) {
        this.tieneaseo = tieneaseo;
    }

    public String getAseoest() {
        return aseoest;
    }

    public void setAseoest(String aseoest) {
        this.aseoest = aseoest;
    }

    public String getAseouso() {
        return aseouso;
    }

    public void setAseouso(String aseouso) {
        this.aseouso = aseouso;
    }

    public Integer getTienetasa() {
        return tienetasa;
    }

    public void setTienetasa(Integer tienetasa) {
        this.tienetasa = tienetasa;
    }

    public Integer getRefaseo() {
        return refaseo;
    }

    public void setRefaseo(Integer refaseo) {
        this.refaseo = refaseo;
    }

    public Integer getRefacue() {
        return refacue;
    }

    public void setRefacue(Integer refacue) {
        this.refacue = refacue;
    }

    public Integer getRefalca() {
        return refalca;
    }

    public void setRefalca(Integer refalca) {
        this.refalca = refalca;
    }

    public String getUsuarioReg() {
        return usuarioReg;
    }

    public void setUsuarioReg(String usuarioReg) {
        this.usuarioReg = usuarioReg;
    }

    public Date getFechaReg() {
        return fechaReg;
    }

    public void setFechaReg(Date fechaReg) {
        this.fechaReg = fechaReg;
    }

    public Integer getConvenio() {
        return convenio;
    }

    public void setConvenio(Integer convenio) {
        this.convenio = convenio;
    }

    public Short getAtrazoCon() {
        return atrazoCon;
    }

    public void setAtrazoCon(Short atrazoCon) {
        this.atrazoCon = atrazoCon;
    }

    public String getNoconsumo() {
        return noconsumo;
    }

    public void setNoconsumo(String noconsumo) {
        this.noconsumo = noconsumo;
    }

    public char getTieneacue() {
        return tieneacue;
    }

    public void setTieneacue(char tieneacue) {
        this.tieneacue = tieneacue;
    }

    public char getCargoalcan() {
        return cargoalcan;
    }

    public void setCargoalcan(char cargoalcan) {
        this.cargoalcan = cargoalcan;
    }

    public Date getFechaCont() {
        return fechaCont;
    }

    public void setFechaCont(Date fechaCont) {
        this.fechaCont = fechaCont;
    }

    public Date getHoraReg() {
        return horaReg;
    }

    public void setHoraReg(Date horaReg) {
        this.horaReg = horaReg;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getPredial() {
        return predial;
    }

    public void setPredial(String predial) {
        this.predial = predial;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public short getEstMedidor() {
        return estMedidor;
    }

    public void setEstMedidor(short estMedidor) {
        this.estMedidor = estMedidor;
    }

    public String getCedArrendatario() {
        return cedArrendatario;
    }

    public void setCedArrendatario(String cedArrendatario) {
        this.cedArrendatario = cedArrendatario;
    }

    public String getNomArrendatario() {
        return nomArrendatario;
    }

    public void setNomArrendatario(String nomArrendatario) {
        this.nomArrendatario = nomArrendatario;
    }

    public String getSello() {
        return sello;
    }

    public void setSello(String sello) {
        this.sello = sello;
    }

    public Date getFechaSello() {
        return fechaSello;
    }

    public void setFechaSello(Date fechaSello) {
        this.fechaSello = fechaSello;
    }

    public String getUserCreo() {
        return userCreo;
    }

    public void setUserCreo(String userCreo) {
        this.userCreo = userCreo;
    }

    public Date getFechaCreo() {
        return fechaCreo;
    }

    public void setFechaCreo(Date fechaCreo) {
        this.fechaCreo = fechaCreo;
    }

    public String getEquipoCreo() {
        return equipoCreo;
    }

    public void setEquipoCreo(String equipoCreo) {
        this.equipoCreo = equipoCreo;
    }

    public char getFonam() {
        return fonam;
    }

    public void setFonam(char fonam) {
        this.fonam = fonam;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public short getHogar() {
        return hogar;
    }

    public void setHogar(short hogar) {
        this.hogar = hogar;
    }

//    public String getClave() {
//        return clave;
//    }
//
//    public void setClave(String clave) {
//        this.clave = clave;
//    }

//    public String getCorreo() {
//        return correo;
//    }
//
//    public void setCorreo(String correo) {
//        this.correo = correo;
//    }

    public char getSuspendido() {
        return suspendido;
    }

    public void setSuspendido(char suspendido) {
        this.suspendido = suspendido;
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
        if (!(object instanceof Maestro)) {
            return false;
        }
        Maestro other = (Maestro) object;
        if ((this.codigo == null && other.codigo != null) || (this.codigo != null && !this.codigo.equals(other.codigo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.Maestro[ codigo=" + codigo + " ]";
    }
    
}
