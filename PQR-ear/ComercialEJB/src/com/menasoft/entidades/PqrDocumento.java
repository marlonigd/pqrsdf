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
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "PQR_DOCUMENTO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqrDocumento.findAll", query = "SELECT p FROM PqrDocumento p"),
    @NamedQuery(name = "PqrDocumento.findByIdDocumento", query = "SELECT p FROM PqrDocumento p WHERE p.idDocumento = :idDocumento"),
    @NamedQuery(name = "PqrDocumento.findByTipoComunicadoin", query = "SELECT p FROM PqrDocumento p WHERE p.tipoComunicadoin = :tipoComunicadoin"),
    @NamedQuery(name = "PqrDocumento.findBySequencialRadicadoin", query = "SELECT p FROM PqrDocumento p WHERE p.sequencialRadicadoin = :sequencialRadicadoin"),
    @NamedQuery(name = "PqrDocumento.findByDescripcionDocu", query = "SELECT p FROM PqrDocumento p WHERE p.descripcionDocu = :descripcionDocu"),
    @NamedQuery(name = "PqrDocumento.findByRutaDocu", query = "SELECT p FROM PqrDocumento p WHERE p.rutaDocu = :rutaDocu")})
public class PqrDocumento implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_DOCUMENTO")
    private Integer idDocumento;
    @Column(name = "TIPO_COMUNICADOIN")
    private Character tipoComunicadoin;
    @Column(name = "SEQUENCIAL_RADICADOIN")
    private Integer sequencialRadicadoin;
    @Basic(optional = false)
    @Column(name = "DESCRIPCION_DOCU")
    private String descripcionDocu;
    @Basic(optional = false)
    @Column(name = "RUTA_DOCU")
    private String rutaDocu;
    @OneToMany(mappedBy = "idDocumento", fetch = FetchType.LAZY)
    private List<PqrClasificadocumento> pqrClasificadocumentoList;
    @JoinColumn(name = "ID_SOLICITUD_TECNICO", referencedColumnName = "ID_SOLICITUD_TECNICO")
    @ManyToOne(fetch = FetchType.LAZY)
    private PqrSolicitudesTecnico idSolicitudTecnico;
    @JoinColumns({
        @JoinColumn(name = "TIPO_COMUNICADOOUT", referencedColumnName = "TIPO_COMUNICADOOUT"),
        @JoinColumn(name = "SEQUENCIAL_RADICADOOUT", referencedColumnName = "SEQUENCIAL_RADICADOOUT")})
    @ManyToOne(fetch = FetchType.LAZY)
    private PqrComunicaout pqrComunicaout;
    @JoinColumn(name = "ID_SOPORTE", referencedColumnName = "ID_SOPORTE")
    @ManyToOne(fetch = FetchType.LAZY)
    private PqrClasificadocumento idSoporte;

    public PqrDocumento() {
    }

    public PqrDocumento(Integer idDocumento) {
        this.idDocumento = idDocumento;
    }

    public PqrDocumento(Integer idDocumento, String descripcionDocu, String rutaDocu) {
        this.idDocumento = idDocumento;
        this.descripcionDocu = descripcionDocu;
        this.rutaDocu = rutaDocu;
    }

    public Integer getIdDocumento() {
        return idDocumento;
    }

    public void setIdDocumento(Integer idDocumento) {
        this.idDocumento = idDocumento;
    }

    public Character getTipoComunicadoin() {
        return tipoComunicadoin;
    }

    public void setTipoComunicadoin(Character tipoComunicadoin) {
        this.tipoComunicadoin = tipoComunicadoin;
    }

    public Integer getSequencialRadicadoin() {
        return sequencialRadicadoin;
    }

    public void setSequencialRadicadoin(Integer sequencialRadicadoin) {
        this.sequencialRadicadoin = sequencialRadicadoin;
    }

    public String getDescripcionDocu() {
        return descripcionDocu;
    }

    public void setDescripcionDocu(String descripcionDocu) {
        this.descripcionDocu = descripcionDocu;
    }

    public String getRutaDocu() {
        return rutaDocu;
    }

    public void setRutaDocu(String rutaDocu) {
        this.rutaDocu = rutaDocu;
    }

    @XmlTransient
    public List<PqrClasificadocumento> getPqrClasificadocumentoList() {
        return pqrClasificadocumentoList;
    }

    public void setPqrClasificadocumentoList(List<PqrClasificadocumento> pqrClasificadocumentoList) {
        this.pqrClasificadocumentoList = pqrClasificadocumentoList;
    }

    public PqrSolicitudesTecnico getIdSolicitudTecnico() {
        return idSolicitudTecnico;
    }

    public void setIdSolicitudTecnico(PqrSolicitudesTecnico idSolicitudTecnico) {
        this.idSolicitudTecnico = idSolicitudTecnico;
    }

    public PqrComunicaout getPqrComunicaout() {
        return pqrComunicaout;
    }

    public void setPqrComunicaout(PqrComunicaout pqrComunicaout) {
        this.pqrComunicaout = pqrComunicaout;
    }

    public PqrClasificadocumento getIdSoporte() {
        return idSoporte;
    }

    public void setIdSoporte(PqrClasificadocumento idSoporte) {
        this.idSoporte = idSoporte;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDocumento != null ? idDocumento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrDocumento)) {
            return false;
        }
        PqrDocumento other = (PqrDocumento) object;
        if ((this.idDocumento == null && other.idDocumento != null) || (this.idDocumento != null && !this.idDocumento.equals(other.idDocumento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrDocumento[ idDocumento=" + idDocumento + " ]";
    }
    
}
