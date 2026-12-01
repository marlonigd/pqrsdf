/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.util.Date;

/**
 *
 * @author USUARIO
 */
public class PQRRespuestaVO {

    private int num;
    private Date fec;
    private Date tipoResp;
    private Date dias;
    private String obs;
    private boolean siRespuestaGenerada;
    private boolean siCitacion;
    private String infoCorreo;

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public Date getFec() {
        return fec;
    }

    public void setFec(Date fec) {
        this.fec = fec;
    }

    public Date getTipoResp() {
        return tipoResp;
    }

    public void setTipoResp(Date tipoResp) {
        this.tipoResp = tipoResp;
    }

    public Date getDias() {
        return dias;
    }

    public void setDias(Date dias) {
        this.dias = dias;
    }

    public String getObs() {
        return obs;
    }

    public void setObs(String obs) {
        this.obs = obs;
    }

    public boolean isSiRespuestaGenerada() {
        return siRespuestaGenerada;
    }

    public void setSiRespuestaGenerada(boolean siRespuestaGenerada) {
        this.siRespuestaGenerada = siRespuestaGenerada;
    }

    public boolean isSiCitacion() {
        return siCitacion;
    }

    public void setSiCitacion(boolean siCitacion) {
        this.siCitacion = siCitacion;
    }

    public String getInfoCorreo() {
        return infoCorreo;
    }

    public void setInfoCorreo(String infoCorreo) {
        this.infoCorreo = infoCorreo;
    }
}
