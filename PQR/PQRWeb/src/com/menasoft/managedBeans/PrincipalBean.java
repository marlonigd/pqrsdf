/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import co.com.microshif.negocio.PQRBO;
import co.com.microshif.VO.MenusVO;
import java.util.ArrayList;
import java.util.List;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpSession;
import org.apache.log4j.Logger;
import org.primefaces.model.DefaultStreamedContent;


/**
 *
 * @author USUARIO
 */
@ManagedBean
@SessionScoped
public class PrincipalBean extends BaseBean {

    /**
     * Creates a new instance of PricipalBean
     */
    private List<MenusVO> menus;
    private List<MenusVO> menusMatrizCentral;
    private PQRBO pqrBO;
    static Logger log = Logger.getLogger(PrincipalBean.class);
    private DefaultStreamedContent file2;

    public PrincipalBean() {
        super();
        this.pqrBO = new PQRBO();
        this.menus = new ArrayList<MenusVO>();
        this.menusMatrizCentral = new ArrayList<MenusVO>();
        this.llenarMenusPrueba();
    }

    private void llenarMenusPrueba() {

        try {
            //Se obtiene la sesión para tomar de ella los menús disponibles
            //para el usuario que inició la sesión
            HttpSession session = (HttpSession) FacesContext
                    .getCurrentInstance().getExternalContext().getSession(true);
            this.menus = (List<MenusVO>) session.getAttribute("menus");

            for (MenusVO menusVO : menus) {
                if(menusVO.isMostrar()){
                    menusMatrizCentral.add(menusVO);
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }

    }

//    public String navegar() {
//        String pagina = "";
//
//        switch () {
//            case :
//            default:
//        }
//
//        return null;
//
//    }

    @Override
    public void limpiarFormulario() {
    }

    public List<MenusVO> getMenus() {
        return menus;
    }

    public void setMenus(List<MenusVO> menus) {
        this.menus = menus;
    }

    public void navegacion() {
    }

    public DefaultStreamedContent getFile2() {
        return file2;
    }

    public void setFile2(DefaultStreamedContent file2) {
        this.file2 = file2;
    }

    public List<MenusVO> getMenusMatrizCentral() {
        return menusMatrizCentral;
    }

    public void setMenusMatrizCentral(List<MenusVO> menusMatrizCentral) {
        this.menusMatrizCentral = menusMatrizCentral;
    }
    
}
