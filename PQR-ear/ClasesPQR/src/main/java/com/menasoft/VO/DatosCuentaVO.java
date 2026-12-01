/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.VO;

import java.io.Serializable;

/**
 * Clase para obtener la información de la cuenta de servicios pulbicos
 * @author USUARIO
 */
public class DatosCuentaVO implements Serializable{
    
    //CODIGO, NOMBRE, DIR, ESTRATO, USO, RUTA, CICLO, MES1, MES2, MES3, MES4, MES5, MES6, PROMEDIO
    private String numeroCuenta;
    
    private String nombre;
    
    private String direccion;
    
    private String estrato;
    
    private String uso;
    
    private String ruta;
    
    private String ciclo;
    
    private String mes1;
    
    private String mes2;
    
    private String mes3;
    
    private String mes4;
    
    private String mes5;
    
    private String mes6;
    
    private String promedio;

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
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

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getCiclo() {
        return ciclo;
    }

    public void setCiclo(String ciclo) {
        this.ciclo = ciclo;
    }

    public String getMes1() {
        return mes1;
    }

    public void setMes1(String mes1) {
        this.mes1 = mes1;
    }

    public String getMes2() {
        return mes2;
    }

    public void setMes2(String mes2) {
        this.mes2 = mes2;
    }

    public String getMes3() {
        return mes3;
    }

    public void setMes3(String mes3) {
        this.mes3 = mes3;
    }

    public String getMes4() {
        return mes4;
    }

    public void setMes4(String mes4) {
        this.mes4 = mes4;
    }

    public String getMes5() {
        return mes5;
    }

    public void setMes5(String mes5) {
        this.mes5 = mes5;
    }

    public String getMes6() {
        return mes6;
    }

    public void setMes6(String mes6) {
        this.mes6 = mes6;
    }

    public String getPromedio() {
        return promedio;
    }

    public void setPromedio(String promedio) {
        this.promedio = promedio;
    }
    
    
}
