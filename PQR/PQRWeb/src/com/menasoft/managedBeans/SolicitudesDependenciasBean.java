/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;


import co.com.microshif.VO.SolicitudesDependenciaDetalleVO;
import co.com.microshif.VO.SolicitudesDependenciasVO;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

/**
 *
 * @author Iván Vargas
 */
@ManagedBean
@SessionScoped
public class SolicitudesDependenciasBean {

    /**
     * Creates a new instance of SolicitudesDependenciasBean
     */
    private List<SolicitudesDependenciasVO> listSolicitudesDependencia;
    private List<SolicitudesDependenciaDetalleVO> listSolicitudesDependenciaDetalleVO;

    public SolicitudesDependenciasBean() {
        listSolicitudesDependencia = new ArrayList<SolicitudesDependenciasVO>();
        listSolicitudesDependenciaDetalleVO = new ArrayList<SolicitudesDependenciaDetalleVO>();
        this.listarSolicitudesDependencia();
        this.listarSolicitudesDependenciasDetalle();
    }

    private void listarSolicitudesDependencia() {
        SolicitudesDependenciasVO vo = null;
        for (int i = 0; i < 3; i++) {
            vo = new SolicitudesDependenciasVO();
            vo.setDependencia("Dependencia " + i);
            vo.setDescripcion("Descripción dependencia " + i);
            this.listSolicitudesDependencia.add(vo);
        }
    }

    private void listarSolicitudesDependenciasDetalle() {
        SolicitudesDependenciaDetalleVO vo = null;

        for (int i = 0; i < 3; i++) {
            vo = new SolicitudesDependenciaDetalleVO();
            vo.setIdproceso(i);
            vo.setEstado("Estado " + i);
            vo.setDescripcion("Descripción " + i);
            vo.setResponsable("Responsable " + i);
            vo.setFechaIn(new Date());
            vo.setFechaFin(new Date());
            this.listSolicitudesDependenciaDetalleVO.add(vo);
        }
    }

    public List<SolicitudesDependenciasVO> getListSolicitudesDependencia() {
        return listSolicitudesDependencia;
    }

    public void setListSolicitudesDependencia(List<SolicitudesDependenciasVO> listSolicitudesDependencia) {
        this.listSolicitudesDependencia = listSolicitudesDependencia;
    }

    public List<SolicitudesDependenciaDetalleVO> getListSolicitudesDependenciaDetalleVO() {
        return listSolicitudesDependenciaDetalleVO;
    }

    public void setListSolicitudesDependenciaDetalleVO(List<SolicitudesDependenciaDetalleVO> listSolicitudesDependenciaDetalleVO) {
        this.listSolicitudesDependenciaDetalleVO = listSolicitudesDependenciaDetalleVO;
    }
}
