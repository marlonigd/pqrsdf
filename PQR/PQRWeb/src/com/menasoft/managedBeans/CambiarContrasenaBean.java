/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import co.com.microshif.negocio.PQRBO;
import co.com.microshif.VO.EstadoOperacionVO;
import co.com.microshif.VO.UsuarioVO;
import co.com.microshif.VO.UsuariosVO;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpSession;

/**
 *
 * @author HOME
 */
@ManagedBean
@SessionScoped
public class CambiarContrasenaBean extends BaseBean{
    
    private String contrasenaAnterior;
    private String contrasenaNueva;
    private String contrasenaNuevaRepetida;
    private String codigoUsuario;
    private PQRBO objetoPqrbo;

    /**
     * Creates a new instance of CambiarContrasenaBean
     */
    public CambiarContrasenaBean() {
        //Se obtienen los datos del usuario que inició la sesión
        codigoUsuario = obtenerCodigoUsuarioSesion();
        contrasenaAnterior = "";
        contrasenaNueva = "";
        //Se inicia el objeto PQRBO
        objetoPqrbo = new PQRBO();
        
        //Se establece el atributo en sesión con el nombre de este bean para que
        //sea eliminado al navegar a otra opción del menú
        registrarBean("cambiarContrasenaBean");
    }
    
    /**
     * Método que obtiene el código del usuario que está usando la sesión
     * 
     * @return 
     */
    private String obtenerCodigoUsuarioSesion(){
        String codigoUsuario = null;
        HttpSession session;
        session = getSesion();
        UsuarioVO usuarioVO;
        usuarioVO = (UsuarioVO) session.getAttribute("usuario");
        if (usuarioVO != null) {
            codigoUsuario = usuarioVO.getCodigoUsuario();
        }
        return codigoUsuario;
    }
    
    /**
     * Método que realiza el cambio de contraseña
     */
    public void cambiarContrasena(){
        //1. Verifica que la contraseña nueva coincida con su confirmación
        if(!contrasenaNueva.equals(contrasenaNuevaRepetida)){
            //El nuevo estado es igual al actual
            String mensajeError = "La nueva contraseña y su confiramción son diferentes";
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,mensajeError, null));
            
            contrasenaNueva = "";
            contrasenaNuevaRepetida = "";
            
            return;
        }
        //2. Si las contraseñas coinciden, se asignan las contraseñas al objeto
        //que se enviará al método que realizará el cambio
        UsuariosVO usuarioCambioContrasena = new UsuariosVO();
        usuarioCambioContrasena.setCodigo(codigoUsuario);
        usuarioCambioContrasena.setClaveAnterior(contrasenaAnterior);
        usuarioCambioContrasena.setClave(contrasenaNueva);
        
        EstadoOperacionVO operacionRealizada = objetoPqrbo.cambiarClaveUsuario(usuarioCambioContrasena);
        if(null != operacionRealizada){
            String mensaje = operacionRealizada.getMensaje();
            if(operacionRealizada.getCodigoResultado() == 1){
                //Si el código de resultado es 1, entonces se cambió la contraseña
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,mensaje, null));
            }else{
                //Se presentó un error
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,mensaje, null));
            }
        }
        
        //Se limpian los campos en el formulario
        contrasenaAnterior = "";
        contrasenaNueva = "";
        contrasenaNuevaRepetida = "";
    }
    
    @Override
    public void limpiarFormulario() {
        contrasenaAnterior = "";
        contrasenaNueva = "";
        contrasenaNuevaRepetida = "";
    }
    
    
    
    //-------------------------------------------------------O
    //Métodos GET y SET para los atributos de la clase
    //-------------------------------------------------------O
    
    public String getContrasenaAnterior() {
        return contrasenaAnterior;
    }

    public void setContrasenaAnterior(String contrasenaAnterior) {
        this.contrasenaAnterior = contrasenaAnterior;
    }

    public String getContrasenaNueva() {
        return contrasenaNueva;
    }

    public void setContrasenaNueva(String contrasenaNueva) {
        this.contrasenaNueva = contrasenaNueva;
    }

    public String getContrasenaNuevaRepetida() {
        return contrasenaNuevaRepetida;
    }

    public void setContrasenaNuevaRepetida(String contrasenaNuevaRepetida) {
        this.contrasenaNuevaRepetida = contrasenaNuevaRepetida;
    }
}
