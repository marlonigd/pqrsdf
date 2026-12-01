/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import co.com.microshif.negocio.PQRBO;
import co.com.microshif.VO.DatosAdicionalesUsuariosVO;
import co.com.microshif.VO.DatosCuentaVO;
import co.com.microshif.VO.EstadoOperacionVO;
import co.com.microshif.VO.GruposTecnicosVO;
import co.com.microshif.VO.PQRSoporteTecnicoVO;
import co.com.microshif.VO.PqrPqrVO;
import co.com.microshif.VO.TecnicoAsignableVO;
import co.com.microshif.VO.UsuarioVO;
import co.com.microshif.VO.VersionPqrVO;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;
import org.primefaces.context.RequestContext;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.UnselectEvent;
import org.primefaces.model.DefaultStreamedContent;

/**
 *
 * @author HOME
 */
@ManagedBean
@SessionScoped
public class DetalleSolicitudSoportesBean extends BaseBean {
    
    private final static int CODIGO_AREA_TECNICA = 3;
    private final static int CODIGO_AREA_JURIDICA = 5;

    private List<PQRSoporteTecnicoVO> lstpQRSoporteTecnicoVO;
    private PQRBO objetoPqrbo;
    private boolean mostrarPestRespuesta;
    //Atributos para el historial de la solicitud
    private List<VersionPqrVO> historialVersion;
    private PqrPqrVO pqrObtenida;
    private String idProceso;
    private DefaultStreamedContent archivoAnexo;
    private int numeroSiguienteRegistro;
    private VersionPqrVO nuevaVersion;
    private boolean mostrarBotonCrearRequerimiento;
    //Atributos para la creación de un requerimiento
    private boolean mostrarPanelCreacionReq;
    private TecnicoAsignableVO tecnicoSeleccionado;
    private boolean mostrarTecnicos;
    private List<TecnicoAsignableVO> listaTecnicosST;
    private List<SelectItem> selectArea;
    private List<SelectItem> selectGrupoTecnico;
    //Atributos para la respuesta a la solicitud
    private boolean versionCreada;
    //Atributo para fijar si requiere pruebas o no. 
    private int requierePruebas;
  
    
    /**
     * Método constructor
     */
    public DetalleSolicitudSoportesBean() {
        //Se obtiene el VO de la PQRVerbal de sesión
        //Se carga el VO de la PQR en sesión
        objetoPqrbo = new PQRBO();
        mostrarBotonCrearRequerimiento = true;
        mostrarPanelCreacionReq = false;
        mostrarPestRespuesta = true;

        //Se inician los atributos relacionados con la creación de requerimiento
        nuevaVersion = new VersionPqrVO();
        tecnicoSeleccionado = new TecnicoAsignableVO();
        mostrarTecnicos = false;
        listaTecnicosST = new ArrayList<TecnicoAsignableVO>();
        selectArea = new ArrayList<SelectItem>();
        selectGrupoTecnico = new ArrayList<SelectItem>();

        //Se llama al método que carga los datos del formulario
        cargarDatosPantalla();
    }

    //-------------------------------------------------------O
    //Métodos privados
    //-------------------------------------------------------O
    /**
     * Método que carga en pantalla los datos obtenidos de las versiones de la
     * solicitud
     */
    private void cargarDatosPantalla() {
        try {
            //Se obtiene la información de la PQR recibida.
            idProceso = (String) getSesion().getAttribute("idPQRSeleccionada");
            if (null != idProceso) {
                pqrObtenida = objetoPqrbo.obtenerPQRPorIdProceso(idProceso);
                //Se obtiene el listado de versiones de la solicitud y se asigna
                //al historial de versiones de la clase
                historialVersion = pqrObtenida.getPqrVersionPqrList();
                Collections.sort(historialVersion, new Comparator<VersionPqrVO>() {
                    @Override
                    public int compare(VersionPqrVO o1, VersionPqrVO o2) {
                        return (o1.getIdVersionPqr() < o2.getIdVersionPqr()) ? 1 : -1;
                    }
                });


                //Código para probar lo de las versiones
                if (null != historialVersion && !historialVersion.isEmpty()) {
                    numeroSiguienteRegistro = historialVersion.size() + 1;
                    for (VersionPqrVO versionSolicitud : historialVersion) {
                        List<DatosCuentaVO> listaAnexosPrueba = new ArrayList<DatosCuentaVO>();
                        for (int i = 1; i <= 10; i++) {
                            DatosCuentaVO anexoPrueba = new DatosCuentaVO();
                            anexoPrueba.setDireccion("Nombre del archivo " + i);
                            anexoPrueba.setUso("Descripción del archivo " + i);
                            anexoPrueba.setPromedio("ID del archivo " + i);
                            listaAnexosPrueba.add(anexoPrueba);
                        }
                        versionSolicitud.setAnexos(listaAnexosPrueba);
                    }
                }
            }
        } catch (Exception e) {
        }
    }

    /**
     * Método que carga en el formulario de crear requerimiento los datos de
     * listas desplegables y fechas
     */
    private void cargarDatosFormularioCrear() {
        //Se llama al método de asignación de fechas de inicio y vencimiento
        //del requerimiento
        asignarFechasSolicitud(Calendar.getInstance());

        //Se carga la lista de opciones para el Área y el Grupo técnico
        llenarListaArea();
        llenarListaGrupoTecnico();

    }

    /**
     * Este método se encargará de calcular los días en los que el técnico
     * deberá dar solución al requerimiento
     */
    private void asignarFechasSolicitud(Calendar fechaInicio) {
        //La fecha de inicio del requerimiento técnico será la actual
        nuevaVersion.setFechaRegistroVerpqr(fechaInicio.getTime());
        //La fecha de vencimiento del requerimiento técnico se calculará a partir de
        //la fecha actual. Se pasará como parámetro también el número de días a
        //calcular.
        nuevaVersion.setFechaFinalVerpqr(objetoPqrbo.calcularFechaVencimientoReq(fechaInicio, CODIGO_AREA_JURIDICA));
    }

    /**
     * Método que llena la lista de Área para la pantalla: - Soporte técnico -
     * Soporte jurídico
     */
    private void llenarListaArea() {
        selectArea = new ArrayList<SelectItem>();
        selectArea.add(new SelectItem(CODIGO_AREA_TECNICA, "Soporte técnico"));
        selectArea.add(new SelectItem(CODIGO_AREA_JURIDICA, "Soporte jurídico"));
    }

    /**
     * Método que llena la lista de Grupos técnicos
     */
    private void llenarListaGrupoTecnico() {
        List<GruposTecnicosVO> accionesResponsable = objetoPqrbo.obtenerCatalogoGrupoTecnico();
        if (null != accionesResponsable) {
            selectGrupoTecnico = new ArrayList<SelectItem>();
            selectGrupoTecnico.add(new SelectItem("","Sin filtro"));
            for (GruposTecnicosVO accion : accionesResponsable) {
                selectGrupoTecnico.add(new SelectItem(accion.getNombreGrupoTecnico(), accion.getNombreGrupoTecnico()));
            }
        }
    }

    /**
     * Método que verifica si los campos obligatorios para crear el
     * requerimiento han sido llenados
     *
     * @return
     */
    private boolean camposObligatoriosCrear() {
        boolean respuesta = true;
        String mensajeError = "";

        //Se verifica que se haya seleccionado un Área para el requerimiendo
        if (!campoStringValido(nuevaVersion.getNombreTipoSoporteVerPQR())
                || nuevaVersion.getTipoSoporteVerpqr() <= 0) {
            respuesta = false;
            nuevaVersion.setTipoSoporteVerpqr(-1);
            nuevaVersion.setNombreTipoSoporteVerPQR(null);
            mensajeError = "Debe seleccionar una área para el requerimiento";
            FacesContext.getCurrentInstance().addMessage("crearRequerimientoArea", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }

        //Se verifica que se haya seleccionado un técnico para el requerimiento
        if (!campoStringValido(nuevaVersion.getCodigoTecnico())) {
            respuesta = false;
            nuevaVersion.setCodigoTecnico(null);
            mensajeError = "Debe seleccionar un técnico para el requerimiento";
            FacesContext.getCurrentInstance().addMessage("tablaTecnicosRequerimiento", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }

        //Se verifica que se haya escrito una observación para el requerimiento
        if (!campoStringValido(nuevaVersion.getObservacionesVerpqr())) {
            respuesta = false;
            nuevaVersion.setObservacionesVerpqr(null);
            mensajeError = "Debe ingresar una observación para el requerimiento";
            FacesContext.getCurrentInstance().addMessage("areaTextoObservacionesST", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }
        
        //Se verifica que se haya seleccionado si el requerimiento requiere pruebas
        if (requierePruebas!=1 && requierePruebas!=0 ) {
            respuesta = false;
            nuevaVersion.setRequierePruebas(null);
            mensajeError = "Debe seleccionar si el requerimiento requiere pruebas";
            FacesContext.getCurrentInstance().addMessage("requierePruebass", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }
        
        

        return respuesta;
    }

    private void llenarTablaTecnicos(String codigoArea) {
        UsuarioVO datosUsuario = (UsuarioVO) getSesion().getAttribute("usuario");
        if (null != datosUsuario) {
            listaTecnicosST = objetoPqrbo.obtenerTecnicosArea(codigoArea, datosUsuario.getCodigoUsuario());
            if (listaTecnicosST != null && !listaTecnicosST.isEmpty()) {
                mostrarTecnicos = true;
            }
        }
    }

    //-------------------------------------------------------O
    //Métodos públicos
    //-------------------------------------------------------O
    public void clicCrearRequerimiento() {
        //Se muestra el formulario para crear un requerimiento
        mostrarBotonCrearRequerimiento = false;
        mostrarPanelCreacionReq = true;
        //Se inicia el objeto donde se guardarán los datos del formulario para crear el requerimiento
        nuevaVersion = new VersionPqrVO();
        nuevaVersion.setIdVersionPqr(numeroSiguienteRegistro);
        nuevaVersion.setIdproceso(idProceso);

        //Se llama al método que carga los datos para el formulario
        //de creación de requerimiento
        cargarDatosFormularioCrear();

    }

    /**
     * Método que asigna el técnico seleccionado en la tabla al atributo
     * tecnicoSeleccionado
     *
     * @param event
     */
    public void filaTecnicosSeleccionada(SelectEvent eventoTablaTecnicos) {
        this.tecnicoSeleccionado = (TecnicoAsignableVO) eventoTablaTecnicos.getObject();
        nuevaVersion.setCodigoTecnico(tecnicoSeleccionado.getCodigoDetausu());
    }

    /**
     * Método que elimina el técnico seleccionado.
     *
     * @param eventoTablaTecnicos
     */
    public void filaTecnicosDesSeleccionada(UnselectEvent eventoTablaTecnicos) {
        this.tecnicoSeleccionado = (TecnicoAsignableVO) eventoTablaTecnicos.getObject();
    }

    public void cambioArea(ValueChangeEvent eventoListaArea) {
        //Se limpian los datos que dependen de este cambio
        listaTecnicosST = null;
        tecnicoSeleccionado = new TecnicoAsignableVO();
        nuevaVersion.setTipoSoporteVerpqr(-1);
        nuevaVersion.setNombreTipoSoporteVerPQR(null);
        nuevaVersion.setNombreGrupoTecnico(null);
        nuevaVersion.setCodigoTecnico(null);

        //Se oculta la lista de técnicos para el caso en que el usuario haya seleccionado la opción Seleccione
        mostrarTecnicos = false;

        //Se evalúa la selección del usuario para el área del requerimiento a crear
        if (eventoListaArea != null
                && eventoListaArea.getNewValue() != null) {
            mostrarTecnicos = true;
            String codigoAreaSeleccionado = eventoListaArea.getNewValue().toString();
            llenarTablaTecnicos(codigoAreaSeleccionado);
            switch (Integer.parseInt(codigoAreaSeleccionado)) {
                case CODIGO_AREA_TECNICA:
                    nuevaVersion.setTipoSoporteVerpqr(CODIGO_AREA_TECNICA);
                    nuevaVersion.setNombreTipoSoporteVerPQR("Soporte técnico");
                    break;
                case CODIGO_AREA_JURIDICA:
                    nuevaVersion.setTipoSoporteVerpqr(CODIGO_AREA_JURIDICA);
                    nuevaVersion.setNombreTipoSoporteVerPQR("Soporte jurídico");
                    break;
            }
        }
    }

    /**
     * Método que crea el requerimiento a partir de los datos en el formulario o
     * informa a la pantalla si hacen falta campos requeridos
     */
    public void crearRequerimientoTecnico() {
        this.versionCreada = false;
        //Primero se verifica que los campos obligatorios para crear el requerimiento estén diligenciados
        if (camposObligatoriosCrear()) {
            //1. Se guarda la nueva versión
            //asigno si requiere pruebas 
            nuevaVersion.setRequierePruebas(requierePruebas==1?true:false);
            EstadoOperacionVO estadoRespuesta = objetoPqrbo.guardarVersionPQR(nuevaVersion);
            if (estadoRespuesta != null && estadoRespuesta.getCodigoResultado() == 1) {
                //1.1 Se establece el ID para la versión creada
                nuevaVersion.setIdVersionPqr(Integer.parseInt(estadoRespuesta.getMensaje()));
                //2. La versión creada se asigna al técnico seleccionado
                DatosAdicionalesUsuariosVO resultadoAsignacion = objetoPqrbo.asignarTecnicoPruebas(nuevaVersion, nuevaVersion.getCodigoTecnico());
                if (null != resultadoAsignacion && null != resultadoAsignacion.getEstadoOperacionVO()
                        && resultadoAsignacion.getEstadoOperacionVO().getCodigoResultado() == 1) {
                    //Si se asigna el usuario seleccionado a la versión creada, se deshabilita el botón
                    //de creación de requerimientos y se actualiza el historial de versiones
                    mostrarPanelCreacionReq = false;
                    this.versionCreada = true;
                    cargarDatosPantalla();

                    String mensaje = "Se ha creado con éxito el requerimiento";
                    FacesContext.getCurrentInstance().addMessage("mensajeVersionCreada", new FacesMessage(FacesMessage.SEVERITY_INFO, mensaje, null));

                } else {
                    //Si se produjo error a la hora de crear la versión se informa al usuario y se vuelve a habilitar
                    //el botón para crear requerimiento
                    mostrarBotonCrearRequerimiento = true;
                    nuevaVersion = null;

                    String mensaje = "No se ha podido crear el requerimiento";
                    FacesContext.getCurrentInstance().addMessage("mensajeVersionCreada", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensaje, null));

                }
            } else {
                //Si se produjo error a la hora de crear la versión se informa al usuario y se vuelve a habilitar
                //el botón para crear requerimiento
                mostrarBotonCrearRequerimiento = true;
                nuevaVersion = null;

                String mensaje = "No se ha podido crear el requerimiento";
                FacesContext.getCurrentInstance().addMessage("mensajeVersionCreada", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensaje, null));
            }
        }
    }

    /**
     * Método que carga el archivo anexo seleccionado por el usuario
     *
     * @param event
     */
    public void filaAnexoSeleccionada(SelectEvent eventoTablaTecnicos) {
        DatosCuentaVO anexoSeleccionado = (DatosCuentaVO) eventoTablaTecnicos.getObject();
        if (null != anexoSeleccionado) {
            archivoAnexo = generarReporteTicket();
            if (null != archivoAnexo) {
                RequestContext context = RequestContext.getCurrentInstance();
                context.addCallbackParam("archivoAnexoGenerado", true);
            }
        }
    }

    /**
     * Método desvincula el archivo anexo seleccionado por el usuario
     *
     * @param eventoTablaTecnicos
     */
    public void filaAnexoDesSeleccionada(UnselectEvent eventoTablaTecnicos) {
        DatosCuentaVO anexoSeleccionado = (DatosCuentaVO) eventoTablaTecnicos.getObject();
        //Se indica a la página que no hay archivo para descargar
        RequestContext context = RequestContext.getCurrentInstance();
        context.addCallbackParam("archivoAnexoGenerado", false);
    }

    /**
     * Método que guarda una versión de la solicitud en caso de que se asigne a
     * un nuevo técnico (Crear requerimiento) o se dé respuesta.
     */
    public void guardarVersionSolicitud() {
        //Primero se verifica que el usuario haya hecho cambios a la solicitud
        //como darle respuesta a asignar un nuevo técnico
    }

    /**
     * Método que cancela la modificación de la solicitud
     */
    public void cancelar() {
    }

    /**
     * Método que limpia el formulario
     */
    @Override
    public void limpiarFormulario() {
        mostrarBotonCrearRequerimiento = true;
        mostrarPanelCreacionReq = false;
        mostrarPestRespuesta = true;

        //Se inician los atributos relacionados con la creación de requerimiento
        nuevaVersion = new VersionPqrVO();
        tecnicoSeleccionado = new TecnicoAsignableVO();
        mostrarTecnicos = false;
        listaTecnicosST = new ArrayList<TecnicoAsignableVO>();
        selectArea = new ArrayList<SelectItem>();
        selectGrupoTecnico = new ArrayList<SelectItem>();
    }

    //-------------------------------------------------------O
    //Métodos GET y SET para los atributos de la clase
    //-------------------------------------------------------O
    public List<PQRSoporteTecnicoVO> getLstpQRSoporteTecnicoVO() {
        return lstpQRSoporteTecnicoVO;
    }

    public void setLstpQRSoporteTecnicoVO(List<PQRSoporteTecnicoVO> lstpQRSoporteTecnicoVO) {
        this.lstpQRSoporteTecnicoVO = lstpQRSoporteTecnicoVO;
    }

    public List<VersionPqrVO> getHistorialVersion() {
        return historialVersion;
    }

    public void setHistorialVersion(List<VersionPqrVO> historialVersion) {
        this.historialVersion = historialVersion;
    }

    public PqrPqrVO getPqrObtenida() {
        return pqrObtenida;
    }

    public void setPqrObtenida(PqrPqrVO pqrObtenida) {
        this.pqrObtenida = pqrObtenida;
    }

    public String getIdProceso() {
        return idProceso;
    }

    public void setIdProceso(String idProceso) {
        this.idProceso = idProceso;
    }

    public DefaultStreamedContent getArchivoAnexo() {
        return archivoAnexo;
    }

    public void setArchivoAnexo(DefaultStreamedContent archivoAnexo) {
        this.archivoAnexo = archivoAnexo;
    }

    public int getNumeroSiguienteRegistro() {
        return numeroSiguienteRegistro;
    }

    public void setNumeroSiguienteRegistro(int numeroSiguienteRegistro) {
        this.numeroSiguienteRegistro = numeroSiguienteRegistro;
    }

    public boolean isMostrarBotonCrearRequerimiento() {
        return mostrarBotonCrearRequerimiento;
    }

    public void setMostrarBotonCrearRequerimiento(boolean mostrarBotonCrearRequerimiento) {
        this.mostrarBotonCrearRequerimiento = mostrarBotonCrearRequerimiento;
    }

    public boolean isMostrarPanelCreacionReq() {
        return mostrarPanelCreacionReq;
    }

    public void setMostrarPanelCreacionReq(boolean mostrarPanelCreacionReq) {
        this.mostrarPanelCreacionReq = mostrarPanelCreacionReq;
    }

    public boolean isMostrarPestRespuesta() {
        return mostrarPestRespuesta;
    }

    public void setMostrarPestRespuesta(boolean mostrarPestRespuesta) {
        this.mostrarPestRespuesta = mostrarPestRespuesta;
    }

    public VersionPqrVO getNuevaVersion() {
        return nuevaVersion;
    }

    public void setNuevaVersion(VersionPqrVO nuevaVersion) {
        this.nuevaVersion = nuevaVersion;
    }

    public TecnicoAsignableVO getTecnicoSeleccionado() {
        return tecnicoSeleccionado;
    }

    public void setTecnicoSeleccionado(TecnicoAsignableVO tecnicoSeleccionado) {
        this.tecnicoSeleccionado = tecnicoSeleccionado;
    }

    public boolean isMostrarTecnicos() {
        return mostrarTecnicos;
    }

    public void setMostrarTecnicos(boolean mostrarTecnicos) {
        this.mostrarTecnicos = mostrarTecnicos;
    }

    public boolean isVersionCreada() {
        return versionCreada;
    }

    public void setVersionCreada(boolean versionCreada) {
        this.versionCreada = versionCreada;
    }

    public List<TecnicoAsignableVO> getListaTecnicosST() {
        return listaTecnicosST;
    }

    public void setListaTecnicosST(List<TecnicoAsignableVO> listaTecnicosST) {
        this.listaTecnicosST = listaTecnicosST;
    }

    public List<SelectItem> getSelectArea() {
        return selectArea;
    }

    public void setSelectArea(List<SelectItem> selectArea) {
        this.selectArea = selectArea;
    }

    public List<SelectItem> getSelectGrupoTecnico() {
        return selectGrupoTecnico;
    }

    public void setSelectGrupoTecnico(List<SelectItem> selectGrupoTecnico) {
        this.selectGrupoTecnico = selectGrupoTecnico;
    }

    public int getRequierePruebas() {
        return requierePruebas;
    }

    public void setRequierePruebas(int requierePruebas) {
        this.requierePruebas = requierePruebas;
    }

   
    
    
    
}
