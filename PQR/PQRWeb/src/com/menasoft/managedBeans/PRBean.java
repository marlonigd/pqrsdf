/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import static co.com.microshif.managedBeans.BaseBean.forHTML;
import co.com.microshif.VO.ClaseVO;
import co.com.microshif.VO.GrupoVO;
import co.com.microshif.VO.PQRVerbalVO;
import co.com.microshif.VO.SubGrupoVo;
import co.com.microshif.negocio.PQRBO;
import co.com.microshif.VO.CanalAtencionVO;
import co.com.microshif.VO.DatosAdicionalesUsuariosVO;
import co.com.microshif.VO.DatosCuentaVO;
import co.com.microshif.VO.EstadoOperacionVO;
import co.com.microshif.VO.GruposTecnicosVO;
import co.com.microshif.VO.PQRSoporteTecnicoVO;
import co.com.microshif.VO.ServicioPrestadoVO;
import co.com.microshif.VO.SolicitanteVO;
import co.com.microshif.VO.TecnicoAsignableVO;
import co.com.microshif.VO.TipoRespuestaVO;
import co.com.microshif.VO.TipoSubGrupoVO;
import co.com.microshif.VO.TipoTramiteVO;
import co.com.microshif.VO.UsuarioVO;
import co.com.microshif.VO.UsuariosVO;
import co.com.microshif.VO.VersionPqrVO;
import com.sun.org.apache.bcel.internal.generic.Select;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;
import javax.servlet.http.HttpSession;
import org.apache.log4j.Logger;
import org.primefaces.context.RequestContext;
import org.primefaces.model.DefaultStreamedContent;

/**
 *
 * @author Iván Vargas
 */
@ManagedBean
@SessionScoped
public class PRBean extends BaseBean {

    static Logger log = Logger.getLogger(PRBean.class);
    //Constantes
    private static final String CODIGO_GRUPO_ATENCIONES = "1";
    private static final String CODIGO_GRUPO_QUEJAS = "3";
    private static final String CODIGO_GRUPO_DANO_TERCEROS = "5";
    private static final String CODIGO_CANAL_ATENCION_PRESENCIAL = "4";
    private PQRBO objetoPqrbo;
    private PQRVerbalVO pqrVerbalVO;
    private int rolUsuario;//Rol del usuario
    private String idProceso;
    private UsuarioVO datosTecnicoReceptor;
    //Atributo que indica si la PQR fue respondida inmediatamente o si se
    //asignó a un técnico (aplica sólo para Atenciones, Quejas y Daños a terceros)
    private boolean respondeTecnicoReceptor;
    //Atributos que indican los estados de guardado de la PQR
    private boolean yaCreoPqr;
    private boolean yaUsuarioInicialAsignado;
    private boolean yaCreoVersionPqr;
    //Atributos para habilitar y deshabilitar campos y pestañas dependiendo de
    //las acciones en el formulario y el rol del usuario que inicia sesión
    //Atributos para los campos y pestañas de PQRVerbal
    private boolean mostrarPestST;
    private boolean mostrarPestSJ;
    private boolean mostrarPestResp;
    private boolean mostrarPanelPopupST;
    private boolean mostrarPanelRespTecReceptor;
    private boolean mostrarPanelRespTecEjecutor;
    private boolean deshabPanelDatosUsuario;
    private boolean deshabPanelClasificacion;
    private boolean deshabPanelResponsable;
    private List<GrupoVO> grupos;
    private List<SubGrupoVo> subgrupos;
    private List<TipoSubGrupoVO> tiposubgrupos;
    private List<ClaseVO> clases;
    private List<CanalAtencionVO> listaCanales;
    private List<SelectItem> selectGrupos;
    private List<SelectItem> selectSubGrupos;
    private List<SelectItem> selectTipoSubGrupos;
    private List<SelectItem> selectClases;
    private List<SelectItem> selectCanales;
    private String codigoGrupo;
    private String codigoSubgrupo;
    private String codigo;
    private String codigoCanal;
    private String nombreCanal;
    private boolean mostrarComboTipoSubGrupo;
    //Atributo que indica qué pestaña se mostrará inicialmente
    private int pestanaInicial;
    //Atributo que indica si se presentó un error al obtener una Solicitud
    private boolean errorObtenerSolicitud;
    //Atributos para la generación de archivos
    private DefaultStreamedContent archivoTicket;
    private String idCuenta;
    private DatosCuentaVO datosCuentaVO;
    private String idCuentaServicio;
    private PQRSoporteTecnicoVO soporteTecnicoVO;
    private String textoFechaPanelRespuesta;
    //Atributos del pánel Responsable
    private String codigoAccion;
    private List<GruposTecnicosVO> accionesResponsable;
    private List<SelectItem> selectAccionesResponsable;
    private String codigoTecnicoAccion;
    private List<TecnicoAsignableVO> tecnicosAccionResponsable;
    private List<SelectItem> selectTecnicosAccionResponsable;
    private boolean mostrarListasAccion;
    private String reporteHTML;
    private List<SelectItem> selectTipoServicio;
    private List<ServicioPrestadoVO> listaServicioPrestado;
    private boolean mostrarTextAreaAcciones;
    private String codigoTipoSer;
    private String tipoRespuesta;
    private List<SelectItem> selectTipoRespuesta;
    private List<TipoRespuestaVO> listaTipoRespuesta;
    private boolean mostrarPanelAcciones;
    private String codTipoRespuesta;
    private List<TipoTramiteVO> listaTipoTramite;
    private List<SelectItem> selectTipoTramite;
    private String codigoTipoTramite;

    //-------------------------------------------------------O
    //Método constructor
    //-------------------------------------------------------O
    public PRBean() {
        //--------------
        //Se inician algunos atributos de la clase:
        //Esta operación es común a todos los roles.
        //--------------
        grupos = new ArrayList<GrupoVO>();
        subgrupos = new ArrayList<SubGrupoVo>();
        tiposubgrupos = new ArrayList<TipoSubGrupoVO>();
        clases = new ArrayList<ClaseVO>();
        listaCanales = new ArrayList<CanalAtencionVO>();
        selectGrupos = new ArrayList<SelectItem>();
        selectSubGrupos = new ArrayList<SelectItem>();
        selectTipoSubGrupos = new ArrayList<SelectItem>();
        selectClases = new ArrayList<SelectItem>();
        selectCanales = new ArrayList<SelectItem>();

        selectTipoServicio = new ArrayList<SelectItem>();
        listaServicioPrestado = new ArrayList<ServicioPrestadoVO>();
        codigoTipoSer = new String();

        selectTipoRespuesta = new ArrayList<SelectItem>();
        listaTipoRespuesta = new ArrayList<TipoRespuestaVO>();
        tipoRespuesta = new String();

        selectTipoTramite = new ArrayList<SelectItem>();
        listaTipoTramite = new ArrayList<TipoTramiteVO>();
        codigoTipoTramite = new String();

        //Se indica que no se mostrará el combo de tipo de sub-grupo
        mostrarComboTipoSubGrupo = false;

        //Se crea el objeto BO para poder usar los métodos del Bean PQR
        objetoPqrbo = new PQRBO();
        //Se crea el VO donde se guardarán los datos del formulario
        pqrVerbalVO = new PQRVerbalVO();
        //Se crea el solicitante (quien reporta) de la PQRVerbal        
        pqrVerbalVO.setUsuarioMaestro(new SolicitanteVO());
        pqrVerbalVO.setSolicitante(new SolicitanteVO());
        //Se inicia el objeto que contendrá los datos del operador
        datosTecnicoReceptor = new UsuarioVO();
        //Por defecto se deshabilitan todos los campos y pestañas
        mostrarPestST = false;
        mostrarPestSJ = false;
        mostrarPestResp = false;
        deshabPanelDatosUsuario = true;
        deshabPanelClasificacion = true;
        //Se obtiene el rol del usuario
        rolUsuario = -1;
        obtenerRolUsuario();
        //Se inician los indicadores de creación
        yaCreoPqr = false;
        yaCreoVersionPqr = false;
        yaUsuarioInicialAsignado = false;
        pestanaInicial = 0;
        errorObtenerSolicitud = false;






        accionesResponsable = new ArrayList<GruposTecnicosVO>();
        selectAccionesResponsable = new ArrayList<SelectItem>();
        tecnicosAccionResponsable = new ArrayList();
        selectTecnicosAccionResponsable = new ArrayList<SelectItem>();
        //Se crea el VO de soporte técnico donde se guardarán los datos de la 
        //pestaña soporte técnico
        soporteTecnicoVO = new PQRSoporteTecnicoVO();


        //--------------
        //Se deshabilitan campos y se muestran pestañas dependiendo del rol
        //del usuario que inició la sesión
        //--------------
        definirPermisosRolPQRVerbal();
        //--------------
        //Se llama al método que carga los datos en pantalla dependiendo del
        //usuario
        cargarDatosPantalla();
        //--------------

        //Se establece el atributo en sesión con el nombre de este bean para que
        //sea eliminado al navegar a otra opción del menú
        registrarBean("prBean");
    }

    public String iniciarPantalla() {
        obtenerRolUsuario();
        definirPermisosRolPQRVerbal();
        return cargarDatosPantalla();
    }

    //-------------------------------------------------------O
    //Métodos privados
    //-------------------------------------------------------O
    /**
     * Método privado que a partir del rol del usuario que inició sesión carga
     * los datos en pantalla
     */
    private String cargarDatosPantalla() {
        String respuesta = "";
        //TÉCNICO RECEPTOR: Crea PQRs
        //Pánel: OPERADOR
        //Se obtiene el usuario de la sesión y se llenan los datos en pantalla
        obtenerDatosUsuarioSesion(datosTecnicoReceptor);
        //Pánel: INFORMACIÓN GENERAL
        //Se obtiene el ID del proceso
        pqrVerbalVO.setProcesoID(objetoPqrbo.obtenerSiguienteIdProceso());
        //Se asigna el estado de la PQR
        llenarEstadoPQR();
        //Se llama al método de asignación de fechas de inicio y vencimiento
        //del requerimiento
        asignarFechasSolicitud(Calendar.getInstance());
        //Pánel: CLASIFICACIÓN
        //Se obtiene la lista de grupos de la base de datos
        grupos = objetoPqrbo.obtenerCatalogoGrupoPR();
        //La lista de grupos obtenida se asigna al objeto que la llenará
        //en el formulario
        this.llenarSelectItemsGrupos();
        //Se llena la lista de canales
        codigoCanal = datosTecnicoReceptor.getCanal();
        nombreCanal = (objetoPqrbo.obtenerCanalAtencionPorCodigo(codigoCanal)).getNombreCanal();

        mostrarPestResp = true;
        mostrarPanelRespTecReceptor = true;
        /*
         if (!codigoCanal.equals("3")) {
         //Si el canal de atención es diferente de ESCRITO entonces
         //se muestra la pestaña de respuesta
         mostrarPestResp = true;
         mostrarPanelRespTecReceptor = true;
         }
         */

        //Pánel: RESPUESTA
        //Se define el texto por defecto para la fecha en este pánel
        textoFechaPanelRespuesta = "Fecha notificación";
        //Pánel: RESPONSABLE
        //Por defecto no se mostrarán las listas para Acción y Técnico responsable
        mostrarListasAccion = false;
        //Se llama al método que cargará la lista de acciones para la PQR
        llenarListaAccionesResponsable();
        llenarListaTipoServicio();
        llenarTipoRespuesta();
        llenarTipoTramite();
        return respuesta;
    }

    private void llenarListaTipoServicio() {
        codigoTipoSer = "";
        listaServicioPrestado = objetoPqrbo.obtenerListaServicioPrestado();
        if (listaServicioPrestado != null && !listaServicioPrestado.isEmpty()) {
            for (ServicioPrestadoVO ser : listaServicioPrestado) {
                selectTipoServicio.add(new SelectItem(ser.getIdServicioPrestado(), ser.getNombreServicioPrestado()));
            }
        }
    }

    private void llenarTipoRespuesta() {

        listaTipoRespuesta = objetoPqrbo.obtenerTipoRespuesta();
        for (TipoRespuestaVO tipoRes : listaTipoRespuesta) {
            selectTipoRespuesta.add(new SelectItem(tipoRes.getIdTipoRespuesta(), tipoRes.getNombreTipoRespue()));
        }

    }

    public void llenarTipoTramite() {
        listaTipoTramite = objetoPqrbo.obtenerTipoTramite();
        for (TipoTramiteVO tipotr : listaTipoTramite) {
            selectTipoTramite.add(new SelectItem(tipotr.getIdTipoTramite(),tipotr.getNombreTipoTramite()));
        }
    }

    /**
     * Método que obtiene los datos del usuario que inició la sesión
     */
    private void obtenerDatosUsuarioSesion(UsuarioVO usuarioSesion) {
        UsuarioVO usuarioVO;
        usuarioVO = (UsuarioVO) getSesion().getAttribute("usuario");
        if (usuarioVO != null) {
            pqrVerbalVO.setCodigoUsuario(usuarioVO.getCodigoUsuario());
            //Se asignan los datos del usuario a mostrar en pantalla
            usuarioSesion.setCodigoUsuario(usuarioVO.getCodigoUsuario());

            //Se obtienen los datos adicionale del usuario para llenar los
            //demás campos del formulario
            DatosAdicionalesUsuariosVO detalleUsuario = objetoPqrbo.obtenerInfoUsuarioActulizacion(usuarioSesion.getCodigoUsuario());
            if (null != detalleUsuario) {
                if (null != detalleUsuario.getUsuarios()) {
                    UsuariosVO datosDetalleUsuario = detalleUsuario.getUsuarios();
                    usuarioSesion.setCedula(datosDetalleUsuario.getCedula());
                    usuarioSesion.setNombreUsuario(datosDetalleUsuario.getNombre());
                    usuarioSesion.setEmail(detalleUsuario.getEmailDetausu());
                }
                if (null != detalleUsuario.getRolDetausu()
                        && detalleUsuario.getNombreRolDetausu() != null
                        && !detalleUsuario.getNombreRolDetausu().equals("")) {
                    usuarioSesion.setRol(detalleUsuario.getRolDetausu());
                    usuarioSesion.setNombreRol(detalleUsuario.getNombreRolDetausu());
                }
            }
            usuarioSesion.setCanal(usuarioVO.getCanal());
            //se pasa a la pantalla el usuario de la sesion
            // en los datos del operador se debe mostrar el usuairo activo 
            datosTecnicoReceptor = usuarioSesion;
        }
    }

    /**
     * Método que octiene y asigna el código y nombre del estado inicial de la
     * PQR
     */
    private void llenarEstadoPQR() {
        pqrVerbalVO.setEstado("1");//Estos valores deberán obtenerse de base de datos
        pqrVerbalVO.setNombreEstado("En trámite");
    }

    /**
     * Método que obtiene el estado a asignar a la PQR de acuerdo a la acción
     * seleccionada
     *
     * @param codigoGrupo
     */
    private void llenarEstadoPQRPorCodigoGrupo(String codigoGrupo) {
        pqrVerbalVO.setEstado("2");//Estos valores deberán obtenerse de base de datos
        pqrVerbalVO.setNombreEstado("Pendiente");
    }

    /**
     * Método que obtiene y asigna la lista de canales de atención obtenida de
     * la base de datos.
     */
    private void llenarCanales() {
        listaCanales = objetoPqrbo.obtenerCanalAtenciones();
        if (null != listaCanales) {
            selectCanales = new ArrayList<SelectItem>();
            for (CanalAtencionVO canalAtencionVO : listaCanales) {
                selectCanales.add(new SelectItem(canalAtencionVO.getCodigoCanal(), canalAtencionVO.getNombreCanal()));
            }
        }
    }

    /**
     * Método privado que llena la lista de acciones a mostrar en pantalla
     */
    private void llenarListaAccionesResponsable() {
        accionesResponsable = objetoPqrbo.obtenerCatalogoGrupoTecnico();
        if (null != accionesResponsable) {
            selectAccionesResponsable = new ArrayList<SelectItem>();
            for (GruposTecnicosVO accion : accionesResponsable) {
                selectAccionesResponsable.add(new SelectItem(accion.getGrupoTecnico(), accion.getNombreGrupoTecnico()));
            }
        }
    }

    /**
     * Método privado que llena la lista de técnicos del pánel Responsable
     * (selectTecnicosAccionResponsable)
     *
     */
    private void llenarListaTecnicosAccion() {
        selectTecnicosAccionResponsable = new ArrayList<SelectItem>();
        for (TecnicoAsignableVO tecnicoAsignable : tecnicosAccionResponsable) {
            if (null != tecnicoAsignable.getUsuarios()) {
                selectTecnicosAccionResponsable.add(new SelectItem(tecnicoAsignable.getCodigoDetausu(), tecnicoAsignable.getUsuarios().getNombre()));
            }
        }
    }

    /**
     * Método que obtiene el rol del usuario que inició sesión y lo asigna al
     * atributo de la clase
     */
    private void obtenerRolUsuario() {
        HttpSession session = getSesion();
        if (session != null && session.getAttribute("rol") != null) {
            this.rolUsuario = (Integer) session.getAttribute("rol");
        }
    }

    /**
     * Método que dependiendo del rol del usuario que inició sesión determina
     * qué pestañas y campos podrá ver y editar para PQRVerbal
     */
    private void definirPermisosRolPQRVerbal() {
        //TÉCNICO RECEPTOR: Crea PQRs
        mostrarPestST = false;

        mostrarPestResp = true;
        mostrarPanelRespTecReceptor = true;

        mostrarPanelPopupST = false;
        mostrarPanelRespTecEjecutor = false;
        deshabPanelDatosUsuario = false;
        deshabPanelClasificacion = false;
        deshabPanelResponsable = true;
    }

    private void llenarSelectItemsGrupos() {
        for (GrupoVO grupoVO : grupos) {
            selectGrupos.add(new SelectItem(grupoVO.getCodigo(), grupoVO.getGrupo()));
        }
    }

    /**
     * Método privado que actualiza la fecha de vencimiento de la solicitud de
     * acuerdo al grupo seleccionado
     *
     * @param codigoGrup
     */
    private void actualizarFechaVencimientoSolicitud(String codigoGrupo) {
        Calendar fechaInicio = Calendar.getInstance();
        fechaInicio.setTime(pqrVerbalVO.getFechaSolicitud());
        pqrVerbalVO.setFechaVencimiento(objetoPqrbo.calcularFechaVencimientoPorCodigoGrupo(fechaInicio, codigoGrupo));
    }

    private void llenarSelectItemsSubGrupos(Integer codigoGrupo) {
        selectSubGrupos = new ArrayList<SelectItem>();
        subgrupos = new ArrayList<SubGrupoVo>();
        log.info("LLLENANDO SUBGRUPOS");
        subgrupos = objetoPqrbo.obtenerSubGrupos(codigoGrupo);
        if (null != subgrupos && subgrupos.size() > 0) {
            for (SubGrupoVo subGrupoVo : subgrupos) {
                selectSubGrupos.add(new SelectItem(subGrupoVo.getCodigo(), subGrupoVo.getSubgrupo()));
            }
        }
    }

    private void llenarComboTipoSubGrupos() {
        selectTipoSubGrupos = new ArrayList<SelectItem>();
        if (null != tiposubgrupos && tiposubgrupos.size() > 0) {
            for (TipoSubGrupoVO tipoSubGrupoVo : tiposubgrupos) {
                selectTipoSubGrupos.add(new SelectItem(tipoSubGrupoVo.getId(), tipoSubGrupoVo.getNombre()));
            }
            this.llenarSelectItemsClases(this.tiposubgrupos.get(0).getId());
        }
    }

    private void mostrarCuadroAcciones() {
    }

    /**
     * Llena los items para seleccionar los tipos de subgrupos
     *
     * @param codigoSubGrupo
     */
    private void obtenerTipoSubGrupos(Integer codigoSubGrupo) {
        log.info("Llenando tipos sub grupos");
        tiposubgrupos = new ArrayList<TipoSubGrupoVO>();
        tiposubgrupos = objetoPqrbo.obtenerCatalogoTipoSubGrupo(codigoSubGrupo);

    }

    private void llenarSelectItemsClases(int codigoSub) {
        clases.clear();
        selectClases.clear();
        clases = objetoPqrbo.obtenerClasesPorIdSubgrupo(codigoSub);
        if (null != clases && clases.size() > 0) {


            for (ClaseVO claseVo : clases) {
                selectClases.add(new SelectItem(claseVo.getCodigo(), claseVo.getClase()));
            }
        }
    }

    /**
     * Método privado que asigna los datos del usuario obtenido al objeto
     * PQRVebalVO para llenar los campos en pantalla
     */
    private void llenarDatosUsuarioMaestro(SolicitanteVO solicitante) {
        if (null != solicitante) {
            //Se arma el nombre del solicitante
            String nombreUsuarioMaestro = (null != solicitante.getNombre() && !"".equals(solicitante.getNombre())) ? solicitante.getNombre() : "";
            nombreUsuarioMaestro += (!"".equals(nombreUsuarioMaestro)) ? " " : "";
            nombreUsuarioMaestro += (null != solicitante.getApellido() && !"".equals(solicitante.getApellido())) ? solicitante.getApellido() : "";

            //Se llenan los datos del usuario dueño de la cuenta (maestro)
            pqrVerbalVO.getUsuarioMaestro().setIdentificacion(solicitante.getIdentificacion());
            pqrVerbalVO.getUsuarioMaestro().setNombreCompleto(nombreUsuarioMaestro);
            pqrVerbalVO.getUsuarioMaestro().setDireccion(solicitante.getDireccion());
            pqrVerbalVO.getUsuarioMaestro().setTelefono(solicitante.getTelefono());

            //Se llenan los datos del usuario que reporta con los
            //datos obtenidos del maestro pues en caso de que éste sea quien reporta
            //no será necesario volver a llenar la dirección, teléfono y nombre
            //El número de identificación de quien reporta se deja vacío pues siempre
            //se llenará de forma manual
            pqrVerbalVO.getSolicitante().setNombreCompleto(nombreUsuarioMaestro);
            pqrVerbalVO.getSolicitante().setDireccion(solicitante.getDireccion());
            pqrVerbalVO.getSolicitante().setTelefono(solicitante.getTelefono());
            pqrVerbalVO.getSolicitante().setCorreoElectronico(solicitante.getCorreoElectronico());
        }
    }

    /**
     * Método que crea la PQR
     */
    private void crearPQR() {
        pqrVerbalVO.setGrupoCodigo("" + codigoGrupo);
        pqrVerbalVO.setSubGrupoCodigo("" + codigoSubgrupo);
        pqrVerbalVO.setClaseCodigo("" + codigo);
        pqrVerbalVO.setTipoCanal(codigoCanal);
        SolicitanteVO solicitanteVO = new SolicitanteVO();
        solicitanteVO.setNombre(pqrVerbalVO.getSolicitante().getNombreCompleto());
        solicitanteVO.setDireccion(pqrVerbalVO.getSolicitante().getDireccion());
        solicitanteVO.setCedula(Integer.parseInt(pqrVerbalVO.getSolicitante().getIdentificacion()));
        solicitanteVO.setTelefono(pqrVerbalVO.getSolicitante().getTelefono());
        solicitanteVO.setApellido("");
        solicitanteVO.setCorreoElectronico(pqrVerbalVO.getSolicitante().getCorreoElectronico());
        pqrVerbalVO.setSolicitante(solicitanteVO);
        idProceso = objetoPqrbo.guardarPqrVerbal(pqrVerbalVO);
        this.pqrVerbalVO.setProcesoID(idProceso);
    }

    /**
     * Método que asigna a la PQR un responsable de su solución
     *
     * @return El objeto creado
     */
    private DatosAdicionalesUsuariosVO asignarUsuarioInicialPqr() {
        //Se evalúa el tipo de grupo seleccionado para determinar si
        //la PQR creada se asignará en primera instancia al usuario
        //en ventanilla

        if (CODIGO_GRUPO_ATENCIONES.equals(codigoGrupo)
                || CODIGO_GRUPO_QUEJAS.equals(codigoGrupo)
                || CODIGO_GRUPO_DANO_TERCEROS.equals(codigoGrupo)) {
            //Si el grupo seleccionado es Atenciones o Quejas o Daño a terceros:
            //1. Se asigna la PQR al usuario de ventanilla
            // return objetoPqrbo.asignarUsuarioAtencion(idProceso, datosTecnicoReceptor.getCodigoUsuario());
            return objetoPqrbo.asignarUsuarioAtencion(idProceso, datosTecnicoReceptor.getCodigoUsuario());


        } else {
            //Si el grupo seleccionado es Reclamaciones o Peticiones:
            //1. Se asigna la PQR a un técnico seleccionado por el sistema
            //return objetoPqrbo.asignarTecnicoEjecutor(idProceso);
            return objetoPqrbo.asignarUsuarioAtencion(idProceso, datosTecnicoReceptor.getCodigoUsuario());
        }
    }

    /**
     * Método que se ejecuta cuando se ha creado con éxito una PQR y que se
     * encarga de reestablecer el formulario a su estado inicial para que se
     * cree una nueva PQR.
     */
    private void terminarCreacionPQR() {
        //Antes de finalizar la creación se determina si debe o no generarse
        //el ticket
        archivoTicket = generarReporteTicket();
        if (null != archivoTicket) {
            RequestContext context = RequestContext.getCurrentInstance();
            context.addCallbackParam("ticketGenerado", true);
        }

//         reporteHTML = generarReporteTicketHtml();
//         if (null != reporteHTML && !"".equals(reporteHTML)) {
//         try {
//         String codigoHTML = forHTML(reporteHTML);
//         codigoHTML = URLEncoder.encode(codigoHTML, "UTF-8");
//         RequestContext context = RequestContext.getCurrentInstance();
//         context.addCallbackParam("reporteHTML", codigoHTML);
//         } catch (Exception e) {
//         }
//         }

        //Se limpian los campos del formulario para permitir la creación de una nueva PQR:
        limpiarFormulario();
        //Se muestra el ID de la nueva PQR a registrar
        calcularIDPQR();
        //Se informa al usuario que la PQR ha sido creada
        FacesContext.getCurrentInstance().addMessage("mensajeSolicitudCreada", new FacesMessage(FacesMessage.SEVERITY_INFO, "Operación realizada con éxito", null));
    }

    /**
     * Método que se ejecuta cuando una PQR a sido respondida y por lo tanto
     * finalizada.
     */
    private void pqrVerbalRespondida() {
        //Se limpian los campos del formulario para permitir la creación de una nueva PQR:
        limpiarFormulario();
        //Se muestra el ID de la nueva PQR a registrar (SÓLO PARA RECEPTOR)
        calcularIDPQR();
        //Se informa al usuario que la PQR ha sido resuelta
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Respuesta generada", null));
    }

    /**
     * Método que crea la primera versión de una PQR (cuando el técnico receptor
     * la registra).
     *
     * @return
     */
    private void generarVersionInicialPQR() {
        //Se verifica el contenido de las pestañas de soporte técnico y respuesta
        if (realizarCreacionVersionPQR()) {
            //Tanto para guardar una respuesta como para asignar un técnico seleccionado
            //se debe crear una versión de la PQR:
            VersionPqrVO versionPQR = new VersionPqrVO();
            versionPQR.setIdproceso(idProceso);
            versionPQR.setFechaRegistroVerpqr(Calendar.getInstance().getTime());

            if (!respondeTecnicoReceptor) {
                //En el caso de asignar un técnico, se pone la fecha final como
                //la de vencimiento de la PQR y las observaciones
                versionPQR.setFechaFinalVerpqr(pqrVerbalVO.getFechaVencimiento());
                versionPQR.setObservacionesVerpqr(pqrVerbalVO.getObservaciones());
            } else {
                //En el caso de asignar una respuesta a la PQR, se pone la fecha
                //del día y se pone en las observaciones la respuesta dada
                versionPQR.setFechaFinalVerpqr(Calendar.getInstance().getTime());
                versionPQR.setObservacionesVerpqr(pqrVerbalVO.getRespuesta());
            }

            //2. Se crea la versión de la PQR.
            EstadoOperacionVO versionCreada = objetoPqrbo.guardarVersionPQR(versionPQR);

            if (versionCreada != null
                    && versionCreada.getCodigoResultado() == 1) {
                //Se pone en true el indicador de creación de versión de la PQR
                yaCreoVersionPqr = true;
                //Se llama al método que determina si la versión creada se asigna
                //a un técnico o si se usa para guardar la respuesta a la PQR.
                usarVersionInicialCreada(versionPQR, versionCreada);
            } else {
                //No se pudo crear la versión
                String mensajeError = "Se presentó un error al registrar la solicitud";
                FacesContext.getCurrentInstance().addMessage("prPanelContenedor", new FacesMessage(FacesMessage.SEVERITY_FATAL, mensajeError, null));
            }
        } else {
            //Si el técnico receptor no ha seleccionado un técnico de soporte y
            //tampoco ha escrito una respuesta, se da por terminado el registro de
            //la PQR
            terminarCreacionPQR();
        }
    }

    /**
     * Función que evalúa si los campos de las pestañas soporte técnico y
     * respuesta en los casos de ATENCIONES, QUEJAS y DAÑOS A TERCEROS han sido
     * diligenciados.
     *
     * @return
     */
    private boolean realizarCreacionVersionPQR() {
        //Por defecto se asume que el técnico receptor no seleccionó ningún técnico
        //para soporte y no escribió respuesta a la PQR:
        boolean respuesta = false;

        if (campoStringValido(pqrVerbalVO.getRespuesta())) {
            //Si el técnico receptor ha escrito una respuesta para la PQR entonces se ignoran
            //los cambios realizados en la pestaña de soporte técnico
            respuesta = true;
            respondeTecnicoReceptor = true;
        }

        if (null != codigoAccion && Integer.parseInt(codigoAccion) > 0
                && !respondeTecnicoReceptor) {
            //Si el usuario a seleccionado una acción entonces es obligatorio
            //que seleccione uno de los técnicos disponibles para dicha acción.
            //Por lo tanto el código del responsable no puede ser el código del
            //usuario que crea la PQR.
            if (pqrVerbalVO.getResponsable().equals(datosTecnicoReceptor.getCodigoUsuario())) {
                String mensajeError = "Debe asignar un técnico a la PQR";
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
            } else {
                //Se indica que el usuario a seleccionado un técnico para que
                //de respuesta a la solicitud
                respuesta = true;
                respondeTecnicoReceptor = false;
            }
        }

        return respuesta;
    }

    /**
     * Método que determina qué hara con la versión creada de la PQR a partir de
     * las acciones del usuario. Si éste escribió una respuesta para la PQR
     * entonces se cerrará. Si no escribió una respuesta pero sí seleccionó a un
     * técnico, la versión se asigna a dicho técnico.
     *
     * @param versionPQR
     */
    private void usarVersionInicialCreada(VersionPqrVO versionPQR, EstadoOperacionVO versionCreada) {
        //2.1. Se obtiene el ID de la versión creada y se asigna al objeto
        //que se enviará para al método que asignará al técnico o creará la última
        //versión (finalización) de la PQR
        versionPQR.setIdVersionPqr(Integer.parseInt(versionCreada.getMensaje()));
        if (!respondeTecnicoReceptor) {
            //En caso de que el técnico receptor haya seleccionado un
            //técnico y no haya escrito una respuesta:
            //2.1.1. Se asigna la versión creada al técnico seleccionado
            DatosAdicionalesUsuariosVO datosUsuarioAsignado = objetoPqrbo.asignarTecnicoPruebas(versionPQR, pqrVerbalVO.getResponsable());
            if (null != datosUsuarioAsignado && null != datosUsuarioAsignado.getEstadoOperacionVO()
                    && datosUsuarioAsignado.getEstadoOperacionVO().getCodigoResultado() == 1) {
                terminarCreacionPQR();
            } else {
                String mensajeError = datosUsuarioAsignado.getEstadoOperacionVO().getMensaje();
                FacesContext.getCurrentInstance().addMessage("prPanelContenedor", new FacesMessage(FacesMessage.SEVERITY_FATAL, mensajeError, null));
            }
        } else {
            //2.2. En caso de que el técnico receptor haya ingresado una respuesta
            //ésta se guarda en BD y se cierra la PQR.
            EstadoOperacionVO resultadoOperacion = objetoPqrbo.guardarRespuestaVerbal(versionPQR);
            if (null != resultadoOperacion && null != resultadoOperacion.getCodigoResultado()
                    && resultadoOperacion.getCodigoResultado() == 1) {
                //Se finalizó la PQR.
                pqrVerbalRespondida();
            } else {
                //Se produjo un error al finalizar la PQR.
                String mensajeError = "No se pudo registrar la respuesta";
                FacesContext.getCurrentInstance().addMessage("prPanelContenedor", new FacesMessage(FacesMessage.SEVERITY_FATAL, mensajeError, null));
            }
        }
    }

    /**
     * Método que limpia los campos del formulario
     */
    @Override
    public void limpiarFormulario() {
        //--Se crea una copia de los datos del proceso
        PQRVerbalVO objetoTemporalPQR = new PQRVerbalVO();
        objetoTemporalPQR.setProcesoID(pqrVerbalVO.getProcesoID());
        objetoTemporalPQR.setEstado(pqrVerbalVO.getEstado());
        objetoTemporalPQR.setNombreEstado(pqrVerbalVO.getNombreEstado());
        objetoTemporalPQR.setFechaSolicitud(pqrVerbalVO.getFechaSolicitud());
        objetoTemporalPQR.setFechaVencimiento(pqrVerbalVO.getFechaVencimiento());

        //Se muestran las pestañas en la configuración inicial
        mostrarPestST = true;
        mostrarPestSJ = false;
        mostrarPestResp = false;
        //--Se limpia el pánel del USUARIO:
        pqrVerbalVO = new PQRVerbalVO();
        pqrVerbalVO.setUsuarioMaestro(new SolicitanteVO());
        pqrVerbalVO.setSolicitante(new SolicitanteVO());
        //--Se limpia el pánel de CLASIFICACIÓN:
        codigoGrupo = "-1";
        mostrarComboTipoSubGrupo = false;
        selectTipoSubGrupos.clear();
        codigoSubgrupo = null;
        selectSubGrupos.clear();
        codigo = null;
        selectClases.clear();
        //codigoCanal = null;
        //selectCanales.clear();
        //--Se limpia el pánel de RESPUESTA
        textoFechaPanelRespuesta = "Fecha notificación";
        //--Se limpia el pánel de RESPONSABLE
        mostrarListasAccion = false;
        codigoAccion = "-1";
        selectTecnicosAccionResponsable.clear();
        //-- Otros
        errorObtenerSolicitud = false;

        yaCreoPqr = false;
        yaCreoVersionPqr = false;
        yaUsuarioInicialAsignado = false;

        definirPermisosRolPQRVerbal();

        //--Se llenan los datos guardados de la información del proceso
        pqrVerbalVO.setProcesoID(objetoTemporalPQR.getProcesoID());
        pqrVerbalVO.setEstado(objetoTemporalPQR.getEstado());
        pqrVerbalVO.setNombreEstado(objetoTemporalPQR.getNombreEstado());
        pqrVerbalVO.setFechaSolicitud(objetoTemporalPQR.getFechaSolicitud());
        pqrVerbalVO.setFechaVencimiento(objetoTemporalPQR.getFechaVencimiento());
        objetoTemporalPQR = null;
    }

    /**
     * Método que muestra en el formulario la ID a asignar a la PQR que se está
     * registrando
     */
    private void calcularIDPQR() {
        //Se obtiene el nuevo ID del proceso y se calculan las fechas
        if (rolUsuario == 2 || rolUsuario == 1) {
            pqrVerbalVO.setProcesoID(objetoPqrbo.obtenerSiguienteIdProceso());
            llenarEstadoPQR();
            asignarFechasSolicitud(Calendar.getInstance());
        }
    }

    /**
     * Método que determina si los campos requeridos para guardar la PQR han
     * sido diligenciados
     *
     * @return
     */
    private boolean camposObligatoriosCompletosGuardar() {
        boolean respuesta = true;
        String mensajeError = "";

        //----Verificación de Clasificación
        if (!campoStringValido(codigoGrupo) || Integer.parseInt(codigoGrupo) <= 0) {
            respuesta = false;
            codigoGrupo = null;
            mensajeError = "Debe seleccionar un grupo de la lista";
            FacesContext.getCurrentInstance().addMessage("selectGrupo", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }
        if (!campoStringValido(codigoSubgrupo) || Integer.parseInt(codigoSubgrupo) <= 0) {
            respuesta = false;
            codigoSubgrupo = null;
            mensajeError = "Debe seleccionar un sub-grupo de la lista";
            FacesContext.getCurrentInstance().addMessage("selectSubGrupo", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }
        /*
         * Falta incluir validación de tipo sub-grupo
         if(!campoStringValido(codigo)){
         respuesta = false;
         codigo = null;
         mensajeError = "Debe seleccionar una clase de la lista";
         FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,mensajeError, null));
         }*/
        if (!campoStringValido(codigo) || Integer.parseInt(codigo) <= 0) {
            respuesta = false;
            codigo = null;
            mensajeError = "Debe seleccionar una clase de la lista";
            FacesContext.getCurrentInstance().addMessage("selectClase", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }
        if (!campoStringValido(codigoCanal) || Integer.parseInt(codigoCanal) <= 0) {
            respuesta = false;
            codigoCanal = null;
            mensajeError = "Debe seleccionar un canal de la lista";
            FacesContext.getCurrentInstance().addMessage("selectCanal", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }

        //----Verificación de Suscriptor
        if (!campoStringValido(pqrVerbalVO.getIdCuenta())) {
            respuesta = false;
            pqrVerbalVO.setIdCuenta(null);
            mensajeError = "El ID de la cuenta es obligatorio";
            FacesContext.getCurrentInstance().addMessage("inputIdCuenta", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }


        //----Verificación de Cliente
        if (!campoStringValido(pqrVerbalVO.getSolicitante().getIdentificacion())) {
            respuesta = false;
            pqrVerbalVO.getSolicitante().setIdentificacion(null);
            mensajeError = "El número de identificación del cliente es obligatorio";
            FacesContext.getCurrentInstance().addMessage("inputClienteNumIdent", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }
        if (!campoStringValido(pqrVerbalVO.getSolicitante().getNombreCompleto())) {
            respuesta = false;
            pqrVerbalVO.getSolicitante().setNombreCompleto(null);
            mensajeError = "El nombre del cliente es obligatorio";
            FacesContext.getCurrentInstance().addMessage("inputClienteNombre", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }
        if (!campoStringValido(pqrVerbalVO.getSolicitante().getDireccion())) {
            respuesta = false;
            pqrVerbalVO.getSolicitante().setDireccion(null);
            mensajeError = "La dirección del cliente es obligatoria";
            FacesContext.getCurrentInstance().addMessage("inputClienteDireccion", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }
        if (!campoStringValido(pqrVerbalVO.getSolicitante().getTelefono())) {
            respuesta = false;
            pqrVerbalVO.getSolicitante().setTelefono(null);
            mensajeError = "El teléfono del cliente es obligatorio";
            FacesContext.getCurrentInstance().addMessage("inputClienteTelefono", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }

        if (!campoStringValido(pqrVerbalVO.getPretension())) {
            respuesta = false;
            pqrVerbalVO.setPretension(null);
            mensajeError = "Es obligatorio introducir una petición o reclamación";
            FacesContext.getCurrentInstance().addMessage("inputClienteDescripcion", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }

        return respuesta;
    }

    /**
     * Este método se encargará de calcular los quince días hábiles en los que
     * se deberá dar solución al requerimiento
     */
    private void asignarFechasSolicitud(Calendar fechaInicio) {
        //La fecha de inicio del requerimiento será la actual
        pqrVerbalVO.setFechaSolicitud(fechaInicio.getTime());
        //La fecha de vencimiento del requerimiento se calculará a partir de
        //la fecha actual. Se pasará como parámetro también el número de días a
        //calcular.
        if (null != codigoGrupo && !"".equals(codigoGrupo) && Integer.parseInt(codigoGrupo) > 0) {
            pqrVerbalVO.setFechaVencimiento(objetoPqrbo.calcularFechaVencimientoPorCodigoGrupo(fechaInicio, codigoGrupo));
        } else {
            pqrVerbalVO.setFechaVencimiento(objetoPqrbo.calcularFechaVencimientoReq(fechaInicio, 10));
        }
    }

    //-------------------------------------------------------O
    //Métodos públicos
    //-------------------------------------------------------O
    /**
     * Método que se ejecuta cuando hay un cambio en la selección de la Acción
     * en el pánel del Responsable. Obtiene el listado de técnicos disponibles
     * para el grupo seleccionado ordenados por numero de procesos asociados.
     */
    public void cambioAccionResponsable(ValueChangeEvent e) {
        //Se limpia la lista de técnicos actual para reemplazarla por la nueva o
        //mantenerla vacía en caso de que el código seleccionado sea menor que 0 (opción Seleccione)
        selectTecnicosAccionResponsable.clear();
        //Se restauran los valores por defecto para el campo de Id del responsable y su estado
        pqrVerbalVO.setResponsable(datosTecnicoReceptor.getCodigoUsuario());
        pqrVerbalVO.setNombreEstadoResponsable("Activo");
        //Si selecciona una Acción entonces no podrá dar respuesta a la PQR pues
        //tendrá que asignar un técnico
        mostrarPestResp = false;

        if (e != null && e.getNewValue() != null) {
            int codigoGrupoTecnico = Integer.parseInt(e.getNewValue().toString());
            if (codigoGrupoTecnico > 0) {
                tecnicosAccionResponsable = objetoPqrbo.obtenerTecnicoPorGrupoArea(codigoGrupoTecnico);
                if (null != tecnicosAccionResponsable && !tecnicosAccionResponsable.isEmpty()) {
                    llenarListaTecnicosAccion();
                }
            } else {
                //Si en Acción selecciona "Seleccione" entonces vuelve a mostrarse
                //la pestaña de respuesta
                mostrarPestResp = true;
            }
        }
    }

    /**
     * Método que actualiza el código del técnico responsable basándose en la
     * selección hecha en la lista de técnicos obtenidos por grupo
     *
     * @param e
     */
    public void cambioTecnicoAccionResponsable(ValueChangeEvent e) {
        if (e != null && e.getNewValue() != null
                && !e.getNewValue().toString().equals("-1")) {
            pqrVerbalVO.setResponsable(e.getNewValue().toString());
        } else {
            pqrVerbalVO.setResponsable(datosTecnicoReceptor.getCodigoUsuario());
        }
        pqrVerbalVO.setNombreEstadoResponsable("Activo");
    }

    public void obtenerProcesoId() {
        idProceso = objetoPqrbo.obtenerProcesoId();

    }

    public void cambioGrupo(ValueChangeEvent e) {
        String codigoGrup = e.getNewValue().toString();
        log.info("CAMBIO GRUPO----" + codigoGrup);

        //Se limpian los atributos afectados por el cambio de grupo
        subgrupos.clear();
        clases.clear();
        tiposubgrupos.clear();
        selectSubGrupos.clear();
        selectClases.clear();
        selectTipoSubGrupos.clear();
        codigoGrupo = null;
        codigoSubgrupo = null;
        codigo = null;
        mostrarComboTipoSubGrupo = false;
        textoFechaPanelRespuesta = "Fecha notificación";
        pqrVerbalVO.setFechaNoti(null);
        mostrarListasAccion = false;
        codigoAccion = null;
        //Se restaura la configuración por defecto de campos y pestañas
        definirPermisosRolPQRVerbal();

        if (codigoGrup != null && !codigoGrup.equals("")
                && Integer.parseInt(codigoGrup) > 0) {
            //Se actualiza la lista sub-grupos
            this.llenarSelectItemsSubGrupos(Integer.parseInt(codigoGrup));
            //Se actualiza la fecha de vencimiento
            actualizarFechaVencimientoSolicitud(codigoGrup);
            //Se muestra la pestaña de soporte técnico
            mostrarPestST = true;

            if (CODIGO_GRUPO_ATENCIONES.equals(codigoGrup)
                    || CODIGO_GRUPO_QUEJAS.equals(codigoGrup)
                    || CODIGO_GRUPO_DANO_TERCEROS.equals(codigoGrup)) {
                //Se muestra la pestaña de Respuesta
                mostrarPestResp = true;
                //Se muestra la lista desplegable de acciones y la de técnicos para dicha acción
                mostrarListasAccion = true;
                //En la pestaña de soporte técnico se pone el usuario de ventanilla
                //como el responsable de la solicitud
                pqrVerbalVO.setResponsable(datosTecnicoReceptor.getCodigoUsuario());
                pqrVerbalVO.setNombreEstadoResponsable("Activo");
                //Se habilita el Panel de responsable
                deshabPanelResponsable = false;

                if (CODIGO_GRUPO_ATENCIONES.equals(codigoGrup)) {
                    //Se selecciona ATENCIONES
                    textoFechaPanelRespuesta = "Fecha respuesta";
                    pqrVerbalVO.setFechaNoti(Calendar.getInstance().getTime());
                    mostrarPestResp = true;
                } else if (CODIGO_GRUPO_QUEJAS.equals(codigoGrup)
                        || CODIGO_GRUPO_DANO_TERCEROS.equals(codigoGrup)) {
                }
            } else {
                //Se selecciona RECLAMACIONES o PETICIONES
            }
        }
    }

    public void cambioSubgrupo(ValueChangeEvent e) {
        String codigoSub = e.getNewValue().toString();
        log.info("SUBGRUPO COD " + codigoSub);

        //Se limpian los atributos afectados por el cambio de sub-grupo
        clases.clear();
        tiposubgrupos.clear();
        selectClases.clear();
        selectTipoSubGrupos.clear();
        codigo = null;
        mostrarComboTipoSubGrupo = false;

        if (codigoSub != null && !codigoSub.equals("")
                && Integer.valueOf(codigoSub) > 0) {
            this.obtenerTipoSubGrupos(Integer.valueOf(codigoSub));
            if (tiposubgrupos != null && !tiposubgrupos.isEmpty() && this.tiposubgrupos.get(0).getNombre().equals("N.A.")) {
                this.mostrarComboTipoSubGrupo = false;
                this.llenarSelectItemsClases(this.tiposubgrupos.get(0).getId());
            } else {
                this.mostrarComboTipoSubGrupo = true;
                llenarComboTipoSubGrupos();
            }
        }
    }

    /**
     * Método que asigna la clase seleccionada al atributo codigo.
     *
     * @param eventoListaClase
     */
    public void cambioClase(ValueChangeEvent eventoListaClase) {
        if (eventoListaClase != null && eventoListaClase.getNewValue() != null
                && !eventoListaClase.getNewValue().toString().equals("-1")) {
            codigo = eventoListaClase.getNewValue().toString();

            //se detecta si la clase seleccionada tiene que reportar acciones
            // si debe reportar acciones se activa 
            for (ClaseVO clase : clases) {
                if (("" + clase.getCodigo()).equals(codigo)) {
                    if (clase.getAccionOperacion() != null && !clase.getAccionOperacion().equals("")) {
                        mostrarPanelAcciones = true;
                        break;
                    } else {
                        mostrarPanelAcciones = false;
                        break;
                    }
                }
            }
        }
    }

    /**
     * Método que asigna el canal seleccionado al atributo codigoCanal.
     *
     * @param eventoListaCanalAtencion
     */
    public void cambioCanalAtencion(ValueChangeEvent eventoListaCanalAtencion) {
        if (eventoListaCanalAtencion != null && eventoListaCanalAtencion.getNewValue() != null
                && !eventoListaCanalAtencion.getNewValue().toString().equals("-1")) {
            codigoCanal = eventoListaCanalAtencion.getNewValue().toString();
        }
    }

    public void actualizarIdCuentaEnForm() {
        this.pqrVerbalVO.setIdCuenta(this.idCuenta);
        actualizarDatosUsuarioMaestroPorCuenta();
    }

    public void actualizarFechaInicioSolicitud() {
        Calendar nuevaFechaInicio = Calendar.getInstance();
        nuevaFechaInicio.setTime(this.pqrVerbalVO.getFechaSolicitud());
        asignarFechasSolicitud(nuevaFechaInicio);
    }

    public void obtenerIdCuentaServicio() {
        idCuentaServicio = (String) getSesion().getAttribute("idCuenta");
    }

    /**
     * Aplica para cambio tipo sub grupo cuando éste combo se muestre
     *
     * @param e
     */
    public void cambioTipoSubgrupo(ValueChangeEvent e) {
        String codigoSub = e.getNewValue().toString();
        log.info("Tipo Sub Grupo COD " + codigoSub);

        //Se limpian los atributos afectados por el cambio de tipo sub-grupo
        clases.clear();
        selectClases.clear();
        codigo = null;

        if (codigoSub != null && !codigoSub.equals("")) {
            this.llenarSelectItemsClases(Integer.parseInt(codigoSub));
        }
    }

    /**
     * Método que toma la cédula ingresada en el formulario y consulta los datos
     * del solicitante para mostrarlos en el formulario.
     *
     */
    public void actualizarDatosUsuarioMaestro() {
        String cedula = pqrVerbalVO.getIdentificacion();
        SolicitanteVO datosSolicitante = objetoPqrbo.obtenerSolictantePorCedula(cedula);
        llenarDatosUsuarioMaestro(datosSolicitante);
    }

    /**
     * Método que se encarga de obtener los datos del usuario asociado al número
     * de cuenta introducido en el formulario.
     */
    public void actualizarDatosUsuarioMaestroPorCuenta() {
        SolicitanteVO datosSolicitante = objetoPqrbo.obtenerMaestroUsuario(pqrVerbalVO.getIdCuenta());
        ObtenerInfoComercialBean beanInfoComercial = (ObtenerInfoComercialBean) obtenerBean("obtenerInfoComercialBean");
        if (datosSolicitante != null) {
            llenarDatosUsuarioMaestro(datosSolicitante);
            //La cuenta encontrada se pone en la pantalla del popup para ver su
            //detalle al abrirlo            
            if (beanInfoComercial != null) {
                beanInfoComercial.setIdCuenta(pqrVerbalVO.getIdCuenta());
                beanInfoComercial.obtenerDatosCuenta();
            }
        } else {
            //Si no se encontraron datos para la cuenta, se limpian los campos
            //del formulario que dependen de ésta
            pqrVerbalVO.setUsuarioMaestro(new SolicitanteVO());
            pqrVerbalVO.setSolicitante(new SolicitanteVO());
            if (beanInfoComercial != null) {
                beanInfoComercial.limpiarFormulario();
            }
        }
    }

    public void obtenerDatosCuenta() {
        String codigoCuenta = this.idCuenta;
        if (null != this.idCuenta && !("".equals(this.idCuenta))) {
            DatosCuentaVO datosCuenta = objetoPqrbo.buscarCuentaServicio(codigoCuenta);
            if (null != datosCuenta) {
                pqrVerbalVO.setIdCuenta(datosCuenta.getNumeroCuenta());
            }
        }
    }

    public void guardarSolicitud() {
        archivoTicket = null;
        if (!yaCreoPqr) {
            if (camposObligatoriosCompletosGuardar()) {
                crearPQR();
                if (null != idProceso && !"".equals(idProceso)) {
                    //Se creó la PQR:
                    yaCreoPqr = true;
                    yaUsuarioInicialAsignado = false;
                    deshabPanelClasificacion = true;
                    deshabPanelDatosUsuario = true;
                    DefaultStreamedContent var = this.generarReporteTicket();
                } else {
                    String mensajeError = "No se pudo registrar la solicitud";
                    FacesContext.getCurrentInstance().addMessage("prPanelContenedor", new FacesMessage(FacesMessage.SEVERITY_FATAL, "No se pudo registrar la solicitud", null));
                    return;
                }
            } else {
                return;
            }
        }

        DatosAdicionalesUsuariosVO datosUsuarioAsignado = null;

        if (!yaUsuarioInicialAsignado) {
            //2. Se asigna el usuario responsable de solucionar la PQR
            datosUsuarioAsignado = asignarUsuarioInicialPqr();
            //2.1. Se verifica el resultado de la operación de asignación realizada.
            if (null != datosUsuarioAsignado
                    && null != datosUsuarioAsignado.getEstadoOperacionVO()
                    && datosUsuarioAsignado.getEstadoOperacionVO().getCodigoResultado() == 1) {
                //Si se completó la asignación inicial
                yaUsuarioInicialAsignado = true;
                //3. Se determina si se creará otra asignación a la PQR o si
                //se termina el proceso
                if (CODIGO_GRUPO_ATENCIONES.equals(codigoGrupo)
                        || CODIGO_GRUPO_QUEJAS.equals(codigoGrupo)
                        || CODIGO_GRUPO_DANO_TERCEROS.equals(codigoGrupo)) {
                } else {
                    //4.se registra el paso siguiente para la solicitud. 
                    objetoPqrbo.registrarPasoSiguiente(idProceso);
                    terminarCreacionPQR();
                    return;
                }
            } else {
                //Se muestra el mensaje de error
                String mensajeError = datosUsuarioAsignado.getEstadoOperacionVO().getMensaje();
                FacesContext.getCurrentInstance().addMessage("prPanelContenedor", new FacesMessage(FacesMessage.SEVERITY_FATAL, mensajeError, null));
                return;
            }
        }

        if (!yaCreoVersionPqr) {
            generarVersionInicialPQR();
        }
    }

    public void obtenerDatosCuentaSer() {
        log.info("OBTNETCUENTA");
        datosCuentaVO = objetoPqrbo.buscarCuentaServicio(idCuenta);
    }

    /**
     * limpia la pantalla de PQRVerbal y permite regresar a la pantalla inicial,
     * dependiento del rol, + la pantalla incial cambia
     *
     * @return
     */
    public String cancelar() {
        limpiarFormulario();
        String retorno = new String();

        return retorno;
    }

    /**
     * Método que se ejecuta cuando el usuario técnico receptor a ingresado una
     * respuesta
     */
    public void actualizarRespuestaTecnicoReceptor() {
        String textoRespuesta = pqrVerbalVO.getRespuesta();
    }

    public void volverAAlertas() {
        try {
            String urlAlertas = (String) getSesion().getAttribute("urlAbsoluta") + "Alertas.xhtml";
            FacesContext.getCurrentInstance().getExternalContext().redirect(urlAlertas);
        } catch (Exception e) {
        }
    }

    //-------------------------------------------------------O
    //Métodos GET y SET para los atributos de la clase
    //-------------------------------------------------------O
    public List<GrupoVO> getGrupos() {
        return grupos;
    }

    public void setGrupos(List<GrupoVO> grupos) {
        this.grupos = grupos;
    }

    public List<SubGrupoVo> getSubgrupos() {
        return subgrupos;
    }

    public void setSubgrupos(List<SubGrupoVo> subgrupos) {
        this.subgrupos = subgrupos;
    }

    public List<ClaseVO> getClases() {
        return clases;
    }

    public void setClases(List<ClaseVO> clases) {
        this.clases = clases;
    }

    public PQRBO getObjetoPqrbo() {
        return objetoPqrbo;
    }

    public void setObjetoPqrbo(PQRBO objetoPqrbo) {
        this.objetoPqrbo = objetoPqrbo;
    }

    public List<SelectItem> getSelectGrupos() {
        return selectGrupos;
    }

    public void setSelectGrupos(List<SelectItem> selectGrupos) {
        this.selectGrupos = selectGrupos;
    }

    public List<SelectItem> getSelectSubGrupos() {
        return selectSubGrupos;
    }

    public void setSelectSubGrupos(List<SelectItem> selectSubGrupos) {
        this.selectSubGrupos = selectSubGrupos;
    }

    public List<SelectItem> getSelectClases() {
        return selectClases;
    }

    public void setSelectClases(List<SelectItem> selectClases) {
        this.selectClases = selectClases;
    }

    public PQRVerbalVO getPqrVerbalVO() {
        return pqrVerbalVO;
    }

    public void setPqrVerbalVO(PQRVerbalVO pqrVerbalVO) {
        this.pqrVerbalVO = pqrVerbalVO;
    }

    public PQRSoporteTecnicoVO getSoporteTecnicoVO() {
        return soporteTecnicoVO;
    }

    public void setSoporteTecnicoVO(PQRSoporteTecnicoVO soporteTecnicoVO) {
        this.soporteTecnicoVO = soporteTecnicoVO;
    }

    public List<TipoSubGrupoVO> getTiposubgrupos() {
        return tiposubgrupos;
    }

    public void setTiposubgrupos(List<TipoSubGrupoVO> tiposubgrupos) {
        this.tiposubgrupos = tiposubgrupos;
    }

    public List<SelectItem> getSelectTipoSubGrupos() {
        return selectTipoSubGrupos;
    }

    public void setSelectTipoSubGrupos(List<SelectItem> selectTipoSubGrupos) {
        this.selectTipoSubGrupos = selectTipoSubGrupos;
    }

    public String getCodigoGrupo() {
        return codigoGrupo;
    }

    public void setCodigoGrupo(String codigoGrupo) {
        this.codigoGrupo = codigoGrupo;
    }

    public String getCodigoSubgrupo() {
        return codigoSubgrupo;
    }

    public void setCodigoSubgrupo(String codigoSubgrupo) {
        this.codigoSubgrupo = codigoSubgrupo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getIdProceso() {
        return idProceso;
    }

    public void setIdProceso(String idProceso) {
        this.idProceso = idProceso;
    }

    public DatosCuentaVO getDatosCuentaVO() {
        return datosCuentaVO;
    }

    public void setDatosCuentaVO(DatosCuentaVO datosCuentaVO) {
        this.datosCuentaVO = datosCuentaVO;
    }

    public String getIdCuenta() {
        return idCuenta;
    }

    public void setIdCuenta(String idCuenta) {
        this.idCuenta = idCuenta;
    }

    public String getIdCuentaServicio() {
        return idCuentaServicio;
    }

    public void setIdCuentaServicio(String idCuentaServicio) {
        this.idCuentaServicio = idCuentaServicio;
    }

    public boolean isMostrarComboTipoSubGrupo() {
        return mostrarComboTipoSubGrupo;
    }

    public void setMostrarComboTipoSubGrupo(boolean mostrarComboTipoSubGrupo) {
        this.mostrarComboTipoSubGrupo = mostrarComboTipoSubGrupo;
    }

    public UsuarioVO getDatosTecnicoReceptor() {
        return datosTecnicoReceptor;
    }

    public void setDatosTecnicoReceptor(UsuarioVO datosTecnicoReceptor) {
        this.datosTecnicoReceptor = datosTecnicoReceptor;
    }

    public List<GruposTecnicosVO> getAccionesResponsable() {
        return accionesResponsable;
    }

    public void setAccionesResponsable(List<GruposTecnicosVO> accionesResponsable) {
        this.accionesResponsable = accionesResponsable;
    }

    public List<SelectItem> getSelectAccionesResponsable() {
        return selectAccionesResponsable;
    }

    public void setSelectAccionesResponsable(List<SelectItem> selectAccionesResponsable) {
        this.selectAccionesResponsable = selectAccionesResponsable;
    }

    public String getCodigoAccion() {
        return codigoAccion;
    }

    public void setCodigoAccion(String codigoAccion) {
        this.codigoAccion = codigoAccion;
    }

    public String getTextoFechaPanelRespuesta() {
        return textoFechaPanelRespuesta;
    }

    public void setTextoFechaPanelRespuesta(String textoFechaPanelRespuesta) {
        this.textoFechaPanelRespuesta = textoFechaPanelRespuesta;
    }

    public String getCodigoTecnicoAccion() {
        return codigoTecnicoAccion;
    }

    public void setCodigoTecnicoAccion(String codigoTecnicoAccion) {
        this.codigoTecnicoAccion = codigoTecnicoAccion;
    }

    public List<SelectItem> getSelectTecnicosAccionResponsable() {
        return selectTecnicosAccionResponsable;
    }

    public void setSelectTecnicosAccionResponsable(List<SelectItem> selectTecnicosAccionResponsable) {
        this.selectTecnicosAccionResponsable = selectTecnicosAccionResponsable;
    }

    public boolean isMostrarListasAccion() {
        return mostrarListasAccion;
    }

    public void setMostrarListasAccion(boolean mostrarListasAccion) {
        this.mostrarListasAccion = mostrarListasAccion;
    }

    public boolean isMostrarPestST() {
        return mostrarPestST;
    }

    public void setMostrarPestST(boolean mostrarPestST) {
        this.mostrarPestST = mostrarPestST;
    }

    public boolean isMostrarPestSJ() {
        return mostrarPestSJ;
    }

    public void setMostrarPestSJ(boolean mostrarPestSJ) {
        this.mostrarPestSJ = mostrarPestSJ;
    }

    public boolean isMostrarPestResp() {
        return mostrarPestResp;
    }

    public void setMostrarPestResp(boolean mostrarPestResp) {
        this.mostrarPestResp = mostrarPestResp;
    }

    public boolean isDeshabPanelDatosUsuario() {
        return deshabPanelDatosUsuario;
    }

    public void setDeshabPanelDatosUsuario(boolean deshabPanelDatosUsuario) {
        this.deshabPanelDatosUsuario = deshabPanelDatosUsuario;
    }

    public boolean isDeshabPanelClasificacion() {
        return deshabPanelClasificacion;
    }

    public void setDeshabPanelClasificacion(boolean deshabPanelClasificacion) {
        this.deshabPanelClasificacion = deshabPanelClasificacion;
    }

    public boolean isMostrarPanelPopupST() {
        return mostrarPanelPopupST;
    }

    public void setMostrarPanelPopupST(boolean mostrarPanelPopupST) {
        this.mostrarPanelPopupST = mostrarPanelPopupST;
    }

    public boolean isMostrarPanelRespTecReceptor() {
        return mostrarPanelRespTecReceptor;
    }

    public void setMostrarPanelRespTecReceptor(boolean mostrarPanelRespTecReceptor) {
        this.mostrarPanelRespTecReceptor = mostrarPanelRespTecReceptor;
    }

    public boolean isMostrarPanelRespTecEjecutor() {
        return mostrarPanelRespTecEjecutor;
    }

    public void setMostrarPanelRespTecEjecutor(boolean mostrarPanelRespTecEjecutor) {
        this.mostrarPanelRespTecEjecutor = mostrarPanelRespTecEjecutor;
    }

    public boolean isDeshabPanelResponsable() {
        return deshabPanelResponsable;
    }

    public void setDeshabPanelResponsable(boolean deshabPanelResponsable) {
        this.deshabPanelResponsable = deshabPanelResponsable;
    }

    public List<SelectItem> getSelectCanales() {
        return selectCanales;
    }

    public void setSelectCanales(List<SelectItem> selectCanales) {
        this.selectCanales = selectCanales;
    }

    public String getCodigoCanal() {
        return codigoCanal;
    }

    public void setCodigoCanal(String codigoCanal) {
        this.codigoCanal = codigoCanal;
    }

    public int getPestanaInicial() {
        return pestanaInicial;
    }

    public void setPestanaInicial(int pestanaInicial) {
        this.pestanaInicial = pestanaInicial;
    }

    public boolean isErrorObtenerSolicitud() {
        return errorObtenerSolicitud;
    }

    public void setErrorObtenerSolicitud(boolean errorObtenerSolicitud) {
        this.errorObtenerSolicitud = errorObtenerSolicitud;
    }

    public DefaultStreamedContent getArchivoTicket() {
        return archivoTicket;
    }

    public void setArchivoTicket(DefaultStreamedContent archivoTicket) {
        this.archivoTicket = archivoTicket;
    }

    public String getNombreCanal() {
        return nombreCanal;
    }

    public void setNombreCanal(String nombreCanal) {
        this.nombreCanal = nombreCanal;
    }

    public boolean isMostrarTextAreaAcciones() {
        return mostrarTextAreaAcciones;
    }

    public void setMostrarTextAreaAcciones(boolean mostrarTextAreaAcciones) {
        this.mostrarTextAreaAcciones = mostrarTextAreaAcciones;
    }

    public List<SelectItem> getSelectTipoServicio() {
        return selectTipoServicio;
    }

    public void setSelectTipoServicio(List<SelectItem> selectTipoServicio) {
        this.selectTipoServicio = selectTipoServicio;
    }

    public String getCodigoTipoSer() {
        return codigoTipoSer;
    }

    public void setCodigoTipoSer(String codigoTipoSer) {
        this.codigoTipoSer = codigoTipoSer;
    }

    public String getTipoRespuesta() {
        return tipoRespuesta;
    }

    public void setTipoRespuesta(String tipoRespuesta) {
        this.tipoRespuesta = tipoRespuesta;
    }

    public List<SelectItem> getSelectTipoRespuesta() {
        return selectTipoRespuesta;
    }

    public void setSelectTipoRespuesta(List<SelectItem> selectTipoRespuesta) {
        this.selectTipoRespuesta = selectTipoRespuesta;
    }

    public boolean isMostrarPanelAcciones() {
        return mostrarPanelAcciones;
    }

    public void setMostrarPanelAcciones(boolean mostrarPanelAcciones) {
        this.mostrarPanelAcciones = mostrarPanelAcciones;
    }

    public String getCodTipoRespuesta() {
        return codTipoRespuesta;
    }

    public void setCodTipoRespuesta(String codTipoRespuesta) {
        this.codTipoRespuesta = codTipoRespuesta;
    }
}
