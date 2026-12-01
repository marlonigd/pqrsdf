/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import static co.com.microshif.managedBeans.PRBean.log;
import co.com.microshif.negocio.PQRBO;
import co.com.microshif.VO.CanalAtencionVO;
import co.com.microshif.VO.ClaseVO;
import co.com.microshif.VO.DatosAdicionalesUsuariosVO;
import co.com.microshif.VO.DatosCuentaVO;
import co.com.microshif.VO.EstadoOperacionVO;
import co.com.microshif.VO.GrupoVO;
import co.com.microshif.VO.GruposTecnicosVO;
import co.com.microshif.VO.PQRVerbalVO;
import co.com.microshif.VO.ServicioPrestadoVO;
import co.com.microshif.VO.SolicitanteVO;
import co.com.microshif.VO.SubGrupoVo;
import co.com.microshif.VO.TecnicoAsignableVO;
import co.com.microshif.VO.TipoRespuestaVO;
import co.com.microshif.VO.TipoSubGrupoVO;
import co.com.microshif.VO.TipoTramiteVO;
import co.com.microshif.VO.UsuarioVO;
import co.com.microshif.VO.UsuariosVO;
import co.com.microshif.VO.VersionPqrVO;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;
import javax.servlet.http.HttpSession;
import org.primefaces.context.RequestContext;
import org.primefaces.model.DefaultStreamedContent;

/**
 *
 * @author Salvador Limones
 */
public class PedidoBean extends BaseBean {

    //Constantes
    private static final String CODIGO_GRUPO_ATENCIONES = "1";
    private static final String CODIGO_GRUPO_PEDIDOS = "6";
    private static final String CODIGO_SUBGRUPO_INFO_USUARIO = "1";
    //Controlador
    private PQRBO objetoPqrbo;
    //Objeto con la información a guardar
    private PQRVerbalVO pqrVerbalVO;
    private int rolUsuario;//Rol del usuario
    private String idProceso;
    private UsuarioVO datosTecnicoReceptor;
    private UsuarioVO datosTecnicoEjecutor;
    private DatosCuentaVO datosCuentaVO;
    private String idCuenta;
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
    private boolean mostrarPestResp;
    private boolean mostrarPanelTrasAResponsable;
    private boolean deshabPanelDatosUsuario;
    private boolean deshabPanelCanalAtencion;
    private boolean deshabPanelClasificacion;
    private boolean deshabPanelResponsable;
    //Atributos del pánel Canal de atención
    private List<CanalAtencionVO> canalesAtencion;
    private List<SelectItem> selectCanalesAtencion;
    //Atributos del pánel Clasificación
    private List<GrupoVO> grupos;
    private List<SubGrupoVo> subgrupos;
    private List<TipoSubGrupoVO> tiposubgrupos;
    private List<ClaseVO> clases;
    private List<SelectItem> selectGrupos;
    private List<SelectItem> selectSubGrupos;
    private List<SelectItem> selectTipoSubGrupos;
    private List<SelectItem> selectClases;
    private String codigoCanalAtencion;
    private String nombreCanalAtencion;
    private String codigoGrupo;
    private String nombreGrupo;
    private String codigoSubgrupo;
    private String codigoTipoSubgrupo;
    private String codigoClase;
    private boolean mostrarComboTipoSubGrupo;
    //Atributos del pánel Responsable
    private String codigoAccion;
    private List<GruposTecnicosVO> accionesResponsable;
    private List<SelectItem> selectAccionesResponsable;
    private String codigoTecnicoAccion;
    private List<TecnicoAsignableVO> tecnicosAccionResponsable;
    private List<SelectItem> selectTecnicosAccionResponsable;
    private boolean mostrarListasAccion;
    //Atributos para la generación de archivos
    private DefaultStreamedContent archivoTicket;
    private String textoFechaPanelRespuesta;
    private boolean mostrarPanelRespTecReceptor;
    private boolean mostrarPanelRespTecEjecutor;
    //atributo para mostrar el un panel con un TextArea 
    //para que el tec receptor escriba las acciones del proceso a generar
    private boolean mostrarPanelAcciones;
    private String texto;
    private String codigoTipoSer;
    private List<SelectItem> selectTipoServicio;
    private List<ServicioPrestadoVO> listaServicioPrestado;
    private String accionesOrden;
    private List<SelectItem> selectTipoRespuesta;
    private List<TipoRespuestaVO> listaTipoRespuesta;
    private String codTipoRespuesta;
    private List<TipoTramiteVO> listaTipoTramite;
    private List<SelectItem> selectTipoTramite;
    private String codigoTipoTramite;

    public PedidoBean() {
        //--------------
        //Se inician algunos atributos de la clase:
        //Esta operación es común a todos los roles.
        //--------------
        canalesAtencion = new ArrayList<CanalAtencionVO>();
        selectCanalesAtencion = new ArrayList<SelectItem>();

        codigoGrupo = CODIGO_GRUPO_PEDIDOS;

        grupos = new ArrayList<GrupoVO>();
        subgrupos = new ArrayList<SubGrupoVo>();
        tiposubgrupos = new ArrayList<TipoSubGrupoVO>();
        clases = new ArrayList<ClaseVO>();

        selectGrupos = new ArrayList<SelectItem>();
        selectSubGrupos = new ArrayList<SelectItem>();
        selectTipoSubGrupos = new ArrayList<SelectItem>();
        selectClases = new ArrayList<SelectItem>();

        selectTipoServicio = new ArrayList<SelectItem>();
        listaServicioPrestado = new ArrayList<ServicioPrestadoVO>();

        selectTipoRespuesta = new ArrayList<SelectItem>();
        listaTipoRespuesta = new ArrayList<TipoRespuestaVO>();
        codTipoRespuesta = new String();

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
        //Se obtiene el rol del usuario
        rolUsuario = -1;
        obtenerRolUsuario();
        //Se inician los indicadores de creación
        yaCreoPqr = false;
        yaCreoVersionPqr = false;
        yaUsuarioInicialAsignado = false;

        accionesResponsable = new ArrayList<GruposTecnicosVO>();
        selectAccionesResponsable = new ArrayList<SelectItem>();
        tecnicosAccionResponsable = new ArrayList();
        selectTecnicosAccionResponsable = new ArrayList<SelectItem>();




        //--------------
        //Se deshabilitan campos y se muestran pestañas dependiendo del rol
        //del usuario que inició la sesión
        definirPermisosRolPQRVerbal();

        //--------------
        //Se llama al método que carga los datos en pantalla dependiendo del
        //usuario
        cargarDatosPantalla();

        /*
         FacesContext context = FacesContext.getCurrentInstance();
         AlertasManagedBean myBean2 = (AlertasManagedBean) FacesContext.getCurrentInstance().getExternalContext()
         .getSessionMap().get("alertasManagedBean");
         */

        //Se establece el atributo en sesión con el nombre de este bean para que
        //sea eliminado al navegar a otra opción del menú
        registrarBean("pedidosBean");
    }

    //-------------------------------------------------------O
    //Métodos privados
    //-------------------------------------------------------O
    /**
     * Método privado que a partir del rol del usuario que inició sesión carga
     * los datos en pantalla
     */
    private void cargarDatosPantalla() {
        //--------------
        //Se asignan los valores predeterminados a los campos en el formulario
        //--------------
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
        //Pánel: CANAL DE ATENCIÓN
        codigoCanalAtencion = datosTecnicoReceptor.getCanal();
        nombreCanalAtencion = (objetoPqrbo.obtenerCanalAtencionPorCodigo(codigoCanalAtencion)).getNombreCanal();

        mostrarPestResp = false;
        mostrarPanelRespTecReceptor = true;
        /*
         if (!codigoCanalAtencion.equals("3")) {
         //Si el canal de atención es diferente de ESCRITO entonces
         //se muestra la pestaña de respuesta
         mostrarPestResp = true;
         mostrarPanelRespTecReceptor = true;
         }
         */

        //Pánel: CLASIFICACIÓN
        //Se obtiene la lista de grupos de la base de datos
        nombreGrupo = objetoPqrbo.obtenerGrupoPorCodigo(CODIGO_GRUPO_PEDIDOS).getGrupo();
        //La lista de grupos obtenida se asigna al objeto que la llenará
        //en el formulario
        this.llenarSelectItemsGrupos();
        //Se actualiza la lista sub-grupos
        this.llenarSelectItemsSubGrupos(Integer.parseInt(codigoGrupo));
        //Se actualiza la fecha de vencimiento
        actualizarFechaVencimientoSolicitud(codigoGrupo);
        //Pánel: RESPONSABLE
        //Por defecto no se mostrarán las listas para Acción y Técnico responsable
        mostrarListasAccion = false;
        //Se llama al método que cargará la lista de acciones para la PQR
        llenarListaAccionesResponsable();
        //Pánel: RESPUESTA
        //Se define el texto por defecto para la fecha en este pánel
        textoFechaPanelRespuesta = "Fecha notificación";

        //llena la lista del tipo de servicio
        this.llenarListaTipoServicio();
        llenarTipoTramite();
        llenarTipoRespuesta();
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
     * Método que obtiene y asigna la lista de canales de atención obtenida de
     * la base de datos.
     */
    private void llenarCanalesAtencion() {
        canalesAtencion = objetoPqrbo.obtenerCanalAtenciones();
        if (null != canalesAtencion) {
            selectCanalesAtencion = new ArrayList<SelectItem>();
            for (CanalAtencionVO canalAtencionVO : canalesAtencion) {
                selectCanalesAtencion.add(new SelectItem(canalAtencionVO.getCodigoCanal(), canalAtencionVO.getNombreCanal()));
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
        //Por defecto se deshabilitan todos los campos y pestañas
        mostrarPanelRespTecEjecutor = false;
        mostrarPanelTrasAResponsable = false;

        deshabPanelResponsable = true;

        //TÉCNICO RECEPTOR: Crea PQRs
        deshabPanelDatosUsuario = false;
        deshabPanelClasificacion = false;
        deshabPanelCanalAtencion = false;
        mostrarPestResp = true;
        mostrarPanelRespTecReceptor = true;
    }

    /**
     * Método que a partir del código de subgrupo recibido como parámetro
     * determina si se debe mostrar o no el pánel de Traspaso a responsable
     *
     * @param codigoSub
     */
    private void seMuestraTrasAResponsable(String codigoSub) {
        mostrarPanelTrasAResponsable = false;
        if (null != codigoSub && codigoSub.equals(CODIGO_SUBGRUPO_INFO_USUARIO)) {
            mostrarPanelTrasAResponsable = true;
            mostrarListasAccion = true;
            pqrVerbalVO.setResponsable(datosTecnicoReceptor.getCodigoUsuario());
            pqrVerbalVO.setNombreEstadoResponsable("Activo");
        }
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

    private void llenarTipoTramite() {
        listaTipoTramite = objetoPqrbo.obtenerTipoTramite();
        for (TipoTramiteVO tipotr : listaTipoTramite) {
            selectTipoTramite.add(new SelectItem(tipotr.getIdTipoTramite(), tipotr.getNombreTipoTramite()));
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
        pqrVerbalVO.setClaseCodigo("" + codigoClase);
        pqrVerbalVO.setTipoCanal(codigoCanalAtencion);
        SolicitanteVO solicitanteVO = new SolicitanteVO();
        solicitanteVO.setNombre(pqrVerbalVO.getSolicitante().getNombreCompleto());
        solicitanteVO.setDireccion(pqrVerbalVO.getSolicitante().getDireccion());
        solicitanteVO.setCedula(Integer.parseInt(pqrVerbalVO.getSolicitante().getIdentificacion()));
        solicitanteVO.setTelefono(pqrVerbalVO.getSolicitante().getTelefono());
        solicitanteVO.setApellido("");
        solicitanteVO.setCorreoElectronico(pqrVerbalVO.getSolicitante().getCorreoElectronico());
        pqrVerbalVO.setSolicitante(solicitanteVO);
        try {
            idProceso = objetoPqrbo.guardarPqrVerbal(pqrVerbalVO);
            this.yaCreoPqr = true;
        } catch (Exception ex) {
            this.yaCreoPqr = false;
            log.error("Error al guardar la PQR - PedidoBean");
        }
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
        if (CODIGO_GRUPO_ATENCIONES.equals(codigoGrupo)) {
            //Si el grupo seleccionado es Atenciones o Quejas o Daño a terceros:
            //1. Se asigna la PQR al usuario de ventanilla
            //return objetoPqrbo.asignarUsuarioAtencion(idProceso, datosTecnicoReceptor.getCodigoUsuario());
            return objetoPqrbo.asignarTecnico(idProceso, datosTecnicoReceptor.getCodigoUsuario());
        } else {
            //Si el grupo seleccionado es Reclamaciones o Peticiones:
            //1. Se asigna la PQR a un técnico seleccionado por el sistema
            //return objetoPqrbo.asignarUsuarioAtencion(idProceso, datosTecnicoReceptor.getCodigoUsuario());
            //se asigna el mismo tecnico receptor
            return objetoPqrbo.asignarTecnico(idProceso, datosTecnicoReceptor.getCodigoUsuario());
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
                FacesContext.getCurrentInstance().addMessage("pedidosPanelContenedor", new FacesMessage(FacesMessage.SEVERITY_FATAL, mensajeError, null));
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
                FacesContext.getCurrentInstance().addMessage("pedidosPanelContenedor", new FacesMessage(FacesMessage.SEVERITY_FATAL, mensajeError, null));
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
                FacesContext.getCurrentInstance().addMessage("pedidosPanelContenedor", new FacesMessage(FacesMessage.SEVERITY_FATAL, mensajeError, null));
            }
        }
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
        if (!campoStringValido(codigoClase) || Integer.parseInt(codigoClase) <= 0) {
            respuesta = false;
            codigoClase = null;
            mensajeError = "Debe seleccionar una clase de la lista";
            FacesContext.getCurrentInstance().addMessage("selectClase", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }
        if (!campoStringValido(codigoCanalAtencion) || Integer.parseInt(codigoCanalAtencion) <= 0) {
            respuesta = false;
            codigoCanalAtencion = null;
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
            mensajeError = "Es obligatorio introducir el pedido";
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

    public void cambioSubgrupo(ValueChangeEvent e) {
        String codigoSub = e.getNewValue().toString();
        log.info("SUBGRUPO COD " + codigoSub);

        //Se limpian los atributos afectados por el cambio de sub-grupo
        clases.clear();
        tiposubgrupos.clear();
        selectClases.clear();
        selectTipoSubGrupos.clear();
        codigoClase = null;
        codigoTipoSubgrupo = null;
        mostrarComboTipoSubGrupo = false;

        if (codigoSub != null && !codigoSub.equals("")
                && Integer.valueOf(codigoSub) > 0) {
            seMuestraTrasAResponsable(codigoSub);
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
     * Método que asigna la clase seleccionada al atributo codigoClase.
     *
     * @param eventoListaClase
     */
    public void cambioClase(ValueChangeEvent eventoListaClase) {
        if (eventoListaClase != null && eventoListaClase.getNewValue() != null
                && !eventoListaClase.getNewValue().toString().equals("-1")) {
            codigoClase = eventoListaClase.getNewValue().toString();

            //se detecta si la clase seleccionada tiene que reportar acciones
            // si debe reportar acciones se activa 
            for (ClaseVO clase : clases) {
                if (("" + clase.getCodigo()).equals(codigoClase)) {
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
     * Método que asigna el canal seleccionado al atributo codigoCanalAtencion.
     *
     * @param eventoListaCanalAtencion
     */
    public void cambioCanalAtencion(ValueChangeEvent eventoListaCanalAtencion) {
        if (eventoListaCanalAtencion != null && eventoListaCanalAtencion.getNewValue() != null
                && !eventoListaCanalAtencion.getNewValue().toString().equals("-1")) {
            codigoCanalAtencion = eventoListaCanalAtencion.getNewValue().toString();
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

    /**
     * Aplica para cambio tipo sub grupo cuando éste combo se muestre
     *
     * @param e
     */
    public void cambioTipoSubgrupo(ValueChangeEvent eventoListaTipoSubgrupo) {
        //Se limpian los atributos afectados por el cambio de tipo sub-grupo
        clases.clear();
        selectClases.clear();
        codigoClase = null;

        if (eventoListaTipoSubgrupo != null && eventoListaTipoSubgrupo.getNewValue() != null
                && !eventoListaTipoSubgrupo.getNewValue().toString().equals("-1")) {
            String codigoTipoSub = eventoListaTipoSubgrupo.getNewValue().toString();

            log.info("Tipo Sub Grupo COD " + codigoTipoSub);

            if (codigoTipoSub != null && !codigoTipoSub.equals("")) {
                this.llenarSelectItemsClases(Integer.parseInt(codigoTipoSub));
            }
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

    public void asignarAcciones() {
        if (accionesOrden != null && !accionesOrden.trim().replace(" ", "").equals("")) {
            pqrVerbalVO.setAccionesOrden(accionesOrden);
            RequestContext rc = RequestContext.getCurrentInstance();
            rc.execute("popUpAcciones.hide()");
        } else {
            FacesContext.getCurrentInstance().addMessage("panelAcciones", new FacesMessage(FacesMessage.SEVERITY_FATAL, "Describa las acciones", null));
        }
    }

    public void guardarSolicitud() {

        pqrVerbalVO.setTipoServicio(codigoTipoSer);
        pqrVerbalVO.setTipoTramite(codigoTipoTramite);
        if(mostrarPanelAcciones){
        pqrVerbalVO.setAccionesOrden(accionesOrden);
        }

        archivoTicket = null;
        if (!yaCreoPqr) {
            if (camposObligatoriosCompletosGuardar()) {
                crearPQR();
                if (null != idProceso && !"".equals(idProceso)) {
                    //Se creó la PQR:
                    //yaCreoPqr = true;
                    yaUsuarioInicialAsignado = false;
                    deshabPanelClasificacion = true;
                    deshabPanelDatosUsuario = true;
                } else {
                    String mensajeError = "No se pudo registrar la solicitud";
                    FacesContext.getCurrentInstance().addMessage("pedidosPanelContenedor", new FacesMessage(FacesMessage.SEVERITY_FATAL, mensajeError, null));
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
                if (CODIGO_GRUPO_ATENCIONES.equals(codigoGrupo)) {
                } else {
                    terminarCreacionPQR();
                    return;
                }
            } else {
                //Se muestra el mensaje de error
                yaCreoPqr = false;
                String mensajeError = datosUsuarioAsignado.getEstadoOperacionVO().getMensaje();
                FacesContext.getCurrentInstance().addMessage("pedidosPanelContenedor", new FacesMessage(FacesMessage.SEVERITY_FATAL, mensajeError, null));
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

        //--Se limpia el pánel del USUARIO:
        pqrVerbalVO = new PQRVerbalVO();
        pqrVerbalVO.setUsuarioMaestro(new SolicitanteVO());
        pqrVerbalVO.setSolicitante(new SolicitanteVO());
        //--Se limpia el pánel de CLASIFICACIÓN:
        mostrarComboTipoSubGrupo = false;
        selectTipoSubGrupos.clear();
        codigoTipoSubgrupo = null;
        codigoSubgrupo = null;
        codigoClase = null;
        selectClases.clear();
        //--Se limpia el pánel de RESPUESTA
        textoFechaPanelRespuesta = "Fecha notificación";
        //--Se limpia el pánel de RESPONSABLE
        mostrarListasAccion = false;
        codigoAccion = "-1";
        selectTecnicosAccionResponsable.clear();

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
     * metodo que muestra un panel de acciones a realizar si la clase
     * seleccionada tiene el campo accion operacion diferente de nulo, es decir
     * si se genera proceso.
     *
     * @param codClase
     */
    public void validarAcciones() {
        for (ClaseVO clase : clases) {
            if (("" + clase.getCodigo()).equals(codigoClase)) {
                if (clase.getAccionOperacion() != null && !clase.getAccionOperacion().equals("")) {
                    mostrarPanelAcciones = true;
                    break;
                } else {
                    mostrarPanelAcciones = false;
                }
            }
        }

        if (mostrarPanelAcciones) {
            RequestContext rc = RequestContext.getCurrentInstance();
            rc.execute("popUpAcciones.show()");
        }
    }

    //-------------------------------------------------------O
    //Métodos GET y SET para los atributos de la clase
    //-------------------------------------------------------O
    public PQRVerbalVO getPqrVerbalVO() {
        return pqrVerbalVO;
    }

    public void setPqrVerbalVO(PQRVerbalVO pqrVerbalVO) {
        this.pqrVerbalVO = pqrVerbalVO;
    }

    public String getIdProceso() {
        return idProceso;
    }

    public void setIdProceso(String idProceso) {
        this.idProceso = idProceso;
    }

    public UsuarioVO getDatosTecnicoReceptor() {
        return datosTecnicoReceptor;
    }

    public void setDatosTecnicoReceptor(UsuarioVO datosTecnicoReceptor) {
        this.datosTecnicoReceptor = datosTecnicoReceptor;
    }

    public UsuarioVO getDatosTecnicoEjecutor() {
        return datosTecnicoEjecutor;
    }

    public void setDatosTecnicoEjecutor(UsuarioVO datosTecnicoEjecutor) {
        this.datosTecnicoEjecutor = datosTecnicoEjecutor;
    }

    public boolean isMostrarPestResp() {
        return mostrarPestResp;
    }

    public void setMostrarPestResp(boolean mostrarPestResp) {
        this.mostrarPestResp = mostrarPestResp;
    }

    public boolean isMostrarPanelTrasAResponsable() {
        return mostrarPanelTrasAResponsable;
    }

    public void setMostrarPanelTrasAResponsable(boolean mostrarPanelTrasAResponsable) {
        this.mostrarPanelTrasAResponsable = mostrarPanelTrasAResponsable;
    }

    public boolean isDeshabPanelDatosUsuario() {
        return deshabPanelDatosUsuario;
    }

    public void setDeshabPanelDatosUsuario(boolean deshabPanelDatosUsuario) {
        this.deshabPanelDatosUsuario = deshabPanelDatosUsuario;
    }

    public boolean isDeshabPanelCanalAtencion() {
        return deshabPanelCanalAtencion;
    }

    public void setDeshabPanelCanalAtencion(boolean deshabPanelCanalAtencion) {
        this.deshabPanelCanalAtencion = deshabPanelCanalAtencion;
    }

    public boolean isDeshabPanelClasificacion() {
        return deshabPanelClasificacion;
    }

    public void setDeshabPanelClasificacion(boolean deshabPanelClasificacion) {
        this.deshabPanelClasificacion = deshabPanelClasificacion;
    }

    public boolean isDeshabPanelResponsable() {
        return deshabPanelResponsable;
    }

    public void setDeshabPanelResponsable(boolean deshabPanelResponsable) {
        this.deshabPanelResponsable = deshabPanelResponsable;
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

    public List<SelectItem> getSelectTipoSubGrupos() {
        return selectTipoSubGrupos;
    }

    public void setSelectTipoSubGrupos(List<SelectItem> selectTipoSubGrupos) {
        this.selectTipoSubGrupos = selectTipoSubGrupos;
    }

    public List<SelectItem> getSelectClases() {
        return selectClases;
    }

    public void setSelectClases(List<SelectItem> selectClases) {
        this.selectClases = selectClases;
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

    public String getCodigoClase() {
        return codigoClase;
    }

    public void setCodigoClase(String codigoClase) {
        this.codigoClase = codigoClase;
    }

    public boolean isMostrarComboTipoSubGrupo() {
        return mostrarComboTipoSubGrupo;
    }

    public void setMostrarComboTipoSubGrupo(boolean mostrarComboTipoSubGrupo) {
        this.mostrarComboTipoSubGrupo = mostrarComboTipoSubGrupo;
    }

    public String getCodigoAccion() {
        return codigoAccion;
    }

    public void setCodigoAccion(String codigoAccion) {
        this.codigoAccion = codigoAccion;
    }

    public List<SelectItem> getSelectAccionesResponsable() {
        return selectAccionesResponsable;
    }

    public void setSelectAccionesResponsable(List<SelectItem> selectAccionesResponsable) {
        this.selectAccionesResponsable = selectAccionesResponsable;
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

    public String getIdCuenta() {
        return idCuenta;
    }

    public void setIdCuenta(String idCuenta) {
        this.idCuenta = idCuenta;
    }

    public String getTextoFechaPanelRespuesta() {
        return textoFechaPanelRespuesta;
    }

    public void setTextoFechaPanelRespuesta(String textoFechaPanelRespuesta) {
        this.textoFechaPanelRespuesta = textoFechaPanelRespuesta;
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

    public String getCodigoTipoSubgrupo() {
        return codigoTipoSubgrupo;
    }

    public void setCodigoTipoSubgrupo(String codigoTipoSubgrupo) {
        this.codigoTipoSubgrupo = codigoTipoSubgrupo;
    }

    public DefaultStreamedContent getArchivoTicket() {
        return archivoTicket;
    }

    public void setArchivoTicket(DefaultStreamedContent archivoTicket) {
        this.archivoTicket = archivoTicket;
    }

    public String getNombreCanalAtencion() {
        return nombreCanalAtencion;
    }

    public void setNombreCanalAtencion(String nombreCanalAtencion) {
        this.nombreCanalAtencion = nombreCanalAtencion;
    }

    public String getNombreGrupo() {
        return nombreGrupo;
    }

    public void setNombreGrupo(String nombreGrupo) {
        this.nombreGrupo = nombreGrupo;
    }

    public boolean isMostrarPanelAcciones() {
        return mostrarPanelAcciones;
    }

    public void setMostrarPanelAcciones(boolean mostrarPanelAcciones) {
        this.mostrarPanelAcciones = mostrarPanelAcciones;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public String getCodigoTipoSer() {
        return codigoTipoSer;
    }

    public void setCodigoTipoSer(String codigoTipoSer) {
        this.codigoTipoSer = codigoTipoSer;
    }

    public List<SelectItem> getSelectTipoServicio() {
        return selectTipoServicio;
    }

    public void setSelectTipoServicio(List<SelectItem> selectTipoServicio) {
        this.selectTipoServicio = selectTipoServicio;
    }

    public List<SelectItem> getSelectTipoRespuesta() {
        return selectTipoRespuesta;
    }

    public void setSelectTipoRespuesta(List<SelectItem> selectTipoRespuesta) {
        this.selectTipoRespuesta = selectTipoRespuesta;
    }

    public List<SelectItem> getSelectTipoTramite() {
        return selectTipoTramite;
    }

    public void setSelectTipoTramite(List<SelectItem> selectTipoTramite) {
        this.selectTipoTramite = selectTipoTramite;
    }

    public String getCodigoTipoTramite() {
        return codigoTipoTramite;
    }

    public void setCodigoTipoTramite(String codigoTipoTramite) {
        this.codigoTipoTramite = codigoTipoTramite;
    }
    
    
}
