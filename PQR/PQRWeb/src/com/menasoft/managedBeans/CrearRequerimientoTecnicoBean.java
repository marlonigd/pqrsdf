/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;


import co.com.microshif.negocio.PQRBO;
import co.com.microshif.VO.GruposTecnicosVO;
import co.com.microshif.VO.TecnicoAsignableVO;
import co.com.microshif.VO.VersionPqrVO;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.UnselectEvent;

/**
 *
 * @author Salvador Limones
 *
 * Este Bean se encarga de mostrar una lista de técnicos disponibles para su
 * asignación a un PQR y permite crear dicha asignación enviando los datos a la
 * base de datos.
 */
@ManagedBean
@SessionScoped
public class CrearRequerimientoTecnicoBean extends BaseBean {
    //-----------------------------------------------O
    //Se definen los atributos de la clase
    //-----------------------------------------------O

    private TecnicoAsignableVO tecnicoSeleccionado;
    private boolean mostrarTecnicos;
    private PQRBO objetoPqrbo;
    private boolean requerimientoCreado;
    private boolean mostrarGrupoTecnico;
    //Atributos de lista para tablas y desplegables
    private List<TecnicoAsignableVO> listaTecnicosST;
    private List<SelectItem> selectArea;
    private List<SelectItem> selectGrupoTecnico;
    //Atributos de datos para guardar en la versión a crear
    private VersionPqrVO nuevaVersion;

    //-------------------------------------------------------O
    //Constructor
    //-------------------------------------------------------O
    public CrearRequerimientoTecnicoBean() {
        super();

        nuevaVersion = new VersionPqrVO();
        tecnicoSeleccionado = new TecnicoAsignableVO();
        mostrarTecnicos = false;
        mostrarGrupoTecnico = false;

        //Se cre el objeto BO para poder usar los métodos del Bean PQR
        objetoPqrbo = new PQRBO();

        //Listas de la pantalla
        listaTecnicosST = new ArrayList<TecnicoAsignableVO>();
        selectArea = new ArrayList<SelectItem>();
        selectGrupoTecnico = new ArrayList<SelectItem>();

        //Se llama al método que cargará los datos de la pantalla
        cargarDatosPantalla();
    }

    //-------------------------------------------------------O
    //Métodos privados
    //-------------------------------------------------------O
    private void cargarDatosPantalla() {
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
        nuevaVersion.setFechaFinalVerpqr(objetoPqrbo.calcularFechaVencimientoReq(fechaInicio, 6));
    }

    /**
     * Método que llena la lista de Área para la pantalla: - Soporte técnico -
     * Soporte jurídico
     */
    private void llenarListaArea() {
        selectArea = new ArrayList<SelectItem>();
        selectArea.add(new SelectItem(4, "Soporte técnico"));
        selectArea.add(new SelectItem(6, "Soporte jurídico"));
    }

    /**
     * Método que llena la lista de Grupos técnicos
     */
    private void llenarListaGrupoTecnico() {
        List<GruposTecnicosVO> accionesResponsable = objetoPqrbo.obtenerCatalogoGrupoTecnico();
        if (null != accionesResponsable) {
            selectGrupoTecnico = new ArrayList<SelectItem>();
            for (GruposTecnicosVO accion : accionesResponsable) {
                selectGrupoTecnico.add(new SelectItem(accion.getNombreGrupoTecnico(), accion.getNombreGrupoTecnico()));
            }
        }
    }

    private void llenarTablaTecnicos(String codigoArea) {
        //listaTecnicosST = objetoPqrbo.obtenerTecnicosArea(codigoArea);
        if (listaTecnicosST != null && !listaTecnicosST.isEmpty()) {
            mostrarTecnicos = true;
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
        if(!campoStringValido(nuevaVersion.getCodigoTecnico())){
            respuesta = false;
            nuevaVersion.setCodigoTecnico(null);
            mensajeError = "Debe seleccionar un técnico para el requerimiento";
            FacesContext.getCurrentInstance().addMessage("tablaTecnicosRequerimiento", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }
        
        //Se verifica que se haya escrito una observación para el requerimiento
        if(!campoStringValido(nuevaVersion.getObservacionesVerpqr())){
            respuesta = false;
            nuevaVersion.setObservacionesVerpqr(null);
            mensajeError = "Debe ingresar una observación para el requerimiento";
            FacesContext.getCurrentInstance().addMessage("areaTextoObservacionesST", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }

        return respuesta;
    }

    //-------------------------------------------------------O
    //Métodos públicos
    //-------------------------------------------------------O
    /**
     * Método que crea el requerimiento a partir de los datos en el formulario o
     * informa a la pantalla si hacen falta campos requeridos
     */
    public void crearRequerimientoTecnico() {
        this.requerimientoCreado = false;
        //Primero se verifica que los campos obligatorios para crear el requerimiento estén diligenciados
        if (camposObligatoriosCrear()) {
            nuevaVersion.setNombreTecnico(tecnicoSeleccionado.getUsuarios().getNombre());
            this.requerimientoCreado = true;
        }
    }

    /**
     * Método que cierra el popup de creación de técnicos y limpia los datos de
     * la clase y los mensajes de campos requeridos
     */
    public void cerrarPopup() {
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
            switch(Integer.parseInt(codigoAreaSeleccionado)){
                case 4:
                    nuevaVersion.setTipoSoporteVerpqr(4);
                    nuevaVersion.setNombreTipoSoporteVerPQR("Soporte técnico");
                    break;
                case 6:
                    nuevaVersion.setTipoSoporteVerpqr(6);
                    nuevaVersion.setNombreTipoSoporteVerPQR("Soporte jurídico");
                    break;
            }
        }
    }

    //-------------------------------------------------------O
    //Métodos GET y SET para los atributos de la clase
    //-------------------------------------------------------O
    public List<TecnicoAsignableVO> getListaTecnicosST() {
        return listaTecnicosST;
    }

    public void setListaTecnicosST(List<TecnicoAsignableVO> listaTecnicosST) {
        this.listaTecnicosST = listaTecnicosST;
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

    public boolean isRequerimientoCreado() {
        return requerimientoCreado;
    }

    public void setRequerimientoCreado(boolean requerimientoCreado) {
        this.requerimientoCreado = requerimientoCreado;
    }

    public boolean isMostrarGrupoTecnico() {
        return mostrarGrupoTecnico;
    }

    public void setMostrarGrupoTecnico(boolean mostrarGrupoTecnico) {
        this.mostrarGrupoTecnico = mostrarGrupoTecnico;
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

    public VersionPqrVO getNuevaVersion() {
        return nuevaVersion;
    }

    public void setNuevaVersion(VersionPqrVO nuevaVersion) {
        this.nuevaVersion = nuevaVersion;
    }
    
}
