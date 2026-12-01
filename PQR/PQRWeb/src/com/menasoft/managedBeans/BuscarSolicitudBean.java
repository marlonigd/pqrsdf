/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import co.com.microshif.negocio.PQRBO;
import co.com.microshif.VO.BuscarSolicitudVO;
import co.com.microshif.VO.CanalAtencionVO;
import co.com.microshif.VO.GrupoVO;
import co.com.microshif.VO.SolicitudBuscarSolicitudVO;
import co.com.microshif.VO.UsuarioVO;
import java.util.ArrayList;
import java.util.List;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.faces.model.SelectItem;

/**
 *
 * @author USUARIO
 */
@ManagedBean
@SessionScoped
public class BuscarSolicitudBean extends BaseBean{

    private PQRBO objetoPqrbo;
    private BuscarSolicitudVO buscarSolicitudVO;
    //Atributo en el que se guardará la lista de solicitudes obtenidas de la 
    //base de datos
    private List<SolicitudBuscarSolicitudVO> listaSolicitudes;
    private boolean mostrarListaSolicitudes;
    
    //Atributos para el filtro de canal de atención
    private String codigoCanalAtencion;
    private List<CanalAtencionVO> canalesAtencion;
    private List<SelectItem> selectCanalesAtencion;
    
    //Atributos para el filtro de grupo
    private String codigoGrupo;
    private List<GrupoVO> grupos;
    private List<SelectItem> selectGrupos;
    

    public BuscarSolicitudBean() {
        this.buscarSolicitudVO = new BuscarSolicitudVO();
        listaSolicitudes = new ArrayList<SolicitudBuscarSolicitudVO>();
        mostrarListaSolicitudes = false;
        objetoPqrbo = new PQRBO();
        
        canalesAtencion = new ArrayList<CanalAtencionVO>();
        selectCanalesAtencion = new ArrayList<SelectItem>();
        
        grupos = new ArrayList<GrupoVO>();
        selectGrupos = new ArrayList<SelectItem>();
        
        cargarListasFiltros();
        
        //Se establece el atributo en sesión con el nombre de este bean para que
        //sea eliminado al navegar a otra opción del menú
        registrarBean("buscarSolicitudBean");
    }
    
    //-------------------------------------------------------O
    //Métodos privados
    //-------------------------------------------------------O
    
    /**
     * Método privado que obtiene los valores para cada una de las listas
     * de filtro de datos
     */
    private void cargarListasFiltros(){
        //Se llena la lista de canales de atención
        canalesAtencion = objetoPqrbo.obtenerCanalAtenciones();
        if(null != canalesAtencion){
            selectCanalesAtencion.add(new SelectItem("","Sin filtro"));
            for (CanalAtencionVO canalAtencionVO : canalesAtencion) {
                selectCanalesAtencion.add(new SelectItem(canalAtencionVO.getNombreCanal(),canalAtencionVO.getNombreCanal()));
            }
        }
        
        //Se llena la lista de grupos
        grupos = objetoPqrbo.obtenerGrupos();
        selectGrupos.add(new SelectItem("", "Sin filtro"));
        for (GrupoVO grupoVO : grupos) {
            selectGrupos.add(new SelectItem(grupoVO.getGrupo(), grupoVO.getGrupo()));
        }
    }
    
    
    //-------------------------------------------------------O
    //Métodos públicos
    //-------------------------------------------------------O
    
    /**
     * Método que deja en blanco los campos del formulario.
     */
    @Override
    public void limpiarFormulario(){
        buscarSolicitudVO = null;
        buscarSolicitudVO = new BuscarSolicitudVO();
        listaSolicitudes.clear();
        codigoCanalAtencion = null;
        this.mostrarListaSolicitudes = false;
    }
    
    /**
     * Método que toma los parámetros introducidos en el formulario (si los hay)
     * y realiza la consulta de las solicitudes.
     */
    public void buscarSolicitudes(){
        try {
            if(getRolUsuario() > 2){
                UsuarioVO usuarioVO = (UsuarioVO) getSesion().getAttribute("usuario");
                buscarSolicitudVO.setCodigoUsuario(usuarioVO.getCodigoUsuario());
            }
            this.listaSolicitudes = objetoPqrbo.obtenerSolicitudesPorFiltro(buscarSolicitudVO);
            if(null != listaSolicitudes && !listaSolicitudes.isEmpty()){
                this.mostrarListaSolicitudes = true;
            }else{
                this.mostrarListaSolicitudes = false;
                String mensajeError = "No hay datos para mostrar";
                FacesContext.getCurrentInstance().addMessage("panelTablaBuscarSolicitud",
                    new FacesMessage(FacesMessage.SEVERITY_WARN, mensajeError, null));
            }
        } catch (Exception e) {
        }
    }
    
    //-------------------------------------------------------O
    //Métodos GET y SET para los atributos de la clase
    //-------------------------------------------------------O
    
    public BuscarSolicitudVO getBuscarSolicitudVO() {
        return buscarSolicitudVO;
    }

    public void setBuscarSolicitudVO(BuscarSolicitudVO buscarSolicitudVO) {
        this.buscarSolicitudVO = buscarSolicitudVO;
    }

    public List<SolicitudBuscarSolicitudVO> getListaSolicitudes() {
        return listaSolicitudes;
    }

    public void setListaSolicitudes(List<SolicitudBuscarSolicitudVO> listaSolicitudes) {
        this.listaSolicitudes = listaSolicitudes;
    }

    public boolean isMostrarListaSolicitudes() {
        return mostrarListaSolicitudes;
    }

    public void setMostrarListaSolicitudes(boolean mostrarListaSolicitudes) {
        this.mostrarListaSolicitudes = mostrarListaSolicitudes;
    }

    public String getCodigoCanalAtencion() {
        return codigoCanalAtencion;
    }

    public void setCodigoCanalAtencion(String codigoCanalAtencion) {
        this.codigoCanalAtencion = codigoCanalAtencion;
    }

    public List<SelectItem> getSelectCanalesAtencion() {
        return selectCanalesAtencion;
    }

    public void setSelectCanalesAtencion(List<SelectItem> selectCanalesAtencion) {
        this.selectCanalesAtencion = selectCanalesAtencion;
    }

    public String getCodigoGrupo() {
        return codigoGrupo;
    }

    public void setCodigoGrupo(String codigoGrupo) {
        this.codigoGrupo = codigoGrupo;
    }

    public List<SelectItem> getSelectGrupos() {
        return selectGrupos;
    }

    public void setSelectGrupos(List<SelectItem> selectGrupos) {
        this.selectGrupos = selectGrupos;
    }
    
    
    
    
}
