/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "USUARIOS")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Usuarios.findAll", query = "SELECT u FROM Usuarios u"),
    @NamedQuery(name = "Usuarios.findByCodigo", query = "SELECT u FROM Usuarios u WHERE u.codigo = :codigo"),
    @NamedQuery(name = "Usuarios.findByNombre", query = "SELECT u FROM Usuarios u WHERE u.nombre = :nombre"),
    @NamedQuery(name = "Usuarios.findByClave", query = "SELECT u FROM Usuarios u WHERE u.clave = :clave"),
    @NamedQuery(name = "Usuarios.findByNivel", query = "SELECT u FROM Usuarios u WHERE u.nivel = :nivel"),
    @NamedQuery(name = "Usuarios.findByEstado", query = "SELECT u FROM Usuarios u WHERE u.estado = :estado"),
    @NamedQuery(name = "Usuarios.findByHabilitado", query = "SELECT u FROM Usuarios u WHERE u.habilitado = :habilitado"),
    @NamedQuery(name = "Usuarios.findByFechaVence", query = "SELECT u FROM Usuarios u WHERE u.fechaVence = :fechaVence"),
    @NamedQuery(name = "Usuarios.findByLunes", query = "SELECT u FROM Usuarios u WHERE u.lunes = :lunes"),
    @NamedQuery(name = "Usuarios.findByMartes", query = "SELECT u FROM Usuarios u WHERE u.martes = :martes"),
    @NamedQuery(name = "Usuarios.findByMiercoles", query = "SELECT u FROM Usuarios u WHERE u.miercoles = :miercoles"),
    @NamedQuery(name = "Usuarios.findByJueves", query = "SELECT u FROM Usuarios u WHERE u.jueves = :jueves"),
    @NamedQuery(name = "Usuarios.findByViernes", query = "SELECT u FROM Usuarios u WHERE u.viernes = :viernes"),
    @NamedQuery(name = "Usuarios.findBySabado", query = "SELECT u FROM Usuarios u WHERE u.sabado = :sabado"),
    @NamedQuery(name = "Usuarios.findByDomingo", query = "SELECT u FROM Usuarios u WHERE u.domingo = :domingo"),
    @NamedQuery(name = "Usuarios.findByLunmdesde", query = "SELECT u FROM Usuarios u WHERE u.lunmdesde = :lunmdesde"),
    @NamedQuery(name = "Usuarios.findByLunmhasta", query = "SELECT u FROM Usuarios u WHERE u.lunmhasta = :lunmhasta"),
    @NamedQuery(name = "Usuarios.findByLuntdesde", query = "SELECT u FROM Usuarios u WHERE u.luntdesde = :luntdesde"),
    @NamedQuery(name = "Usuarios.findByLunthasta", query = "SELECT u FROM Usuarios u WHERE u.lunthasta = :lunthasta"),
    @NamedQuery(name = "Usuarios.findByMarmdesde", query = "SELECT u FROM Usuarios u WHERE u.marmdesde = :marmdesde"),
    @NamedQuery(name = "Usuarios.findByMarmhasta", query = "SELECT u FROM Usuarios u WHERE u.marmhasta = :marmhasta"),
    @NamedQuery(name = "Usuarios.findByMartdesde", query = "SELECT u FROM Usuarios u WHERE u.martdesde = :martdesde"),
    @NamedQuery(name = "Usuarios.findByMarthasta", query = "SELECT u FROM Usuarios u WHERE u.marthasta = :marthasta"),
    @NamedQuery(name = "Usuarios.findByMiemdesde", query = "SELECT u FROM Usuarios u WHERE u.miemdesde = :miemdesde"),
    @NamedQuery(name = "Usuarios.findByMiemhasta", query = "SELECT u FROM Usuarios u WHERE u.miemhasta = :miemhasta"),
    @NamedQuery(name = "Usuarios.findByMietdesde", query = "SELECT u FROM Usuarios u WHERE u.mietdesde = :mietdesde"),
    @NamedQuery(name = "Usuarios.findByMiethasta", query = "SELECT u FROM Usuarios u WHERE u.miethasta = :miethasta"),
    @NamedQuery(name = "Usuarios.findByJuemdesde", query = "SELECT u FROM Usuarios u WHERE u.juemdesde = :juemdesde"),
    @NamedQuery(name = "Usuarios.findByJuemhasta", query = "SELECT u FROM Usuarios u WHERE u.juemhasta = :juemhasta"),
    @NamedQuery(name = "Usuarios.findByJuetdesde", query = "SELECT u FROM Usuarios u WHERE u.juetdesde = :juetdesde"),
    @NamedQuery(name = "Usuarios.findByJuethasta", query = "SELECT u FROM Usuarios u WHERE u.juethasta = :juethasta"),
    @NamedQuery(name = "Usuarios.findByViemdesde", query = "SELECT u FROM Usuarios u WHERE u.viemdesde = :viemdesde"),
    @NamedQuery(name = "Usuarios.findByViemhasta", query = "SELECT u FROM Usuarios u WHERE u.viemhasta = :viemhasta"),
    @NamedQuery(name = "Usuarios.findByVietdesde", query = "SELECT u FROM Usuarios u WHERE u.vietdesde = :vietdesde"),
    @NamedQuery(name = "Usuarios.findByViethasta", query = "SELECT u FROM Usuarios u WHERE u.viethasta = :viethasta"),
    @NamedQuery(name = "Usuarios.findBySabmdesde", query = "SELECT u FROM Usuarios u WHERE u.sabmdesde = :sabmdesde"),
    @NamedQuery(name = "Usuarios.findBySabmhasta", query = "SELECT u FROM Usuarios u WHERE u.sabmhasta = :sabmhasta"),
    @NamedQuery(name = "Usuarios.findBySabtdesde", query = "SELECT u FROM Usuarios u WHERE u.sabtdesde = :sabtdesde"),
    @NamedQuery(name = "Usuarios.findBySabthasta", query = "SELECT u FROM Usuarios u WHERE u.sabthasta = :sabthasta"),
    @NamedQuery(name = "Usuarios.findByDommdesde", query = "SELECT u FROM Usuarios u WHERE u.dommdesde = :dommdesde"),
    @NamedQuery(name = "Usuarios.findByDommhasta", query = "SELECT u FROM Usuarios u WHERE u.dommhasta = :dommhasta"),
    @NamedQuery(name = "Usuarios.findByDomtdesde", query = "SELECT u FROM Usuarios u WHERE u.domtdesde = :domtdesde"),
    @NamedQuery(name = "Usuarios.findByDomthasta", query = "SELECT u FROM Usuarios u WHERE u.domthasta = :domthasta"),
    @NamedQuery(name = "Usuarios.findByCodBanco", query = "SELECT u FROM Usuarios u WHERE u.codBanco = :codBanco"),
    @NamedQuery(name = "Usuarios.findByCedula", query = "SELECT u FROM Usuarios u WHERE u.cedula = :cedula"),
    @NamedQuery(name = "Usuarios.findBySuper1", query = "SELECT u FROM Usuarios u WHERE u.super1 = :super1"),
    @NamedQuery(name = "Usuarios.findByFechaCreacion", query = "SELECT u FROM Usuarios u WHERE u.fechaCreacion = :fechaCreacion"),
    @NamedQuery(name = "Usuarios.findByUserCreo", query = "SELECT u FROM Usuarios u WHERE u.userCreo = :userCreo"),
    @NamedQuery(name = "Usuarios.findByEquipoCreo", query = "SELECT u FROM Usuarios u WHERE u.equipoCreo = :equipoCreo")})
public class Usuarios implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "CODIGO")
    private String codigo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "NOMBRE")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 12)
    @Column(name = "CLAVE")
    private String clave;
    @Column(name = "NIVEL")
    private Short nivel;
    @Column(name = "ESTADO")
    private Character estado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "HABILITADO")
    private char habilitado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "FECHA_VENCE")
    @Temporal(TemporalType.DATE)
    private Date fechaVence;
    @Basic(optional = false)
    @NotNull
    @Column(name = "LUNES")
    private char lunes;
    @Basic(optional = false)
    @NotNull
    @Column(name = "MARTES")
    private char martes;
    @Basic(optional = false)
    @NotNull
    @Column(name = "MIERCOLES")
    private char miercoles;
    @Basic(optional = false)
    @NotNull
    @Column(name = "JUEVES")
    private char jueves;
    @Basic(optional = false)
    @NotNull
    @Column(name = "VIERNES")
    private char viernes;
    @Basic(optional = false)
    @NotNull
    @Column(name = "SABADO")
    private char sabado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "DOMINGO")
    private char domingo;
    @Size(max = 5)
    @Column(name = "LUNMDESDE")
    private String lunmdesde;
    @Size(max = 5)
    @Column(name = "LUNMHASTA")
    private String lunmhasta;
    @Size(max = 5)
    @Column(name = "LUNTDESDE")
    private String luntdesde;
    @Size(max = 5)
    @Column(name = "LUNTHASTA")
    private String lunthasta;
    @Size(max = 5)
    @Column(name = "MARMDESDE")
    private String marmdesde;
    @Size(max = 5)
    @Column(name = "MARMHASTA")
    private String marmhasta;
    @Size(max = 5)
    @Column(name = "MARTDESDE")
    private String martdesde;
    @Size(max = 5)
    @Column(name = "MARTHASTA")
    private String marthasta;
    @Size(max = 5)
    @Column(name = "MIEMDESDE")
    private String miemdesde;
    @Size(max = 5)
    @Column(name = "MIEMHASTA")
    private String miemhasta;
    @Size(max = 5)
    @Column(name = "MIETDESDE")
    private String mietdesde;
    @Size(max = 5)
    @Column(name = "MIETHASTA")
    private String miethasta;
    @Size(max = 5)
    @Column(name = "JUEMDESDE")
    private String juemdesde;
    @Size(max = 5)
    @Column(name = "JUEMHASTA")
    private String juemhasta;
    @Size(max = 5)
    @Column(name = "JUETDESDE")
    private String juetdesde;
    @Size(max = 5)
    @Column(name = "JUETHASTA")
    private String juethasta;
    @Size(max = 5)
    @Column(name = "VIEMDESDE")
    private String viemdesde;
    @Size(max = 5)
    @Column(name = "VIEMHASTA")
    private String viemhasta;
    @Size(max = 5)
    @Column(name = "VIETDESDE")
    private String vietdesde;
    @Size(max = 5)
    @Column(name = "VIETHASTA")
    private String viethasta;
    @Size(max = 5)
    @Column(name = "SABMDESDE")
    private String sabmdesde;
    @Size(max = 5)
    @Column(name = "SABMHASTA")
    private String sabmhasta;
    @Size(max = 5)
    @Column(name = "SABTDESDE")
    private String sabtdesde;
    @Size(max = 5)
    @Column(name = "SABTHASTA")
    private String sabthasta;
    @Size(max = 5)
    @Column(name = "DOMMDESDE")
    private String dommdesde;
    @Size(max = 5)
    @Column(name = "DOMMHASTA")
    private String dommhasta;
    @Size(max = 5)
    @Column(name = "DOMTDESDE")
    private String domtdesde;
    @Size(max = 5)
    @Column(name = "DOMTHASTA")
    private String domthasta;
    @Size(max = 2)
    @Column(name = "COD_BANCO")
    private String codBanco;
    @Size(max = 13)
    @Column(name = "CEDULA")
    private String cedula;
    @Basic(optional = false)
    @NotNull
    @Column(name = "SUPER")
    private char super1;
    @Column(name = "FECHA_CREACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreacion;
    @Size(max = 2)
    @Column(name = "USER_CREO")
    private String userCreo;
    @Size(max = 40)
    @Column(name = "EQUIPO_CREO")
    private String equipoCreo;
    @Lob
    @Column(name = "HUELLA1")
    private byte[] huella1;
    @Lob
    @Column(name = "HUELLA2")
    private byte[] huella2;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "usuarios")
    private PqrDatosadicionalesUsuarios pqrDatosadicionalesUsuarios;

    public Usuarios() {
    }

    public Usuarios(String codigo) {
        this.codigo = codigo;
    }

    public Usuarios(String codigo, String nombre, String clave, char habilitado, Date fechaVence, char lunes, char martes, char miercoles, char jueves, char viernes, char sabado, char domingo, char super1) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.clave = clave;
        this.habilitado = habilitado;
        this.fechaVence = fechaVence;
        this.lunes = lunes;
        this.martes = martes;
        this.miercoles = miercoles;
        this.jueves = jueves;
        this.viernes = viernes;
        this.sabado = sabado;
        this.domingo = domingo;
        this.super1 = super1;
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

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public Short getNivel() {
        return nivel;
    }

    public void setNivel(Short nivel) {
        this.nivel = nivel;
    }

    public Character getEstado() {
        return estado;
    }

    public void setEstado(Character estado) {
        this.estado = estado;
    }

    public char getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(char habilitado) {
        this.habilitado = habilitado;
    }

    public Date getFechaVence() {
        return fechaVence;
    }

    public void setFechaVence(Date fechaVence) {
        this.fechaVence = fechaVence;
    }

    public char getLunes() {
        return lunes;
    }

    public void setLunes(char lunes) {
        this.lunes = lunes;
    }

    public char getMartes() {
        return martes;
    }

    public void setMartes(char martes) {
        this.martes = martes;
    }

    public char getMiercoles() {
        return miercoles;
    }

    public void setMiercoles(char miercoles) {
        this.miercoles = miercoles;
    }

    public char getJueves() {
        return jueves;
    }

    public void setJueves(char jueves) {
        this.jueves = jueves;
    }

    public char getViernes() {
        return viernes;
    }

    public void setViernes(char viernes) {
        this.viernes = viernes;
    }

    public char getSabado() {
        return sabado;
    }

    public void setSabado(char sabado) {
        this.sabado = sabado;
    }

    public char getDomingo() {
        return domingo;
    }

    public void setDomingo(char domingo) {
        this.domingo = domingo;
    }

    public String getLunmdesde() {
        return lunmdesde;
    }

    public void setLunmdesde(String lunmdesde) {
        this.lunmdesde = lunmdesde;
    }

    public String getLunmhasta() {
        return lunmhasta;
    }

    public void setLunmhasta(String lunmhasta) {
        this.lunmhasta = lunmhasta;
    }

    public String getLuntdesde() {
        return luntdesde;
    }

    public void setLuntdesde(String luntdesde) {
        this.luntdesde = luntdesde;
    }

    public String getLunthasta() {
        return lunthasta;
    }

    public void setLunthasta(String lunthasta) {
        this.lunthasta = lunthasta;
    }

    public String getMarmdesde() {
        return marmdesde;
    }

    public void setMarmdesde(String marmdesde) {
        this.marmdesde = marmdesde;
    }

    public String getMarmhasta() {
        return marmhasta;
    }

    public void setMarmhasta(String marmhasta) {
        this.marmhasta = marmhasta;
    }

    public String getMartdesde() {
        return martdesde;
    }

    public void setMartdesde(String martdesde) {
        this.martdesde = martdesde;
    }

    public String getMarthasta() {
        return marthasta;
    }

    public void setMarthasta(String marthasta) {
        this.marthasta = marthasta;
    }

    public String getMiemdesde() {
        return miemdesde;
    }

    public void setMiemdesde(String miemdesde) {
        this.miemdesde = miemdesde;
    }

    public String getMiemhasta() {
        return miemhasta;
    }

    public void setMiemhasta(String miemhasta) {
        this.miemhasta = miemhasta;
    }

    public String getMietdesde() {
        return mietdesde;
    }

    public void setMietdesde(String mietdesde) {
        this.mietdesde = mietdesde;
    }

    public String getMiethasta() {
        return miethasta;
    }

    public void setMiethasta(String miethasta) {
        this.miethasta = miethasta;
    }

    public String getJuemdesde() {
        return juemdesde;
    }

    public void setJuemdesde(String juemdesde) {
        this.juemdesde = juemdesde;
    }

    public String getJuemhasta() {
        return juemhasta;
    }

    public void setJuemhasta(String juemhasta) {
        this.juemhasta = juemhasta;
    }

    public String getJuetdesde() {
        return juetdesde;
    }

    public void setJuetdesde(String juetdesde) {
        this.juetdesde = juetdesde;
    }

    public String getJuethasta() {
        return juethasta;
    }

    public void setJuethasta(String juethasta) {
        this.juethasta = juethasta;
    }

    public String getViemdesde() {
        return viemdesde;
    }

    public void setViemdesde(String viemdesde) {
        this.viemdesde = viemdesde;
    }

    public String getViemhasta() {
        return viemhasta;
    }

    public void setViemhasta(String viemhasta) {
        this.viemhasta = viemhasta;
    }

    public String getVietdesde() {
        return vietdesde;
    }

    public void setVietdesde(String vietdesde) {
        this.vietdesde = vietdesde;
    }

    public String getViethasta() {
        return viethasta;
    }

    public void setViethasta(String viethasta) {
        this.viethasta = viethasta;
    }

    public String getSabmdesde() {
        return sabmdesde;
    }

    public void setSabmdesde(String sabmdesde) {
        this.sabmdesde = sabmdesde;
    }

    public String getSabmhasta() {
        return sabmhasta;
    }

    public void setSabmhasta(String sabmhasta) {
        this.sabmhasta = sabmhasta;
    }

    public String getSabtdesde() {
        return sabtdesde;
    }

    public void setSabtdesde(String sabtdesde) {
        this.sabtdesde = sabtdesde;
    }

    public String getSabthasta() {
        return sabthasta;
    }

    public void setSabthasta(String sabthasta) {
        this.sabthasta = sabthasta;
    }

    public String getDommdesde() {
        return dommdesde;
    }

    public void setDommdesde(String dommdesde) {
        this.dommdesde = dommdesde;
    }

    public String getDommhasta() {
        return dommhasta;
    }

    public void setDommhasta(String dommhasta) {
        this.dommhasta = dommhasta;
    }

    public String getDomtdesde() {
        return domtdesde;
    }

    public void setDomtdesde(String domtdesde) {
        this.domtdesde = domtdesde;
    }

    public String getDomthasta() {
        return domthasta;
    }

    public void setDomthasta(String domthasta) {
        this.domthasta = domthasta;
    }

    public String getCodBanco() {
        return codBanco;
    }

    public void setCodBanco(String codBanco) {
        this.codBanco = codBanco;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public char getSuper1() {
        return super1;
    }

    public void setSuper1(char super1) {
        this.super1 = super1;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUserCreo() {
        return userCreo;
    }

    public void setUserCreo(String userCreo) {
        this.userCreo = userCreo;
    }

    public String getEquipoCreo() {
        return equipoCreo;
    }

    public void setEquipoCreo(String equipoCreo) {
        this.equipoCreo = equipoCreo;
    }

    public byte[] getHuella1() {
        return huella1;
    }

    public void setHuella1(byte[] huella1) {
        this.huella1 = huella1;
    }

    public byte[] getHuella2() {
        return huella2;
    }

    public void setHuella2(byte[] huella2) {
        this.huella2 = huella2;
    }

    public PqrDatosadicionalesUsuarios getPqrDatosadicionalesUsuarios() {
        return pqrDatosadicionalesUsuarios;
    }

    public void setPqrDatosadicionalesUsuarios(PqrDatosadicionalesUsuarios pqrDatosadicionalesUsuarios) {
        this.pqrDatosadicionalesUsuarios = pqrDatosadicionalesUsuarios;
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
        if (!(object instanceof Usuarios)) {
            return false;
        }
        Usuarios other = (Usuarios) object;
        if ((this.codigo == null && other.codigo != null) || (this.codigo != null && !this.codigo.equals(other.codigo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.Usuarios[ codigo=" + codigo + " ]";
    }
    
}
