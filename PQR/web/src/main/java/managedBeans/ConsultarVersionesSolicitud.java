/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import co.com.microshif.negocio.PQRBO;
import co.com.microshif.VO.PqrPqrVO;
import co.com.microshif.VO.VersionPqrVO;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author diegof
 */
@ManagedBean
@SessionScoped
public class ConsultarVersionesSolicitud extends BaseBean implements Serializable{

    private PQRBO pqrBO; 
    private PqrPqrVO pqrVO;
    private VersionPqrVO vesionPqr;
    private List<VersionPqrVO> listaVersionesPqr;
    private String idProceso;
    
    public ConsultarVersionesSolicitud() {
        pqrBO = new PQRBO();
        pqrVO = new PqrPqrVO();
        cargarPantalla();
        
    }

    private void cargarPantalla() {
        idProceso = (String) getSesion().getAttribute("idPQRSeleccionada");
        if(idProceso!=null){
            pqrVO = pqrBO.obtenerPQRPorIdProceso(idProceso);
            if(pqrVO!=null){
            listaVersionesPqr = pqrBO.obtenerVersionesPqr(idProceso);
            }
            
        }
    }

    public PqrPqrVO getPqrVO() {
        return pqrVO;
    }

    public void setPqrVO(PqrPqrVO pqrVO) {
        this.pqrVO = pqrVO;
    }

    public String getIdProceso() {
        return idProceso;
    }

    public void setIdProceso(String idProceso) {
        this.idProceso = idProceso;
    }
    
    
}
