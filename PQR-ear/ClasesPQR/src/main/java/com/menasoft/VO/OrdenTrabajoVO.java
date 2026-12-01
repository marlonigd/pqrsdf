/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Administrador
 */
public class OrdenTrabajoVO implements Serializable {
    private Integer numero;
    private String codigo;
    private String tiposer;
    private String tiposoli;
    private Character queja;
    private String observacion;
    private Date fecha;
    private String solicitante;
    private String funciona;
    private String estado;
    private String observaf;
    private String ciclo;
    private String periodo;
    private Date fechaf;
    private Double valor;
    private Character verifClectura;
    private Date regFecha;
    private String regUsuario;
    private Date repFecha;
    private String repUsuario;
    private Short razoncliente;
    private String cedula;
    private String nombre;
    private String dir;
    private String tel;
    private String email;
    private String equipo;
    private Character acueducto;
    private Character alcantarillado;
    private int procesoRc;
    private String accion;
    private Integer grupo;
    private String barrio;
    private String nombarrio;
    private Date fechaProgramada;
    private String notas;
    private String userPrograma;
    private String equipoPrograma;
    private String idproceso;
    private Integer idVersionPqr;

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
    
    
}
