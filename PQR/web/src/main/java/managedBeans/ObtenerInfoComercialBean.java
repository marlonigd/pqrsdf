/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import co.com.microshif.negocio.PQRBO;
import co.com.microshif.VO.DatosCuentaVO;
import co.com.microshif.VO.PqrPqrVO;
import co.com.microshif.VO.SolicitanteVO;


import java.io.Serializable;
import java.util.Map;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpSession;
import org.primefaces.context.RequestContext;

/**
 *
 * @author Diego
 */
@ManagedBean
@SessionScoped
public class ObtenerInfoComercialBean extends BaseBean implements Serializable {

    private String idCuenta; 
    private DatosCuentaVO datosCuentaVO;
    private PQRBO pqrBO;
    private boolean mostrarPanelInfo;
    
    /**
     * Creates a new instance of ObtenerInfoComercialBean
     */
    public ObtenerInfoComercialBean() {
        pqrBO = new PQRBO();
        mostrarPanelInfo=false;
        datosCuentaVO = null;
        
        cargarDatosPantalla();
        
        registrarBean("obtenerInfoComercialBean");
    }
    
    private void cargarDatosPantalla(){
        //El flujo de esta pantalla sólo se ejecutará en los casos de acceso
        //al sistema por parte de los técnicos ejecutores y P3
        String idProceso = (String) getSesion().getAttribute("idPQRSeleccionada");
        if(idProceso != null ){
            DetalleSolicitudSoportesBean beanDetSolSoportes = (DetalleSolicitudSoportesBean) obtenerBean("detalleSolicitudSoportesBean");
                if (beanDetSolSoportes == null || beanDetSolSoportes.getPqrObtenida() == null) {
                    //Se presentó un error al intentar obtener los datos para una solicitud
                    boolean errorObtenerSolicitud = true;
                    String mensajeError = "No se ha podido obtener información para la solicitud seleccionada";
                    FacesContext.getCurrentInstance().addMessage("botonVolverAAlertas",
                            new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
                    getSesion().setAttribute("errorSolicitudSeleccionada", mensajeError);
                    return;
                }
            PqrPqrVO pqrObtenida = beanDetSolSoportes.getPqrObtenida();
            if(pqrObtenida != null){
                idCuenta = pqrObtenida.getCodigoCuenta();
                obtenerDatosCuenta();
            }
        }
    }
    
    
    public void obtenerDatosCuenta(){
        //Si no se ha ingresado el número de la cuenta se muestra un mensaje de error
        if(null==this.idCuenta || "".equals(this.idCuenta)){
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,"Debe ingresar un ID de cuenta", null));
        }else{
            System.out.print("OBTNERCUENTA ");
            datosCuentaVO = pqrBO.buscarCuentaServicio(idCuenta);
             
           if(datosCuentaVO!=null){
                mostrarPanelInfo=true;
            }else{
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,"No se encontraron datos para la cuenta: " + idCuenta, null));
                datosCuentaVO = null;
                idCuenta = null;
                mostrarPanelInfo=false;
            }
        }
   }
    
    public void cerrarPopup(){
        //Si se obtuvieron datos se guarda el objeto en sesión
        if(null != datosCuentaVO){
            getSesion().setAttribute("datosCuenta", datosCuentaVO);
        }
    }
    
    @Override
    public void limpiarFormulario(){
        idCuenta = null;
        mostrarPanelInfo=false;
        datosCuentaVO = null;
    }

    public String getIdCuenta() {
        return idCuenta;
    }

    public void setIdCuenta(String idCuenta) {
        this.idCuenta = idCuenta;
    }

    public DatosCuentaVO getDatosCuentaVO() {
        return datosCuentaVO;
    }

    public void setDatosCuentaVO(DatosCuentaVO datosCuentaVO) {
        this.datosCuentaVO = datosCuentaVO;
    }

    public boolean isMostrarPanelInfo() {
        return mostrarPanelInfo;
    }

    public void setMostrarPanelInfo(boolean mostrarPanelInfo) {
        this.mostrarPanelInfo = mostrarPanelInfo;
    }

 
    
    
    
}


