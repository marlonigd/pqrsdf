/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import co.com.microshif.negocio.PQRBO;
import co.com.microshif.VO.CambiarEstadoSolicitudVO;
import co.com.microshif.VO.EstadoSolicitudVO;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.model.SelectItem;

/**
 *
 * @author USUARIO
 */
@ManagedBean
@SessionScoped
public class CambiarEstadoSolicitudBean extends BaseBean implements Serializable {

    /**
     * Creates a new instance of CambiarEstadoSolicitudBean
     */
    private List<CambiarEstadoSolicitudVO> listaSolicitudes;
    private List<SelectItem> selectEstadosSolicitud;
    private PQRBO objetoPqrbo;
    

    public CambiarEstadoSolicitudBean() {

        this.selectEstadosSolicitud = new ArrayList<SelectItem>();
        this.listaSolicitudes = new ArrayList<CambiarEstadoSolicitudVO>();
        objetoPqrbo = new PQRBO();
        this.llenarListasEstadosSolicitudes();
        this.listarSolicitudesPrueba();
    }

    private void llenarListasEstadosSolicitudes() {
        List<EstadoSolicitudVO> estadoSolicitudVOs = null;
        estadoSolicitudVOs = objetoPqrbo.obtenerEstadosSolicitud();
        if (estadoSolicitudVOs != null && !estadoSolicitudVOs.isEmpty()) {
            for (EstadoSolicitudVO estadoSolicitudVO : estadoSolicitudVOs) {
                this.selectEstadosSolicitud.add(
                        new SelectItem(
                        estadoSolicitudVO.getId(),
                        estadoSolicitudVO.getDescripcion()));
            }
        }

    }

    private void listarSolicitudesPrueba() {
        CambiarEstadoSolicitudVO c = null;
        for (int i = 0; i < 3; i++) {
            c = new CambiarEstadoSolicitudVO();
            c.setCedCliente("Cedula " + i);
            c.setDescripcion("Descripcion " + i);
            c.setFechaCreacion(new Date());
            c.setFechaLimite(new Date());
            c.setNombreCliente("Nombre C " + i);
            c.setNroCtaContrato("Cta Contrato " + i);
            c.setNroRadicado("00000" + i);
            this.listaSolicitudes.add(c);
        }
    }
    
    @Override
    public void limpiarFormulario() {
    }
    
    //-------------------------------------------------------O
    //Métodos GET y SET para los atributos de la clase
    //-------------------------------------------------------O

    public List<SelectItem> getSelectEstadosSolicitud() {
        return selectEstadosSolicitud;
    }

    public void setSelectEstadosSolicitud(List<SelectItem> selectEstadosSolicitud) {
        this.selectEstadosSolicitud = selectEstadosSolicitud;
    }

    public List<CambiarEstadoSolicitudVO> getListaSolicitudes() {
        return listaSolicitudes;
    }

    public void setListaSolicitudes(List<CambiarEstadoSolicitudVO> listaSolicitudes) {
        this.listaSolicitudes = listaSolicitudes;
    }

    
}
