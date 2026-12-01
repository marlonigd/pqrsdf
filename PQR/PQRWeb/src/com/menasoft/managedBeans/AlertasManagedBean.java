/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import co.com.microshif.negocio.PQRBO;
import co.com.microshif.VO.AlertasVO;
import co.com.microshif.VO.UsuarioVO;
import co.com.microshif.VO.VerAlertasVO;
import co.com.microshif.VO.VerificarAlertasVO;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpSession;
import org.primefaces.event.ToggleEvent;


/**
 *
 * @author DiegoEldiego
 */
@ManagedBean
@SessionScoped
public class AlertasManagedBean extends BaseBean {

    private final String ID_ALERTA_GRAVE = "G";
    private final String ID_ALERTA_MEDIA = "M";
    private final String ID_ALERTA_LEVE = "L";
    private final String ID_ALERTA_TERMINADA = "T";
    
    
    private final String TITULO_ALERTA_GRAVE = "GRAVE";
    private final String TITULO_ALERTA_MEDIA = "MEDIA";
    private final String TITULO_ALERTA_LEVE = "LEVE";
    private final String TITULO_ALERTA_TODAS = "TODAS";
    
    private AlertasVO alertaVO;
    
    private List<AlertasVO> listaAlertas;
    private List<AlertasVO> listaAlertasGrave;
    private List<AlertasVO> listaAlertasMedia;
    private List<AlertasVO> listaAlertasLeve;
    private List<AlertasVO> listaAlertasTerminada;
    private List<AlertasVO> listaAlertasActual;
    private List<AlertasVO> listaAlertasTotal;
    
    private int cantidadAlertasGrave;
    private int cantidadAlertasMedia;
    private int cantidadAlertasLeve;
    private int cantidadAlertasTerminada;
    private int cantidadTotalAlertas;
    
    private PQRBO objetoPqrbo;
    
    private List<VerificarAlertasVO> listaVerificarAlertas;
    private List<VerAlertasVO> listaVerAlerta;
    private String tituloAlertasGraves;
    
    private String idPQRAEditar;

    /**
     * Creates a new instance of AlertasManagedBean
     */
    public AlertasManagedBean() {
        //Se inician las listas de alertas que se mostrarán en pantalla
        listaAlertas = new ArrayList<AlertasVO>();
        listaAlertasGrave = new ArrayList<AlertasVO>();
        listaAlertasMedia = new ArrayList<AlertasVO>();
        listaAlertasLeve = new ArrayList<AlertasVO>();
        listaAlertasTerminada = new ArrayList<AlertasVO>();
        listaAlertasActual = new ArrayList<AlertasVO>();
        listaAlertasTotal = new ArrayList<AlertasVO>();
        //Se inician los contadores de alerta para cada nivel
        cantidadAlertasGrave = 0;
        cantidadAlertasMedia = 0;
        cantidadAlertasLeve = 0;
        cantidadAlertasTerminada = 0;
        cantidadTotalAlertas = 0;
        //Se inicia la lista de información de cantidad de alertas por nivel:
        //Esto se usará para llenar las filas de las que se desplegarán las alertas
        //para cada nivel
        listaVerificarAlertas = new ArrayList<VerificarAlertasVO>();
        //Se inicia el objeto BO
        objetoPqrbo = new PQRBO();
        
        idPQRAEditar = null;
        
        //---Se inicia la obtención de alertas:
        //se actualiza la lista de alertas corriendo el procedimiento almacenado que llena la tabla
        this.actualizarAlertas();
        //1. Se obtienen las alertas por nivel
        llenarListasAlertaNiveles();
        //2. Se llena el VO que se mostrará en pantalla con la información de la
        //cantidad de alertas por nivel
        llenarListaVerificacionAlertas();
        //3. Por defecto como listado de alertas a mostrar se deja el total de alertas
        listaAlertasActual = listaAlertasTotal;
        listaVerAlerta = new ArrayList<VerAlertasVO>();
    }
    
    /**
     * Método que obtiene la lista de alertas para cada nivel
     */
    private void llenarListasAlertaNiveles(){
        //Se obtiene el código del usuario
        String codigoUsuario = obtenerCodigoUsuarioSesion();
        if(null != codigoUsuario && !"".equals(codigoUsuario)){
            //Se obtienen las alertas de nivel GRAVE
            listaAlertasGrave = objetoPqrbo.obtenerAlertasPorNivelyUsuario(ID_ALERTA_GRAVE, codigoUsuario);
            //Se obtienen las alertas de nivel MEDIA
            listaAlertasMedia = objetoPqrbo.obtenerAlertasPorNivelyUsuario(ID_ALERTA_MEDIA, codigoUsuario);
            //Se obtienen las alertas de nivel LEVE
            listaAlertasLeve = objetoPqrbo.obtenerAlertasPorNivelyUsuario(ID_ALERTA_LEVE, codigoUsuario);
            //Se obtienen las alertas de nivel TERMINADA
            listaAlertasTerminada = objetoPqrbo.obtenerAlertasPorNivelyUsuario(ID_ALERTA_TERMINADA, codigoUsuario);
        }
    }
    
    /**
     * Método que obtiene el código del usuario que está usando la sesión
     * 
     * @return 
     */
    private String obtenerCodigoUsuarioSesion(){
        String codigoUsuario = null;
        UsuarioVO usuarioVO;
        usuarioVO = (UsuarioVO) getSesion().getAttribute("usuario");
        if (usuarioVO != null) {
            codigoUsuario = usuarioVO.getCodigoUsuario();
        }
        return codigoUsuario;
    }
    
    /**
     * Método que calcula la cantidad de alertas para cada nivel con el fin de
     * mostrar dicha información en las filas de la tabla de alertas del formulario
     */
    private void llenarListaVerificacionAlertas(){
        VerificarAlertasVO voGraves = new VerificarAlertasVO();
        voGraves.setTituloTipo(TITULO_ALERTA_GRAVE);
        voGraves.setNombreImagen("Alerta Roja");
        if(null!=listaAlertasGrave && !listaAlertasGrave.isEmpty()){
            cantidadAlertasGrave = listaAlertasGrave.size();
            voGraves.setCantidad(cantidadAlertasGrave);
            cantidadTotalAlertas += cantidadAlertasGrave;
            listaAlertasTotal.addAll(listaAlertasGrave);
        }
        VerificarAlertasVO voMedias = new VerificarAlertasVO();
        voMedias.setTituloTipo(TITULO_ALERTA_MEDIA);
        voMedias.setNombreImagen("Alerta Naranja");
        if(null!=listaAlertasMedia && !listaAlertasMedia.isEmpty()){
            cantidadAlertasMedia = listaAlertasMedia.size();
            voMedias.setCantidad(cantidadAlertasMedia);
            cantidadTotalAlertas += cantidadAlertasMedia;
            listaAlertasTotal.addAll(listaAlertasMedia);
        }
        VerificarAlertasVO voLeves = new VerificarAlertasVO();
        voLeves.setTituloTipo(TITULO_ALERTA_LEVE);
        voLeves.setNombreImagen("Alerta Verde");
        if(null!=listaAlertasLeve && !listaAlertasLeve.isEmpty()){
            cantidadAlertasLeve = listaAlertasLeve.size();
            voLeves.setCantidad(cantidadAlertasLeve);
            cantidadTotalAlertas += cantidadAlertasLeve;
            listaAlertasTotal.addAll(listaAlertasLeve);
        }
        
        if(null!=listaAlertasTerminada && !listaAlertasTerminada.isEmpty()){
            cantidadAlertasTerminada = listaAlertasTerminada.size();
            cantidadTotalAlertas += cantidadAlertasTerminada;
            listaAlertasTotal.addAll(listaAlertasTerminada);
        }
        //Se llena la fila del total de alertas
        VerificarAlertasVO voTodas = new VerificarAlertasVO();
        voTodas.setTituloTipo(TITULO_ALERTA_TODAS);
        voTodas.setNombreImagen("Alerta Azul");
        voTodas.setCantidad(cantidadTotalAlertas);
        //Se adhieren las filas para cada nivel a la lista que se mostrará en pantalla
        listaVerificarAlertas.add(voGraves);
        listaVerificarAlertas.add(voMedias);
        listaVerificarAlertas.add(voLeves);
        listaVerificarAlertas.add(voTodas);
    }
    
    /**
     * Método que se ejecuta cuando se hace clic en una de las filas de la tabla
     * para mostrar sus respectivas alertas
     * 
     * @param event 
     */
    public void cambioFilaSeleccionada(ToggleEvent event){
        VerificarAlertasVO filaSeleccionada = (VerificarAlertasVO) event.getData();
        String tituloFilaSeleccionada = filaSeleccionada.getTituloTipo();
        if(TITULO_ALERTA_GRAVE.equals(tituloFilaSeleccionada)){
            listaAlertasActual = listaAlertasGrave;
        }else if(TITULO_ALERTA_MEDIA.equals(tituloFilaSeleccionada)){
            listaAlertasActual = listaAlertasMedia;
        }else if(TITULO_ALERTA_LEVE.equals(tituloFilaSeleccionada)){
            listaAlertasActual = listaAlertasLeve;
        }else if(TITULO_ALERTA_TODAS.equals(tituloFilaSeleccionada)){
            listaAlertasActual = listaAlertasTotal;
        }
    }
    
    
    public void obtenerDatos(ToggleEvent event) {
        System.out.println("ETNNRNTRON");
        listaAlertas = new ArrayList<AlertasVO>();
        for (int i = 0; i < 3; i++) {
            AlertasVO alertasVO = new AlertasVO();
            alertasVO.setDescripcion("Descripcion " + i);
            alertasVO.setFecha(new Date());
            alertasVO.setNivel("Grave");
            alertasVO.setTitulo("ALERTA TITULO " + i);
            listaAlertas.add(alertasVO);
        }
        tituloAlertasGraves = "Alertas Graves " + listaAlertas.size();
        FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, event.getComponent().getId() + " toggled", "Status:" + event.getVisibility().name());
        addMessage(message);
    }

    private void addMessage(FacesMessage message) {
        FacesContext.getCurrentInstance().addMessage(null, message);
    }
    
    
    /**
     * Método que guarda en sesión el ID del proceso seleccionado por el técnico
     * para mostrar su detalle.
     */
    public String clicEnBotonDetalle() {
        HttpSession session = getSesion();
        String idAnterior = (String) getSesion().getAttribute("idPQRSeleccionada");
        session.setAttribute("idPQRSeleccionada", idPQRAEditar);
        
        if(null != idAnterior && !idAnterior.equals(idPQRAEditar)){
            //Se borran del mapa de sesiones los bean del detalle para volver 
            //a invocar sus constructores
            FacesContext.getCurrentInstance().getExternalContext().getSessionMap().remove("detalleSolicitudBean");
            FacesContext.getCurrentInstance().getExternalContext().getSessionMap().remove("detalleSolicitudSoportesBean");
            HttpSession sesion = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(true);
            sesion.setAttribute("errorSolicitudSeleccionada",null);
            
            /*
            //Si se obtiene el bean de la sesión se llama al método que invoca a los
            //métodos que vuelven a cargar los datos en pantalla
            beanPQR = (PRBean) obtenerBean("detalleSolicitudBean");
            if(null != beanPQR){
                //Si ya se ha iniciado el Bean de PQRVerbal, entonces sólo hay que
                //cambiar los datos en pantalla
                String respuestaPRBean = beanPQR.iniciarPantalla();
                if(respuestaPRBean.equalsIgnoreCase("error")){
                    FacesContext.getCurrentInstance().addMessage(null, 
                                    new FacesMessage(FacesMessage.SEVERITY_ERROR, 
                                    "No se encontró información para la PQR seleccionada", null));
                    return null;
                }
            }
            */
        }else if(null != idAnterior && idAnterior.equals(idPQRAEditar)){
            HttpSession sesion = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(true);
            String mensajeError = (String) sesion.getAttribute("errorSolicitudSeleccionada");
            if(mensajeError != null){
                FacesContext.getCurrentInstance().addMessage("panelAlertasUsuario",
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
                return null;
            }
        }
        
        return "detallePQR";
    }
    
    public void mostrarErrorSolicitud(){
        FacesContext.getCurrentInstance().addMessage(null, 
                                    new FacesMessage(FacesMessage.SEVERITY_ERROR, 
                                    "No se encontró información para la PQR seleccionada", null));
    }
    
   /**
    * metodo privado que corre el procedimiento almacenado que llena la tabla de alertas. 
    */
    private void actualizarAlertas(){
        objetoPqrbo.actualizarAlertas();
    }
    
    
    @Override
    public void limpiarFormulario() {
    }
    
    //-------------------------------------------------------O
    //Métodos GET y SET para los atributos de la clase
    //-------------------------------------------------------O

    public AlertasVO getAlertaVO() {
        return alertaVO;
    }

    public void setAlertaVO(AlertasVO alertaVO) {
        this.alertaVO = alertaVO;
    }

    public List<AlertasVO> getListaAlertas() {
        return listaAlertas;
    }

    public void setListaAlertas(List<AlertasVO> listaAlertas) {
        this.listaAlertas = listaAlertas;
    }

    public String getTituloAlertasGraves() {
        return tituloAlertasGraves;
    }

    public void setTituloAlertasGraves(String tituloAlertasGraves) {
        this.tituloAlertasGraves = tituloAlertasGraves;
    }

    public List<VerificarAlertasVO> getListaVerificarAlertas() {
        return listaVerificarAlertas;
    }

    public void setListaVerificarAlertas(List<VerificarAlertasVO> listaVerificarAlertas) {
        this.listaVerificarAlertas = listaVerificarAlertas;
    }

    public List<VerAlertasVO> getListaVerAlerta() {
        return listaVerAlerta;
    }

    public void setListaVerAlerta(List<VerAlertasVO> listaVerAlerta) {
        this.listaVerAlerta = listaVerAlerta;
    }

    public List<AlertasVO> getListaAlertasGrave() {
        return listaAlertasGrave;
    }

    public void setListaAlertasGrave(List<AlertasVO> listaAlertasGrave) {
        this.listaAlertasGrave = listaAlertasGrave;
    }

    public List<AlertasVO> getListaAlertasMedia() {
        return listaAlertasMedia;
    }

    public void setListaAlertasMedia(List<AlertasVO> listaAlertasMedia) {
        this.listaAlertasMedia = listaAlertasMedia;
    }

    public List<AlertasVO> getListaAlertasLeve() {
        return listaAlertasLeve;
    }

    public void setListaAlertasLeve(List<AlertasVO> listaAlertasLeve) {
        this.listaAlertasLeve = listaAlertasLeve;
    }

    public List<AlertasVO> getListaAlertasTerminada() {
        return listaAlertasTerminada;
    }

    public void setListaAlertasTerminada(List<AlertasVO> listaAlertasTerminada) {
        this.listaAlertasTerminada = listaAlertasTerminada;
    }

    public List<AlertasVO> getListaAlertasActual() {
        return listaAlertasActual;
    }

    public void setListaAlertasActual(List<AlertasVO> listaAlertasActual) {
        this.listaAlertasActual = listaAlertasActual;
    }

    public List<AlertasVO> getListaAlertasTotal() {
        return listaAlertasTotal;
    }

    public void setListaAlertasTotal(List<AlertasVO> listaAlertasTotal) {
        this.listaAlertasTotal = listaAlertasTotal;
    }

    public String getIdPQRAEditar() {
        return idPQRAEditar;
    }

    public void setIdPQRAEditar(String idPQRAEditar) {
        this.idPQRAEditar = idPQRAEditar;
    }
}
