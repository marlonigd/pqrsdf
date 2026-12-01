/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;



import co.com.microshif.VO.EstadoUsuarioVO;
import co.com.microshif.VO.GestionarUsuarioVO;
import co.com.microshif.negocio.PQRBO;
import java.util.ArrayList;
import java.util.List;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;
import org.primefaces.event.RowEditEvent;

/**
 *
 * @author diegof
 */
@ManagedBean
@SessionScoped
public class GestionarUsuarioBean {
    
    private PQRBO pqrBO;
    private GestionarUsuarioVO usuarioSeleccionado;
    private List<GestionarUsuarioVO> listaUsuarios;
    private List<EstadoUsuarioVO> listaEstadosUsuario;
    private List<SelectItem> selectEstadosUsuario;
    private String codigoNuevoEstadoSeleccionado;
    

    /**
     * Creates a new instance of GestionarUsuarioBean
     */
    public GestionarUsuarioBean() {
        //Se inicia el objeto PQRBO
        pqrBO = new PQRBO();
        //Se inicia la lista de usuarios a mostrar en pantalla
        usuarioSeleccionado=new GestionarUsuarioVO();
        //Se inicia la lista de estados obtenidos de base de datos
        listaEstadosUsuario = new ArrayList<EstadoUsuarioVO>();
        //Se inicia la lista de estados que se usará para mostrarlos en pantalla
        selectEstadosUsuario=new ArrayList<SelectItem>();
        //Se inicia el atributo que guardará el último código de estado seleccionado
        codigoNuevoEstadoSeleccionado = null;
        
        //Se llama al método que obtiene el listado de usuarios en base de datos
        llenarListaUsuarios();
        //Se llama al método que obtiene el listado de estados (que se pueden 
        //asignar a un usuario) en base de datos y los pone en la lista a mostrar
        //en pantalla
        llenarListaEstadosUsuario();
    }
    
    /**
     * Método privado que obtiene los usuarios almacenados en base de datos para
     * llenar la lista que se mostrará en pantalla
     */
    private void llenarListaUsuarios(){
        //Se llama al método de PQRBO que obtiene los usuarios en base de datos
        listaUsuarios = pqrBO.obtenerListaUsuariosGU();
    }
    
    /**
     * Método privado que obtiene todos los estados, que se pueden asignar 
     * a un usuario, almacenados en base de datos y los asigna al atributo
     * que los mostrará en pantalla
     */
    private void llenarListaEstadosUsuario(){
        //Se llama al método de PQRBO para obtener los estados en base de datos
        listaEstadosUsuario=pqrBO.obtenerEstadosUsuario();
        //Se llena la lista que se mostrará en pantalla
        for (EstadoUsuarioVO estadoUsuario : listaEstadosUsuario) {
            selectEstadosUsuario.add(new SelectItem(estadoUsuario.getCodigo(), estadoUsuario.getEstado()));
        }
    }
    
    /**
     * Método que actualiza el estado del usuario modificado en pantalla
     * 
     * @param eventoFilaEditada 
     */
    public void usuarioModificado(RowEditEvent eventoFilaEditada){
        this.usuarioSeleccionado = (GestionarUsuarioVO) eventoFilaEditada.getObject();
        if(null!=usuarioSeleccionado
                && null!=codigoNuevoEstadoSeleccionado 
                && !"".equals(codigoNuevoEstadoSeleccionado)){
            if(!codigoNuevoEstadoSeleccionado.equals(usuarioSeleccionado.getEstadoActual())){
                //Se llama al método que actualiza los datos del usuario en base de datos
                GestionarUsuarioVO usuarioActualizado = pqrBO.cambiarEstadoUsuario(usuarioSeleccionado.getCodigo());
                if(null != usuarioActualizado){
                    this.usuarioSeleccionado.setEstadoActual(usuarioActualizado.getEstadoActual());
                    this.usuarioSeleccionado.setDescEstadoActual(usuarioActualizado.getDescEstadoActual());
                    //Se llama al método que busca al usuario modificado en la lista
                    //de usuarios para actualizar también dichos datos
                    actualizarDatosUsuarioListaUsuarios();
                }
            }else{
                //El nuevo estado es igual al actual
                String mensajeError = "Debe seleccionar un estado diferente al actual";
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,mensajeError, null));
            }
        }
        
        //Se limpian los atributos usados en la actualización de los datos
        this.usuarioSeleccionado = null;
        this.codigoNuevoEstadoSeleccionado = null;
    }
    
    
    /**
     * Método que busca al usuario recibido como parámetro en la lista de usuarios
     * y mapea los nuevos datos
     * 
     * @param usuarioABuscar 
     */
    private void actualizarDatosUsuarioListaUsuarios() {
        for (GestionarUsuarioVO usuarioEnLista : listaUsuarios) {
            if(null!=usuarioEnLista){
                if( (null != usuarioEnLista.getDocIdentidad()
                     && usuarioEnLista.getDocIdentidad().equals(this.usuarioSeleccionado.getDocIdentidad()))
                     || (null != usuarioEnLista.getCodigo()
                     && usuarioEnLista.getCodigo().equals(this.usuarioSeleccionado.getCodigo()))
                        ){
                    usuarioEnLista.setEstadoActual(this.usuarioSeleccionado.getEstadoActual());
                    usuarioEnLista.setDescEstadoActual(this.usuarioSeleccionado.getDescEstadoActual());
                    usuarioEnLista.setNuevoEstado("");
                    usuarioEnLista.setDescNuevoEstado("");
                    break;
                }
                
            }
        }
    }
    
    
    /**
     * Método que se ejecuta cuando se cambia el estado del usuario seleccionado
     * 
     * @param e 
     */
    public void cambioEstado(ValueChangeEvent e){
        this.codigoNuevoEstadoSeleccionado = "";
        if(null != e && null != e.getNewValue()){
            this.codigoNuevoEstadoSeleccionado = e.getNewValue().toString();
        }
    }
    
    
    
    //-------------------------------------------------------O
    //Métodos GET y SET para los atributos de la clase
    //-------------------------------------------------------O

    public GestionarUsuarioVO getUsuarioSeleccionado() {
        return usuarioSeleccionado;
    }

    public void setUsuarioSeleccionado(GestionarUsuarioVO usuarioSeleccionado) {
        this.usuarioSeleccionado = usuarioSeleccionado;
    }

    public List<SelectItem> getSelectEstadosUsuario() {
        return selectEstadosUsuario;
    }

    public void setSelectEstadosUsuario(List<SelectItem> selectEstadosUsuario) {
        this.selectEstadosUsuario = selectEstadosUsuario;
    }

    public List<GestionarUsuarioVO> getListaUsuarios() {
        return listaUsuarios;
    }

    public void setListaUsuarios(List<GestionarUsuarioVO> listaUsuarios) {
        this.listaUsuarios = listaUsuarios;
    }

    public String getCodigoNuevoEstadoSeleccionado() {
        return codigoNuevoEstadoSeleccionado;
    }

    public void setCodigoNuevoEstadoSeleccionado(String codigoNuevoEstadoSeleccionado) {
        this.codigoNuevoEstadoSeleccionado = codigoNuevoEstadoSeleccionado;
    }
    
    
}
