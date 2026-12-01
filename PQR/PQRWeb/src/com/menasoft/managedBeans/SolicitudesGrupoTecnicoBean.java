/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import co.com.microshif.negocio.PQRBO;
import co.com.microshif.VO.SolicitudGrupoTecnicoVO;
import co.com.microshif.VO.UsuarioVO;
import co.com.microshif.VO.VerificarAlertasVO;
import java.util.ArrayList;
import java.util.List;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpSession;
import org.primefaces.event.ToggleEvent;

/**
 *
 * @author Salvador Limones
 */
@ManagedBean
@SessionScoped
public class SolicitudesGrupoTecnicoBean extends BaseBean {

    //-------------------------------------------------------O
    //Atributos de la clase
    //-------------------------------------------------------O
    private final String ID_SOLICITUD_GRAVE = "G";
    private final String ID_SOLICITUD_MEDIA = "M";
    private final String ID_SOLICITUD_LEVE = "L";
    private final String ID_SOLICITUD_TERMINADA = "T";
    private final String TITULO_SOLICITUD_GRAVE = "GRAVE";
    private final String TITULO_SOLICITUD_MEDIA = "MEDIA";
    private final String TITULO_SOLICITUD_LEVE = "LEVE";
    private final String TITULO_SOLICITUD_TODAS = "TODAS";
    private PQRBO objetoPqrbo;
    private int codigoGrupoTecnico;
    private List<SolicitudGrupoTecnicoVO> listaSolicitudes;
    private List<SolicitudGrupoTecnicoVO> listaSolicitudesGrave;
    private List<SolicitudGrupoTecnicoVO> listaSolicitudesMedia;
    private List<SolicitudGrupoTecnicoVO> listaSolicitudesLeve;
    private List<SolicitudGrupoTecnicoVO> listaSolicitudesTodas;
    private List<SolicitudGrupoTecnicoVO> listaSolicitudesActual;
    private List<VerificarAlertasVO> listaGruposSolicitudes;
    private int cantidadSolicitudesGrave;
    private int cantidadSolicitudesMedia;
    private int cantidadSolicitudesLeve;
    private int cantidadSolicitudesTotal;
    private int idSolicitudAEditar;

    /**
     * Método constructor de la clase
     */
    public SolicitudesGrupoTecnicoBean() {
        //Se inician los atributos de la clase
        objetoPqrbo = new PQRBO();
        codigoGrupoTecnico = 0;
        listaSolicitudes = new ArrayList<SolicitudGrupoTecnicoVO>();
        listaSolicitudesGrave = new ArrayList<SolicitudGrupoTecnicoVO>();
        listaSolicitudesMedia = new ArrayList<SolicitudGrupoTecnicoVO>();
        listaSolicitudesLeve = new ArrayList<SolicitudGrupoTecnicoVO>();
        listaSolicitudesTodas = new ArrayList<SolicitudGrupoTecnicoVO>();
        listaSolicitudesActual = new ArrayList<SolicitudGrupoTecnicoVO>();
        cantidadSolicitudesGrave = 0;
        cantidadSolicitudesMedia = 0;
        cantidadSolicitudesLeve = 0;
        cantidadSolicitudesTotal = 0;
        idSolicitudAEditar = 0;
        listaGruposSolicitudes = new ArrayList<VerificarAlertasVO>();


        //Se llama al método que cargará los datos de la pantalla
        cargarDatosPantalla();

    }

    //-------------------------------------------------------O
    //Métodos privados
    //-------------------------------------------------------O
    /**
     * Método que carga los datos de la pantalla
     */
    private void cargarDatosPantalla() {
        //Se verifica que el rol del usuario sea P3
        if (getRolUsuario() > 1) {
            return;
        }

        //Se obtiene el código del grupo técnico del P3 que inició sesión
        codigoGrupoTecnico = ((UsuarioVO) getSesion().getAttribute("usuario")).getGrupoTecnicos();

        //Se obtiene el código del grupo técnico del usuario P3 que inició sesión
        if (codigoGrupoTecnico > 0) {
            listaSolicitudes = objetoPqrbo.obtenerSolicitudesGrupoTecnicoUltimaVersion(codigoGrupoTecnico);

            //La lista de solicitudes se distribuye de acuerdo a su gravedad
            if (null != listaSolicitudes && !listaSolicitudes.isEmpty()) {
                for (SolicitudGrupoTecnicoVO solicitud : listaSolicitudes) {
                    if (solicitud.getAlertaSolicitud() != null) {
                        if (ID_SOLICITUD_GRAVE.equals(solicitud.getAlertaSolicitud().getNivel())) {
                            cantidadSolicitudesGrave++;
                            listaSolicitudesGrave.add(solicitud);
                        } else if (ID_SOLICITUD_MEDIA.equals(solicitud.getAlertaSolicitud().getNivel())) {
                            cantidadSolicitudesMedia++;
                            listaSolicitudesMedia.add(solicitud);
                        } else if (ID_SOLICITUD_LEVE.equals(solicitud.getAlertaSolicitud().getNivel())) {
                            cantidadSolicitudesLeve++;
                            listaSolicitudesLeve.add(solicitud);
                        }

                        cantidadSolicitudesTotal++;
                        listaSolicitudesTodas.add(solicitud);
                    }
                }
            }
        }

        //Se llena la lista de clasificación de las alertas
        llenarListaVerificacionAlertas();
    }

    /**
     * Método que calcula la cantidad de alertas para cada nivel con el fin de
     * mostrar dicha información en las filas de la tabla de alertas del
     * formulario
     */
    private void llenarListaVerificacionAlertas() {
        VerificarAlertasVO voGraves = new VerificarAlertasVO();
        voGraves.setTituloTipo(TITULO_SOLICITUD_GRAVE);
        voGraves.setNombreImagen("Alerta Roja");
        if (null != listaSolicitudesGrave && !listaSolicitudesGrave.isEmpty()) {
            voGraves.setCantidad(cantidadSolicitudesGrave);
        }
        VerificarAlertasVO voMedias = new VerificarAlertasVO();
        voMedias.setTituloTipo(TITULO_SOLICITUD_MEDIA);
        voMedias.setNombreImagen("Alerta Naranja");
        if (null != listaSolicitudesMedia && !listaSolicitudesMedia.isEmpty()) {
            voMedias.setCantidad(cantidadSolicitudesMedia);
        }
        VerificarAlertasVO voLeves = new VerificarAlertasVO();
        voLeves.setTituloTipo(TITULO_SOLICITUD_LEVE);
        voLeves.setNombreImagen("Alerta Verde");
        if (null != listaSolicitudesLeve && !listaSolicitudesLeve.isEmpty()) {
            voLeves.setCantidad(cantidadSolicitudesLeve);
        }

        //Se llena la fila del total de alertas
        VerificarAlertasVO voTodas = new VerificarAlertasVO();
        voTodas.setTituloTipo(TITULO_SOLICITUD_TODAS);
        voTodas.setNombreImagen("Alerta Azul");
        voTodas.setCantidad(cantidadSolicitudesTotal);

        //Se adhieren las filas para cada nivel a la lista que se mostrará en pantalla
        listaGruposSolicitudes.add(voGraves);
        listaGruposSolicitudes.add(voMedias);
        listaGruposSolicitudes.add(voLeves);
        listaGruposSolicitudes.add(voTodas);
    }

    //-------------------------------------------------------O
    //Métodos públicos
    //-------------------------------------------------------O
    /**
     * Método que se ejecuta cuando se hace clic en una de las filas de la tabla
     * para mostrar sus respectivas alertas
     *
     * @param event
     */
    public void cambioFilaSeleccionada(ToggleEvent event) {
        VerificarAlertasVO filaSeleccionada = (VerificarAlertasVO) event.getData();
        String tituloFilaSeleccionada = filaSeleccionada.getTituloTipo();
        if (TITULO_SOLICITUD_GRAVE.equals(tituloFilaSeleccionada)) {
            listaSolicitudesActual = listaSolicitudesGrave;
        } else if (TITULO_SOLICITUD_MEDIA.equals(tituloFilaSeleccionada)) {
            listaSolicitudesActual = listaSolicitudesMedia;
        } else if (TITULO_SOLICITUD_LEVE.equals(tituloFilaSeleccionada)) {
            listaSolicitudesActual = listaSolicitudesLeve;
        } else if (TITULO_SOLICITUD_TODAS.equals(tituloFilaSeleccionada)) {
            listaSolicitudesActual = listaSolicitudesTodas;
        }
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
        String idAnterior = (String) getSesion().getAttribute("idSolicitudSeleccionada");
        session.setAttribute("idSolicitudSeleccionada", idSolicitudAEditar);

        if (null != idAnterior && !idAnterior.equals(idSolicitudAEditar)) {
            //Se borran del mapa de sesiones los bean del detalle para volver 
            //a invocar sus constructores
            FacesContext.getCurrentInstance().getExternalContext().getSessionMap().remove("???");
            FacesContext.getCurrentInstance().getExternalContext().getSessionMap().remove("???");
            HttpSession sesion = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(true);
            sesion.setAttribute("errorSolicitudSeleccionada", null);
        } else if (null != idAnterior && idAnterior.equals(idSolicitudAEditar)) {
            HttpSession sesion = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(true);
            String mensajeError = (String) sesion.getAttribute("errorSolicitudSeleccionada");
            if (mensajeError != null) {
                FacesContext.getCurrentInstance().addMessage("panelContenedorSolicitudesGT",
                        new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
                return null;
            }
        }

        return "detallePQR";
    }

    public void mostrarErrorSolicitud() {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                "No se encontró información para la PQR seleccionada", null));
    }

    @Override
    public void limpiarFormulario() {
        listaSolicitudes = new ArrayList<SolicitudGrupoTecnicoVO>();
        listaSolicitudesGrave = new ArrayList<SolicitudGrupoTecnicoVO>();
        listaSolicitudesMedia = new ArrayList<SolicitudGrupoTecnicoVO>();
        listaSolicitudesLeve = new ArrayList<SolicitudGrupoTecnicoVO>();
        listaSolicitudesTodas = new ArrayList<SolicitudGrupoTecnicoVO>();
        listaSolicitudesActual = new ArrayList<SolicitudGrupoTecnicoVO>();
        cantidadSolicitudesGrave = 0;
        cantidadSolicitudesMedia = 0;
        cantidadSolicitudesLeve = 0;
        cantidadSolicitudesTotal = 0;
        idSolicitudAEditar = 0;
        listaGruposSolicitudes = new ArrayList<VerificarAlertasVO>();
    }

    //-------------------------------------------------------O
    //Métodos GET y SET para los atributos de la clase
    //-------------------------------------------------------O
    public List<SolicitudGrupoTecnicoVO> getListaSolicitudes() {
        return listaSolicitudes;
    }

    public void setListaSolicitudes(List<SolicitudGrupoTecnicoVO> listaSolicitudes) {
        this.listaSolicitudes = listaSolicitudes;
    }

    public List<SolicitudGrupoTecnicoVO> getListaSolicitudesGrave() {
        return listaSolicitudesGrave;
    }

    public void setListaSolicitudesGrave(List<SolicitudGrupoTecnicoVO> listaSolicitudesGrave) {
        this.listaSolicitudesGrave = listaSolicitudesGrave;
    }

    public List<SolicitudGrupoTecnicoVO> getListaSolicitudesMedia() {
        return listaSolicitudesMedia;
    }

    public void setListaSolicitudesMedia(List<SolicitudGrupoTecnicoVO> listaSolicitudesMedia) {
        this.listaSolicitudesMedia = listaSolicitudesMedia;
    }

    public List<SolicitudGrupoTecnicoVO> getListaSolicitudesLeve() {
        return listaSolicitudesLeve;
    }

    public void setListaSolicitudesLeve(List<SolicitudGrupoTecnicoVO> listaSolicitudesLeve) {
        this.listaSolicitudesLeve = listaSolicitudesLeve;
    }

    public List<SolicitudGrupoTecnicoVO> getListaSolicitudesTodas() {
        return listaSolicitudesTodas;
    }

    public void setListaSolicitudesTodas(List<SolicitudGrupoTecnicoVO> listaSolicitudesTodas) {
        this.listaSolicitudesTodas = listaSolicitudesTodas;
    }

    public List<SolicitudGrupoTecnicoVO> getListaSolicitudesActual() {
        return listaSolicitudesActual;
    }

    public void setListaSolicitudesActual(List<SolicitudGrupoTecnicoVO> listaSolicitudesActual) {
        this.listaSolicitudesActual = listaSolicitudesActual;
    }

    public List<VerificarAlertasVO> getListaGruposSolicitudes() {
        return listaGruposSolicitudes;
    }

    public void setListaGruposSolicitudes(List<VerificarAlertasVO> listaGruposSolicitudes) {
        this.listaGruposSolicitudes = listaGruposSolicitudes;
    }

    public int getIdSolicitudAEditar() {
        return idSolicitudAEditar;
    }

    public void setIdSolicitudAEditar(int idSolicitudAEditar) {
        this.idSolicitudAEditar = idSolicitudAEditar;
    }
}
