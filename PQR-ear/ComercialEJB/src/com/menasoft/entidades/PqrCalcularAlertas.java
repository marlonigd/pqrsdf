/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.entidades;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author USUARIO
 */
@Entity
@NamedNativeQuery(name = "PqrCalcularAlertas.pqrCalcularAlertas",query = "SELECT PROCESO as id,RESPUESTA as respuesta,DIASFALTANTES as diasFaltantes FROM PQR_CALCULAR_ALERTAS",resultSetMapping = "mapeo")
@SqlResultSetMapping(name = "mapeo", entities = {
    @EntityResult(entityClass = PqrCalcularAlertas.class,fields = {
        @FieldResult(name = "proceso",column = "PROCESO"),
        @FieldResult(name = "respuesta",column = "RESPUESTA"),
        @FieldResult(name = "diasFaltantes",column = "DIASFALTANTES")
    })
})
public class PqrCalcularAlertas implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue //(strategy = GenerationType.AUTO)
    private String proceso;

    private String respuesta;
    
    private Integer diasFaltantes;
    
    public String getProceso() {
        return proceso;
    }

    public void setProceso(String proceso) {
        this.proceso = proceso;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }

    public Integer getDiasFaltantes() {
        return diasFaltantes;
    }

    public void setDiasFaltantes(Integer diasFaltantes) {
        this.diasFaltantes = diasFaltantes;
    }

    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (proceso != null ? proceso.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqrCalcularAlertas)) {
            return false;
        }
        PqrCalcularAlertas other = (PqrCalcularAlertas) object;
        if ((this.proceso == null && other.proceso != null) || (this.proceso != null && !this.proceso.equals(other.proceso))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.menasoft.entidades.PqrCalcularAlertas[ id=" + proceso + " ]";
    }
    
}
