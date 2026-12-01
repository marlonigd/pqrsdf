/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import co.com.microshif.VO.ReasignarSolicitudVo;
import java.util.ArrayList;
import java.util.List;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpSession;

/**
 *
 * @author Iván Vargas
 */
@ManagedBean
@SessionScoped
public class ReasignarSolicitudBean extends BaseBean {

    /**
     * Creates a new instance of ReasignarSolicitudBean
     */
    private ReasignarSolicitudVo reasignarSolicitudVo;
    private List<ReasignarSolicitudVo> listatecnicosConSolicitud;

    public ReasignarSolicitudBean() {
        reasignarSolicitudVo = new ReasignarSolicitudVo();
        listatecnicosConSolicitud = new ArrayList<ReasignarSolicitudVo>();
        getListTecnicosConSolicitudes();
        registrarBean("reasignarSolicitudBean");
    }

    /**
     * Método dummi
     */
    private void getListTecnicosConSolicitudes() {
        ReasignarSolicitudVo vo = null;
        for (int i = 0; i < 4; i++) {
            vo = new ReasignarSolicitudVo();
            vo.setNombres("Nombre " + i);
            vo.setApellidos("Apellidos " + i);
            vo.setCedula(i + "");
            listatecnicosConSolicitud.add(vo);
        }
    }
    
    @Override
    public void limpiarFormulario() {
        reasignarSolicitudVo = new ReasignarSolicitudVo();
    }

    public ReasignarSolicitudVo getReasignarSolicitudVo() {
        return reasignarSolicitudVo;
    }

    public void setReasignarSolicitudVo(ReasignarSolicitudVo reasignarSolicitudVo) {
        this.reasignarSolicitudVo = reasignarSolicitudVo;
    }

    public List<ReasignarSolicitudVo> getListatecnicosConSolicitud() {
        return listatecnicosConSolicitud;
    }

    public void setListatecnicosConSolicitud(List<ReasignarSolicitudVo> listatecnicosConSolicitud) {
        this.listatecnicosConSolicitud = listatecnicosConSolicitud;
    }
    
}
