/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import co.com.microshif.negocio.PQRBO;
import co.com.microshif.VO.CanalAtencionVO;
import co.com.microshif.VO.EstadoOperacionVO;
import co.com.microshif.VO.GruposTecnicosVO;
import co.com.microshif.VO.RolesVO;
import co.com.microshif.VO.UsuarioVO;
import java.util.ArrayList;
import java.util.List;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;

/**
 *
 * @author HOME
 */
@ManagedBean
@SessionScoped
public class CrearUsuarioBean extends BaseBean {

    private List<RolesVO> listaRolesVO;
    private List<CanalAtencionVO> listaCanalVo;
    private List<SelectItem> selectRoles;
    private List<SelectItem> selectCanal;
    private PQRBO pqrBO;
    //Variable que se usa para validar si el usuario está
    //activo=1 o inactivo=0
    private Integer activo;
    private String grupoTecnicoSeleccionado;
    private List<String> grupoRolesSeleccionados;
    private List<SelectItem> selectGruposTecnicos;
    private List<GruposTecnicosVO> listaGruposTecnicos;
    private boolean esOperador;
    private boolean mostrarListaGruposTecnicos;
    private boolean mostrarListaCanalAtencion;
    private UsuarioVO nuevoUsuario;

    //-------------------------------------------------------O
    //Constructor
    //-------------------------------------------------------O
    public CrearUsuarioBean() {

        nuevoUsuario = new UsuarioVO();
        listaRolesVO = new ArrayList<RolesVO>();
        pqrBO = new PQRBO();
        selectRoles = new ArrayList<SelectItem>();
        listarRoles();
        grupoTecnicoSeleccionado = new String();
        listaGruposTecnicos = new ArrayList<GruposTecnicosVO>();
        selectGruposTecnicos = new ArrayList<SelectItem>();
        obtenerGrupoRoles();
        listaCanalVo = new ArrayList<CanalAtencionVO>();
        selectCanal = new ArrayList<SelectItem>();
        listarCanales();

        esOperador = false;
        mostrarListaGruposTecnicos = false;
        mostrarListaCanalAtencion = false;

        //Se establece el atributo en sesión con el nombre de este bean para que
        //sea eliminado al navegar a otra opción del menú
        registrarBean("crearUsuarioBean");
    }

    //-------------------------------------------------------O
    //Métodos privados
    private void listarRoles() {
        try {
            listaRolesVO = pqrBO.obtenerRoles();
            if (!listaRolesVO.isEmpty()) {
                for (RolesVO roles : listaRolesVO) {
                    selectRoles.add(new SelectItem(roles.getIdRol(), roles.getNombreRol()));
                }
            } else {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, ".:: ERROR ::.", "No se pudieron obtener los roles."));
            }
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, ".:: ERROR ::.",
                    "Se ha producido una excepción\n" + e.getMessage()));
        }
    }

    private void obtenerGrupoRoles() {
        List<GruposTecnicosVO> listaGruposTecnicos = null;
        listaGruposTecnicos = pqrBO.obtenerGrupoRoles();
        if (listaGruposTecnicos != null && !listaGruposTecnicos.isEmpty()) {
            for (GruposTecnicosVO gruposTecnicosVO : listaGruposTecnicos) {
                selectGruposTecnicos.add(new SelectItem(gruposTecnicosVO.getGrupoTecnico(), gruposTecnicosVO.getNombreGrupoTecnico()));
            }
        }
    }

    private void listarCanales() {
        try {
            listaCanalVo = pqrBO.obtenerCanalAtenciones();
            if (!listaCanalVo.isEmpty()) {
                for (CanalAtencionVO canal : listaCanalVo) {
                    selectCanal.add(new SelectItem(canal.getCodigoCanal(), canal.getNombreCanal()));
                }
            } else {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, ".:: ERROR ::.", "No se pudieron obtener los Canales de atención."));
            }
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, ".:: ERROR ::.",
                    "Se ha producido una excepción\n" + e.getMessage()));
        }
    }

    /**
     * Método privado que verifica que los campos obligatorios del formulario
     * estén diligenciados
     */
    private boolean camposObligatoriosCrearUsuario() {
        boolean respuesta = true;
        String mensajeError = "";

        //Se verifica que se haya seleccionado un Área para el requerimiendo
        if (!campoStringValido(nuevoUsuario.getNombres())) {
            respuesta = false;
            nuevoUsuario.setNombres(null);
            mensajeError = "Los nombres del usuario son obligatorios";
            FacesContext.getCurrentInstance().addMessage("inputNombres", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }
        if (!campoStringValido(nuevoUsuario.getApellidos())) {
            respuesta = false;
            nuevoUsuario.setApellidos(null);
            mensajeError = "Los apellidos del usuario son obligatorios";
            FacesContext.getCurrentInstance().addMessage("inputApellidos", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }
        if (!campoStringValido(nuevoUsuario.getCedula())) {
            respuesta = false;
            nuevoUsuario.setCedula(null);
            mensajeError = "La cédula del usuario es obligatoria";
            FacesContext.getCurrentInstance().addMessage("inputCedula", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }
        if (!campoStringValido(nuevoUsuario.getDireccion())) {
            respuesta = false;
            nuevoUsuario.setDireccion(null);
            mensajeError = "La dirección del usuario es obligatoria";
            FacesContext.getCurrentInstance().addMessage("inputDireccion", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }
        if (!campoStringValido(nuevoUsuario.getEmail())) {
            respuesta = false;
            nuevoUsuario.setEmail(null);
            mensajeError = "La dirección de correo electrónico es obligatoria";
            FacesContext.getCurrentInstance().addMessage("email", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }
        if (!campoStringValido(nuevoUsuario.getCodigoUsuario())) {
            respuesta = false;
            nuevoUsuario.setCodigoUsuario(null);
            mensajeError = "El código de usuario es obligatorio";
            FacesContext.getCurrentInstance().addMessage("inputCodigoUsuario", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }
        if (!campoStringValido(nuevoUsuario.getContrasenaUsuario())) {
            respuesta = false;
            nuevoUsuario.setContrasenaUsuario(null);
            mensajeError = "La contraseña de usuario es obligatoria";
            FacesContext.getCurrentInstance().addMessage("inputContrasenaUsuario", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }
        if (nuevoUsuario.getRol() <= 0) {
            respuesta = false;
            nuevoUsuario.setRol(0);
            mensajeError = "El rol del usuario es obligatorio";
            FacesContext.getCurrentInstance().addMessage("inputRol", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        } else {
            if (nuevoUsuario.getRol() == 2
                    && !campoStringValido(nuevoUsuario.getCanal())) {
                respuesta = false;
                nuevoUsuario.setCanal(null);
                mensajeError = "El canal de atención es obligatorio";
                FacesContext.getCurrentInstance().addMessage("inputCanal", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
            }else if (nuevoUsuario.getRol() != 2 
                    && nuevoUsuario.getGrupoTecnicos() <= 0) {
                respuesta = false;
                nuevoUsuario.setGrupoTecnicos(0);
                mensajeError = "El grupo técnico es obligatorio";
                FacesContext.getCurrentInstance().addMessage("GrupoTecnico", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
            }
        }
        if (this.activo <= 0) {
            respuesta = false;
            activo = 0;
            mensajeError = "Debe seleccionar si el usuario está activo o inactivo";
            FacesContext.getCurrentInstance().addMessage("opciones", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeError, null));
        }

        return respuesta;
    }

    //-------------------------------------------------------O
    //Métodos públicos
    //-------------------------------------------------------O
    public void crearUsuario() {
        if (camposObligatoriosCrearUsuario()) {
            String mensaje = "";
            EstadoOperacionVO estadoOperacionVO = null;
            try {
                nuevoUsuario.setActivo((activo == 1) ? true : false);
                nuevoUsuario.setEsOperador((esOperador) ? "S" : "N");
                estadoOperacionVO = pqrBO.crearUsuario(this.nuevoUsuario);

                if (estadoOperacionVO.getCodigoResultado() == 1) {
                    nuevoUsuario = new UsuarioVO();
                    activo = 0;

                    mensaje = estadoOperacionVO.getMensaje();
                } else if (estadoOperacionVO.getCodigoResultado() == 0) {
                    mensaje = estadoOperacionVO.getMensaje().concat("\n").concat(estadoOperacionVO.getMotivo());
                }

            } catch (Exception e) {
                mensaje = estadoOperacionVO.getMensaje().concat("\n").concat(estadoOperacionVO.getMotivo());
            }

            FacesContext.getCurrentInstance().addMessage("mensajeUsuarioCreado", new FacesMessage(FacesMessage.SEVERITY_INFO, mensaje, null));
        }
    }

    /**
     * Método que establece el estado Activo del usuario a crear
     */
    public void cambioActivo(ValueChangeEvent e) {
        if (e != null && e.getNewValue() != null && !"".equals(e.getNewValue().toString())) {
            this.activo = Integer.parseInt(e.getNewValue().toString());
        }
    }

    /**
     * Método que determina si se debe mostrar o no la lista desplegable de
     * selección de canal de atención
     *
     * @param e El evento con el código del canal seleccionado
     */
    public void mostrarComboCanal(ValueChangeEvent e) {
        if (e != null && e.getNewValue() != null && !e.getNewValue().toString().equals("")) {
            boolean x = Boolean.parseBoolean(e.getNewValue().toString());
            esOperador = x;
        }
    }

    /**
     *
     *
     * @param e
     */
    public void cambioRol(ValueChangeEvent e) {
        esOperador = false;
        mostrarListaCanalAtencion = false;
        mostrarListaGruposTecnicos = false;
        if (e != null && e.getNewValue() != null
                && !e.getNewValue().toString().equals("")) {
            int codigoRol = (Integer) e.getNewValue();
            if (codigoRol == 2) {
                //Si se va a crear un Técnico receptor entonces debe desaparecer
                //la lista para el grupo técnico
                esOperador = true;
                mostrarListaCanalAtencion = true;
            } else {
                //Si se va a crear un técnico ejecutor o P3 la lista de grupos
                //técnicos debe aparecer
                mostrarListaGruposTecnicos = true;
            }
        }
    }

    /**
     * Método que deja el formulario en su estado original
     */
    @Override
    public void limpiarFormulario() {
        this.activo = 0;
        this.nuevoUsuario = new UsuarioVO();

        esOperador = false;
        mostrarListaGruposTecnicos = false;
        mostrarListaCanalAtencion = false;
    }

    //-------------------------------------------------------O
    //Métodos GET y SET para los atributos de la clase
    //-------------------------------------------------------O
    public List<SelectItem> getSelectRoles() {
        return selectRoles;
    }

    public void setSelectRoles(List<SelectItem> selectRoles) {
        this.selectRoles = selectRoles;
    }

    public Integer getActivo() {
        return activo;
    }

    public void setActivo(Integer activo) {
        this.activo = activo;
    }

    public List<String> getGrupoRolesSeleccionados() {
        return grupoRolesSeleccionados;
    }

    public void setGrupoRolesSeleccionados(List<String> grupoRolesSeleccionados) {
        this.grupoRolesSeleccionados = grupoRolesSeleccionados;
    }

    public List<SelectItem> getSelectGruposTecnicos() {
        return selectGruposTecnicos;
    }

    public void setSelectGruposTecnicos(List<SelectItem> selectGruposTecnicos) {
        this.selectGruposTecnicos = selectGruposTecnicos;
    }

    public String getGrupoTecnicoSeleccionado() {
        return grupoTecnicoSeleccionado;
    }

    public void setGrupoTecnicoSeleccionado(String grupoTecnicoSeleccionado) {
        this.grupoTecnicoSeleccionado = grupoTecnicoSeleccionado;
    }

    public List<SelectItem> getSelectCanal() {
        return selectCanal;
    }

    public void setSelectCanal(List<SelectItem> selectCanal) {
        this.selectCanal = selectCanal;
    }

    public boolean isEsOperador() {
        return esOperador;
    }

    public void setEsOperador(boolean esOperador) {
        this.esOperador = esOperador;
    }

    public UsuarioVO getNuevoUsuario() {
        return nuevoUsuario;
    }

    public void setNuevoUsuario(UsuarioVO nuevoUsuario) {
        this.nuevoUsuario = nuevoUsuario;
    }

    public boolean isMostrarListaGruposTecnicos() {
        return mostrarListaGruposTecnicos;
    }

    public void setMostrarListaGruposTecnicos(boolean mostrarListaGruposTecnicos) {
        this.mostrarListaGruposTecnicos = mostrarListaGruposTecnicos;
    }

    public boolean isMostrarListaCanalAtencion() {
        return mostrarListaCanalAtencion;
    }

    public void setMostrarListaCanalAtencion(boolean mostrarListaCanalAtencion) {
        this.mostrarListaCanalAtencion = mostrarListaCanalAtencion;
    }
}
