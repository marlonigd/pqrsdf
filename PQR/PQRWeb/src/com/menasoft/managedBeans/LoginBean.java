/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import co.com.microshif.negocio.PQRBO;
import co.com.microshif.VO.MenusVO;
import co.com.microshif.VO.UsuarioVO;
import co.com.microshif.VO.EstadoOperacionVO;
import java.util.List;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import org.primefaces.component.menuitem.MenuItem;
import org.primefaces.model.DefaultMenuModel;
import org.primefaces.model.MenuModel;

/**
 *
 * @author diegof
 */
@ManagedBean
@SessionScoped
public class LoginBean extends BaseBean {

    private boolean mostrarPanelRecordarConstrasena;
    PQRBO pqrBO;
    private boolean logueado;
    private String btnLogin = "btnLogin";
    private MenuModel model;

    public LoginBean() {
        super();
        pqrBO = new PQRBO();
    }

    /**
     * Método que valida el ingreso de un usuario al sistema. si se confirman
     * las credenciales, se obtiene la informacion adicional y el rol y se
     * guarda en las sesion, luego se redirije a una pantalla dependiendo del
     * rol. si no se valida el usuario se muestra un mensaje.
     *
     * @return
     */
    public String validarUsuario() {
        UsuarioVO usuario;
        String paginaACargar = null;
        boolean usuarioValido = false;
        int rol = 0;
        FacesContext context = FacesContext.getCurrentInstance();

        usuarioValido = pqrBO.validarUsuario(this.getUsuarioVO().getCodigoUsuario(), this.getUsuarioVO().getContrasenaUsuario());
        if (usuarioValido) {
            //Se obtienen los datos del usuario de la base de datos
            //De los datos obtenidos se toman sólo los necesarios
            usuario = pqrBO.obtenerUsuarioPorCodigo(this.getUsuarioVO().getCodigoUsuario());

            UsuarioVO usuarioVO = getUsuarioVO();
            usuarioVO.setNombreUsuario(usuario.getNombreUsuario());
            usuarioVO.setCodigoUsuario(usuario.getCodigoUsuario());
            usuarioVO.setActivo(usuario.isActivo());
            usuarioVO.setCedula(usuario.getCedula());
            usuarioVO.setEmail(usuario.getEmail());
            usuarioVO.setRolDescripcion(usuario.getRolDescripcion());
            usuarioVO.setEsOperador(usuario.getEsOperador());
            usuarioVO.setCanal(usuario.getCanal());
            usuarioVO.setGrupoTecnicos(usuario.getGrupoTecnicos());

            //valid si el usuario obtenido esta activo
            if (!usuarioVO.isActivo()) {
                FacesMessage error = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", usuarioVO.getNombreUsuario() + " no está activo en el sistema");
                FacesContext.getCurrentInstance().addMessage("error", error);
            } else {
                //Se consulta el rol del usuario a partir de su código
                rol = pqrBO.obtenerRolUsuario(usuario.getCodigoUsuario());
                if (rol < 0) {
                    rol = 0;
                }
                usuarioVO.setRol(rol);

                //Dependiendo del rol, la pantalla inicial que verá el usuario
                //cambiará:
                switch (rol) {
                    case 1:
                        //PIII: Acceso total
                        paginaACargar = "principalView";
                        break;
                    case 2:
                        //TÉCNICO RECEPTOR: Crea PQRs
                        paginaACargar = "principalView";
                        break;
                    case 3:
                        //TÉCNICO EJECUTOR: Atiende PQRs
                        //Lo primero que verá serán las alertas
                        paginaACargar = "alertasView";
                        break;
                    case 4:
                        //TÉCNICO CAMPO: Atiende requerimientos técnicos
                        //en una PQR (es asignado por el técnico ejecutor)
                        //Lo primero que verá serán las alertas
                        paginaACargar = "alertasView";
                        break;
                    case 5:
                        //RESPONSABLE: Da trámite a los requerimientos de los tecnicos ejecutores en trabajo de campo
                        //Lo primero que verá serán las alertas
                        paginaACargar = "alertasView";
                        break;
                    case 6:
                        //TÉCNICO JURÍDICO: Atiende requerimientos jurídicos
                        //en una PQR (es asignado por el técnico ejecutor)
                        //Lo primero que verá serán las alertas
                        paginaACargar = "alertasView";
                        break;
                }

                //Se obtienen los menús que podrá ver el usuario que inició sesión
                this.cargarMenu();

                //Se establecen en sesión algunos atributos
                getSesion().setAttribute("usuario", usuarioVO);
                getSesion().setAttribute("nombre", usuarioVO.getNombreUsuario());
                getSesion().setAttribute("rol", rol);
                getSesion().setAttribute("correo", usuarioVO.getEmail());
                getSesion().setAttribute("cedula", usuarioVO.getCedula());
                getSesion().setAttribute("esOperador", usuarioVO.getEsOperador());
                getSesion().setAttribute("canal", usuarioVO.getCanal());
                //Se establece el nombre del usuario en el mensaje de bienvenida
                context.addMessage(null, new FacesMessage("Bienvenido ", usuario.getNombreUsuario()));

            }
        } else {
            FacesMessage error = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Contraseña o nombre de usuario inválido");
            FacesContext.getCurrentInstance().addMessage("error", error);
        }

        return paginaACargar;
    }

    /**
     * Método que obtiene los menús que verá el usuario que inició la sesión.
     */
    public void cargarMenu() {
        List<MenusVO> menus = null;
        //Se obtienen los menús para el usuario
        if (null != getUsuarioVO().getEsOperador()
                && getUsuarioVO().getEsOperador().equalsIgnoreCase("s")
                && null != getUsuarioVO().getCanal()) {
            //Si el usuario es operador las opciones del menú se obtienen
            //con relación al canal
            menus = pqrBO.obtenerMenusCanal(Integer.parseInt(getUsuarioVO().getCanal()));
        } else {
            menus = pqrBO.obtenerMenusUsuario(this.getUsuarioVO().getCodigoUsuario());
        }

        if (null != menus && !menus.isEmpty()) {
            //Si se obtienen menús, se arma el cuerpo de la URL absoluta
            HttpServletRequest extRequest = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
            //Se obtienen los atributos del request del contexto para armar la URL
            String esquema = extRequest.getScheme();
            String servidor = extRequest.getServerName();
            int puerto = extRequest.getServerPort();
            String rutaOrigen = extRequest.getContextPath();
            String rutaServlet = extRequest.getServletPath();

            String urlAbsoluta = esquema + "://" + servidor + ":" + puerto + rutaOrigen + rutaServlet + "/";
            //El String armado se guarda en sesión
            getSesion().setAttribute("urlAbsoluta", urlAbsoluta);


            model = new DefaultMenuModel();

            //A cada uno de los elementos obtenidos (opción de menú) se adhiere
            //el String armado, para que no se presenten problemas de navegación
            //entre opciones cuando no se hace desde la pantalla principal
            for (MenusVO menusVO : menus) {
                String urlCompleta = urlAbsoluta + menusVO.getUrlMenu();
                menusVO.setUrlMenu(urlCompleta);

                MenuItem botonMenu = new MenuItem();
                botonMenu.setValue(menusVO.getDescripcionMenu());
                botonMenu.setUrl(menusVO.getUrlMenu());
                botonMenu.setId("opcion_" + menusVO.getOpcionMenu());
                botonMenu.setOnclick("limpiarSesion()");

                model.addMenuItem(botonMenu);
            }
            //Se establece el menú de opciones para el usuario en un atributo
            //de la sesión
            getSesion().setAttribute("menus", menus);

        }
    }

    @Override
    public void limpiarFormulario() {
    }

    /**
     *
     */
    public void recuperarContrasena() {
        System.out.println("ENTRO PANEL");
        mostrarPanelRecordarConstrasena = true;

        EstadoOperacionVO estadoOperacionVO = pqrBO.buscarUsuarioPorCorreo(this.getUsuarioVO().getEmail());
        
        if (estadoOperacionVO != null && estadoOperacionVO.getCodigoResultado()!=0) {
            FacesMessage error = new FacesMessage(FacesMessage.SEVERITY_INFO, "Enviado", " Revise su bandeja de entrada");
            FacesContext.getCurrentInstance().addMessage("error", error);
        } else {
            FacesMessage error = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", " usuario inválido");
            FacesContext.getCurrentInstance().addMessage("error", error);
        }
    }

    public boolean isMostrarPanelRecordarConstrasena() {
        return mostrarPanelRecordarConstrasena;
    }

    public void setMostrarPanelRecordarConstrasena(boolean mostrarPanelRecordarConstrasena) {
        this.mostrarPanelRecordarConstrasena = mostrarPanelRecordarConstrasena;
    }

    public String getBtnLogin() {
        return btnLogin;
    }

    public void setBtnLogin(String btnLogin) {
        this.btnLogin = btnLogin;
    }

    public MenuModel getModel() {
        return model;
    }

    public void setModel(MenuModel model) {
        this.model = model;
    }
}
