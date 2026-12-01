/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import static co.com.microshif.managedBeans.PrincipalBean.log;
import co.com.microshif.reportes.GeneraReportes;
import co.com.microshif.util.PropertiesReader;
import co.com.microshif.VO.MenusVO;
import co.com.microshif.VO.UsuarioVO;
import java.io.InputStream;
import java.io.Serializable;
import java.text.CharacterIterator;
import java.text.StringCharacterIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpSession;
import org.primefaces.component.menuitem.MenuItem;
import org.primefaces.component.submenu.Submenu;
import org.primefaces.model.DefaultMenuModel;
import org.primefaces.model.MenuModel;
import org.primefaces.model.DefaultStreamedContent;

/**
 *
 * @author diegof
 */
@ManagedBean
@SessionScoped
public class BaseBean extends AbstractBaseBean {

    private boolean mostrarPoppup;
    private UsuarioVO usuarioVO;
    private String nombreUsuario;
    private MenuModel menu;
    private int rolUsuario;
    private HttpSession sesion;

    //-------------------------------------------------------O
    //Constructor
    //-------------------------------------------------------O
    public BaseBean() {
        usuarioVO = new UsuarioVO();
        menu = new DefaultMenuModel();
        this.armarMenu();

        sesion = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(true);
        if (null != sesion.getAttribute("rol")) {
            rolUsuario = (Integer) sesion.getAttribute("rol");
        }
    }

    //-------------------------------------------------------O
    //Métodos privados
    //-------------------------------------------------------O
    //-------------------------------------------------------O
    //Métodos públicos
    //-------------------------------------------------------O
    public String salir() {
        System.out.println("'''''''''Salieerr");
        FacesContext context = FacesContext.getCurrentInstance();

        ExternalContext externalContext = context.getExternalContext();
        Object session = externalContext.getSession(false);
        HttpSession httpSession = (HttpSession) session;
        httpSession.invalidate();
        return "salir";
    }

    @PostConstruct
    public void obtenerNombreUsuario() {
        sesion = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(true);

        UsuarioVO usuarioVO;
        usuarioVO = (UsuarioVO) sesion.getAttribute("usuario");
        if (usuarioVO != null) {
            nombreUsuario = usuarioVO.getNombreUsuario();
        }
    }

    public void armarMenu() {
        HttpSession session = (HttpSession) FacesContext
                .getCurrentInstance().getExternalContext().getSession(true);
        List<MenusVO> menus = (List<MenusVO>) session.getAttribute("menus");

        if (menus != null && !menus.isEmpty()) {

            MenuModel model = new DefaultMenuModel();

            Submenu submenu = new Submenu();
            //Submenu submenu2 = new Submenu();
            submenu.setLabel("Menus Usuario");
            //submenu2.setLabel("Submenu2");
            for (MenusVO menu : menus) {
                MenuItem item = new MenuItem();
                item.setValue(menu.getDescripcionMenu());
                item.setTitle(menu.getDescripcionMenu());
                item.setUrl(menu.getUrlMenu());
                submenu.getChildren().add(item);
                //submenu2.getChildren().add(item1);
                //submenu2.getChildren().add(item2);
                model.addSubmenu(submenu);
            }
            //model.addSubmenu(submenu2);
            this.setMenu(model);
        }

    }

    protected void registrarBean(String nombreBean) {
        //Se obtiene la lista de beans creados durante la navegación
        ArrayList<String> beansCreados = (ArrayList<String>) sesion.getAttribute("beansCreados");
        if (beansCreados == null) {
            //Si la lista está vacía se crea
            beansCreados = new ArrayList<String>();
        }

        //Si el nombre obtenido es diferente de "", entonces éste se adhiere
        //a la lista de beans por los que el usuario ha navegado
        if (null != nombreBean && !"".equals(nombreBean) && !beansCreados.contains(nombreBean)) {
            beansCreados.add(nombreBean);
            //Se actualiza la lista de beans en sesión
            sesion.setAttribute("beansCreados", beansCreados);
        }
        sesion.setAttribute("beansCreados", beansCreados);
    }

    /**
     * Método toma los beans creados durante la navegación en la aplicación para
     * limpiar los formularios en los que son usados.
     */
    public void limpiarSesion() {
        //Se obtiene la lista de beans creados durante la navegación
        ArrayList<String> beansCreados = (ArrayList<String>) getSesion().getAttribute("beansCreados");

        //Se la lista de beans por los que el usuario ha navegado tiene elementos
        //se buscan dichos beans en el mapa de sesión
        if (null != beansCreados && !beansCreados.isEmpty()) {
            //Se obtiene el mapa de sesión
            Map<String, Object> mapaSesion = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();
            //Se recorre la lista de beans visitados por el usuario
            for (String beanEnLista : beansCreados) {
                //Se busca el nombre del bean en el mapa de sesión y se ejecuta 
                //el método limpiarFormulario de éste para asegurar que en
                //la próxima visita a la pantalla no aparezcan datos "pegados"
                BaseBean objetoBean = (BaseBean) mapaSesion.get(beanEnLista);
                objetoBean.limpiarFormulario();
            }
            //FacesContext.getCurrentInstance().getExternalContext().getSessionMap().remove(beanARemover);
        }
    }

    /**
     * Método que genera el ticket para una solicitud registrada
     */
    public DefaultStreamedContent generarReporteTicket() {
        DefaultStreamedContent archivoTicket = null;
        try {
            PropertiesReader pr = new PropertiesReader("co.com.microshif.util.recursos");
            GeneraReportes greportes = new GeneraReportes();
            Map<String, Object> parametros = new HashMap<String, Object>();
            String nombreReporte = pr.getProperty("reporteTicketSinRespuesta");
            InputStream is = greportes.generarReportePdfconParametros(nombreReporte, parametros);
            archivoTicket = new DefaultStreamedContent(is, "application/pdf", "reporte.pdf");
        } catch (Exception ex) {
            log.error("Se produjo un error al generar ticket para la solicitud registrada", ex);
        } finally {
            return archivoTicket;
        }
    }

    public String generarReporteTicketHtml() {
        String reporteHTML = null;
        try {
            PropertiesReader pr = new PropertiesReader("co.com.microshif.util.recursos");
            GeneraReportes greportes = new GeneraReportes();
            Map<String, Object> parametros = new HashMap<String, Object>();
            String nombreReporte = pr.getProperty("reporteTicketSinRespuesta");
            reporteHTML = greportes.generarReporteHtmlConParametros(nombreReporte, parametros);
        } catch (Exception ex) {
            log.error("Se produjo un error al generar ticket para la solicitud registrada", ex);
        } finally {
            return reporteHTML;
        }
    }

    protected static String forHTML(String aText) {
        final StringBuilder result = new StringBuilder();
        final StringCharacterIterator iterator = new StringCharacterIterator(aText);
        char character = iterator.current();
        while (character != CharacterIterator.DONE) {
            if (character == '<') {
                result.append("&lt;");
            } else if (character == '>') {
                result.append("&gt;");
            } else if (character == '&') {
                result.append("&amp;");
            } else if (character == '\"') {
                result.append("&quot;");
            } else if (character == '\t') {
                addCharEntity(9, result);
            } else if (character == '!') {
                addCharEntity(33, result);
            } else if (character == '#') {
                addCharEntity(35, result);
            } else if (character == '$') {
                addCharEntity(36, result);
            } else if (character == '%') {
                addCharEntity(37, result);
            } else if (character == '\'') {
                addCharEntity(39, result);
            } else if (character == '(') {
                addCharEntity(40, result);
            } else if (character == ')') {
                addCharEntity(41, result);
            } else if (character == '*') {
                addCharEntity(42, result);
            } else if (character == '+') {
                addCharEntity(43, result);
            } else if (character == ',') {
                addCharEntity(44, result);
            } else if (character == '-') {
                addCharEntity(45, result);
            } else if (character == '.') {
                addCharEntity(46, result);
            } else if (character == '/') {
                addCharEntity(47, result);
            } else if (character == ':') {
                addCharEntity(58, result);
            } else if (character == ';') {
                addCharEntity(59, result);
            } else if (character == '=') {
                addCharEntity(61, result);
            } else if (character == '?') {
                addCharEntity(63, result);
            } else if (character == '@') {
                addCharEntity(64, result);
            } else if (character == '[') {
                addCharEntity(91, result);
            } else if (character == '\\') {
                addCharEntity(92, result);
            } else if (character == ']') {
                addCharEntity(93, result);
            } else if (character == '^') {
                addCharEntity(94, result);
            } else if (character == '_') {
                addCharEntity(95, result);
            } else if (character == '`') {
                addCharEntity(96, result);
            } else if (character == '{') {
                addCharEntity(123, result);
            } else if (character == '|') {
                addCharEntity(124, result);
            } else if (character == '}') {
                addCharEntity(125, result);
            } else if (character == '~') {
                addCharEntity(126, result);
            } else {
                //the char is not a special one
                //add it to the result as is
                result.append(character);
            }
            character = iterator.next();
        }
        return result.toString();
    }

    private static void addCharEntity(Integer aIdx, StringBuilder aBuilder) {
        String padding = "";
        if (aIdx <= 9) {
            padding = "00";
        } else if (aIdx <= 99) {
            padding = "0";
        } else {
            //no prefix
        }
        String number = padding + aIdx.toString();
        aBuilder.append("&#" + number + ";");
    
	}

    @Override
    public void limpiarFormulario() {
    }

    /**
     * Función que comprueba su el texto recibido es diferente de nulo y vacío.
     *
     * @param datoCampo
     * @return
     */
    protected boolean campoStringValido(String datoCampo) {
        if (datoCampo != null
                && !"".equals(datoCampo.trim())
                && !"".equals(datoCampo.replaceAll("\\s", ""))) {
            return true;
        }
        return false;
    }

    public String inicio() {
        System.out.println("'''''''''A inicio");
        limpiarSesion();
        return "inicio";
  }

    public String regresar() {
        return "inicio";
    }
    
    /**
     * Método que pone los ceros necesarios al número de la cuenta para que 
     * éste tenga un tamaño de 6 caracteres.
     * 
     * 
     * @param numeroCuenta El número de la cuenta a rellenar
     * @return La cuenta con seis caracteres
     */
    protected String ponerCerosANumCuenta(String numeroCuenta){
        String complementoCero = "";
        for (int i = 0; i < (6 - numeroCuenta.length()); i++) {
            complementoCero += "0";
        }
        return complementoCero + numeroCuenta;
    }
    
    /**
     * Método que retorna el bean identificado con el nombre recibido como
     * parámetro
     * 
     * @param nombre Nombre del bean a obtener
     * @return Bean obtenido del contexto
     */
    protected Object obtenerBean(String nombre) {
        return FacesContext.getCurrentInstance().getExternalContext().getSessionMap().get(nombre);
    }

    //-------------------------------------------------------O
    //Métodos GET y SET para los atributos de la clase
    //-------------------------------------------------------O
    public boolean isMostrarPoppup() {
        return mostrarPoppup;
    }

    public void setMostrarPoppup(boolean mostrarPoppup) {
        this.mostrarPoppup = mostrarPoppup;
    }

    public UsuarioVO getUsuarioVO() {
        return usuarioVO;
    }

    public void setUsuarioVO(UsuarioVO usuarioVO) {
        this.usuarioVO = usuarioVO;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public MenuModel getMenu() {
        return menu;
    }

    public void setMenu(MenuModel menu) {
        this.menu = menu;
    }

    public int getRolUsuario() {
        sesion = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(true);
        rolUsuario = (Integer) sesion.getAttribute("rol");
        return rolUsuario;
    }

    public void setRolUsuario(int rolUsuario) {
        this.rolUsuario = rolUsuario;
    }

    public HttpSession getSesion() {
        sesion = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(true);
        return sesion;
    }

    public void setSesion(HttpSession sesion) {
        this.sesion = sesion;
    }
}
