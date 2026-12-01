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
import javax.servlet.http.HttpSession;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.UnselectEvent;

/**
 *
 * @author Salvador Limones
 */
@ManagedBean
@SessionScoped
public class EditarUsuarioBean extends BaseBean {

    private PQRBO pqrBO;
    private UsuarioVO usuarioSeleccionado;
    private List<UsuarioVO> listaUsuarios;
    private List<RolesVO> listaRolesVO;
    private List<SelectItem> selectRoles;
    private List<GruposTecnicosVO> listaGruposTecnicos;
    private List<SelectItem> selectGruposTecnicos;
    private List<CanalAtencionVO> listaCanalVo;
    private List<SelectItem> selectCanal;
    private boolean modificacionRealizada;
    private boolean deshabilitadoBotonEditar;
    private boolean esOperador;
    private UsuarioVO usuarioSeleccionadoOriginal;

    /**
     * Creates a new instance of EditarUsuarioBean
     */
    public EditarUsuarioBean() {
        //Se inician los atributos de la clase
        pqrBO = new PQRBO();
        usuarioSeleccionado = new UsuarioVO();
        listaUsuarios = new ArrayList<UsuarioVO>();
        listaRolesVO = new ArrayList<RolesVO>();
        selectRoles = new ArrayList<SelectItem>();
        listaGruposTecnicos = new ArrayList<GruposTecnicosVO>();
        selectGruposTecnicos = new ArrayList<SelectItem>();
        listaCanalVo = new ArrayList<CanalAtencionVO>();
        selectCanal = new ArrayList<SelectItem>();
        modificacionRealizada = false;
        deshabilitadoBotonEditar = true;
        esOperador = false;
        usuarioSeleccionadoOriginal = new UsuarioVO();
        //Se llenan las listas
        llenarListaUsuarios();
        llenarListaRoles();
        llenarListaGruposTecnicos();
        llenarListaCanales();
        //Se establece el atributo en sesión con el nombre de este bean para que
        //sea eliminado al navegar a otra opción del menú
        registrarBean("editarUsuarioBean");
    }

    /**
     * Método que obtiene la lista de usuarios almacenados en base de datos
     */
    private void llenarListaUsuarios() {
        //Se obtienen los usuarios de base de datos
        listaUsuarios = pqrBO.obtenerListaUsuariosDetallada();
    }

    /**
     * Método que obtiene los roles almacenados en base de datos para mostrarlos
     * en pantalla
     */
    private void llenarListaRoles() {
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

    /**
     * Método que obtiene los grupos técnicos almacenados en base de datos para
     * mostrarlos en pantalla
     */
    private void llenarListaGruposTecnicos() {
        listaGruposTecnicos = pqrBO.obtenerGrupoRoles();
        if (listaGruposTecnicos != null && !listaGruposTecnicos.isEmpty()) {
            for (GruposTecnicosVO gruposTecnicosVO : listaGruposTecnicos) {
                selectGruposTecnicos.add(new SelectItem(gruposTecnicosVO.getGrupoTecnico(), gruposTecnicosVO.getNombreGrupoTecnico()));
            }
        }
    }

    private void llenarListaCanales() {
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
     * Método que realiza una copia del usuario seleccionado para mapear los
     * datos que queden vacíos y así no borrar nada en base de datos
     */
    private void copiarUsuarioSeleccionado() {
        usuarioSeleccionadoOriginal.setCedula(usuarioSeleccionado.getCedula());
        usuarioSeleccionadoOriginal.setApellidos(null);
        usuarioSeleccionadoOriginal.setNombres(usuarioSeleccionado.getNombres());
        usuarioSeleccionadoOriginal.setNombreUsuario(usuarioSeleccionado.getNombreUsuario());
        usuarioSeleccionadoOriginal.setCodigoUsuario(usuarioSeleccionado.getCodigoUsuario());
        usuarioSeleccionadoOriginal.setDireccion(usuarioSeleccionado.getDireccion());
        usuarioSeleccionadoOriginal.setTelefono(usuarioSeleccionado.getTelefono());
        usuarioSeleccionadoOriginal.setCelular(usuarioSeleccionado.getCelular());
        usuarioSeleccionadoOriginal.setEmail(usuarioSeleccionado.getEmail());
        usuarioSeleccionadoOriginal.setRol(usuarioSeleccionado.getRol());
        usuarioSeleccionadoOriginal.setNombreRol(usuarioSeleccionado.getNombreRol());
        usuarioSeleccionadoOriginal.setVacaciones(usuarioSeleccionado.isVacaciones());
        usuarioSeleccionadoOriginal.setIncapacitado(usuarioSeleccionado.isIncapacitado());
        usuarioSeleccionadoOriginal.setActivo(usuarioSeleccionado.isActivo());
        usuarioSeleccionadoOriginal.setGrupoTecnicos(usuarioSeleccionado.getGrupoTecnicos());
        usuarioSeleccionadoOriginal.setNombreGrupoTecnico(usuarioSeleccionado.getNombreGrupoTecnico());
    }

    /**
     * Método privado que hace nulos los campos que no sufrieron cambios en el
     * formulario para que el método que actualiza la base de datos no los tenga
     * en cuenta
     */
    private void limpiarCamposNoEditados() {
        //Se limpian los Sring no modificados
        usuarioSeleccionado.setCedula(cadenasDiferentes(usuarioSeleccionado.getCedula(), usuarioSeleccionadoOriginal.getCedula()));
        usuarioSeleccionado.setContrasenaUsuario(cadenasDiferentes(usuarioSeleccionado.getContrasenaUsuario(), usuarioSeleccionadoOriginal.getContrasenaUsuario()));
        usuarioSeleccionado.setApellidos(null);
        usuarioSeleccionado.setNombres(cadenasDiferentes(usuarioSeleccionado.getNombres(), usuarioSeleccionadoOriginal.getNombres()));
        usuarioSeleccionado.setNombreUsuario(cadenasDiferentes(usuarioSeleccionado.getNombreUsuario(), usuarioSeleccionadoOriginal.getNombreUsuario()));
        usuarioSeleccionado.setDireccion(cadenasDiferentes(usuarioSeleccionado.getDireccion(), usuarioSeleccionadoOriginal.getDireccion()));
        usuarioSeleccionado.setTelefono(cadenasDiferentes(usuarioSeleccionado.getTelefono(), usuarioSeleccionadoOriginal.getTelefono()));
        usuarioSeleccionado.setCelular(cadenasDiferentes(usuarioSeleccionado.getCelular(), usuarioSeleccionadoOriginal.getCelular()));
        usuarioSeleccionado.setEmail(cadenasDiferentes(usuarioSeleccionado.getEmail(), usuarioSeleccionadoOriginal.getEmail()));
        //Si no hubo cambio en el rol o el grupo técnico se envía -1 para que
        //el método que realizará el cambio en base de datos ignore dichos campos
        usuarioSeleccionado.setRol((usuarioSeleccionado.getRol() != usuarioSeleccionadoOriginal.getRol())
                ? usuarioSeleccionado.getRol() : -1);
        usuarioSeleccionado.setGrupoTecnicos((usuarioSeleccionado.getGrupoTecnicos() != usuarioSeleccionadoOriginal.getGrupoTecnicos())
                ? usuarioSeleccionado.getGrupoTecnicos() : -1);
        
    }

    /**
     * Método que compara dos cadenas. Si son diferentes retorna la cadena
     * recibida en el primer parámetro. Si son iguales retorna null.
     *
     * @param cadenaNueva
     * @param cadenaVieja
     * @return
     */
    private String cadenasDiferentes(String cadenaNueva, String cadenaVieja) {
        return (!cadenaNueva.equals(cadenaVieja)) ? cadenaNueva : null;
    }

    /**
     * Método que se ejecuta una vez se han realizado las modificaciones en la
     * base de datos. El método realiza la actualización de los datos en la
     * tabla buscando el usuario modificado.
     */
    private void refrescarUsuarioEnLista() {
        //Una vez se ha realizado la modificación, se busca al usuario seleccionado
        //en la lista de usuarios para actualizar la información que se 
        //mostrará en pantalla
        for (UsuarioVO usuarioVO : listaUsuarios) {
            if (null != usuarioVO.getCodigoUsuario()
                    && usuarioVO.getCodigoUsuario().equals(usuarioSeleccionado.getCodigoUsuario())) {
                if (modificacionRealizada) {
                    //Este método sólo es llamado cuando en base de datos se logró
                    //hacer la modificación
                    mapearUsuarioModificadoAUsuarioTabla(usuarioSeleccionado, usuarioVO);
                } else {
                    //Se llama a este método cuando se cancela la modificación o se produce un error
                    mapearUsuarioOriginalAUsuarioTabla(usuarioSeleccionadoOriginal, usuarioVO);
                }
                break;
            }
        }
    }

    /**
     * Método que mapea los datos del usuario modificado al usuario
     * correspondiente en la tabla. Si alguno de los datos del usuario
     * modificado es nulo por no haber sido alterado en el formulario, éste se
     * tomará de la copia guardada en usuarioSeleccionadoOriginal
     *
     * @param usuarioSeleccionado
     * @param usuarioVO
     */
    private void mapearUsuarioModificadoAUsuarioTabla(UsuarioVO usuarioOrigen, UsuarioVO usuarioDestino) {
        usuarioDestino.setCedula((usuarioOrigen.getCedula() != null) ? usuarioOrigen.getCedula() : usuarioSeleccionadoOriginal.getCedula());
        usuarioDestino.setNombres((usuarioOrigen.getNombres() != null) ? usuarioOrigen.getNombres() : usuarioSeleccionadoOriginal.getNombres());
        usuarioDestino.setNombreUsuario((usuarioOrigen.getNombreUsuario() != null) ? usuarioOrigen.getNombreUsuario() : usuarioSeleccionadoOriginal.getNombreUsuario());
        usuarioDestino.setDireccion((usuarioOrigen.getDireccion() != null) ? usuarioOrigen.getDireccion() : usuarioSeleccionadoOriginal.getDireccion());
        usuarioDestino.setTelefono((usuarioOrigen.getTelefono() != null) ? usuarioOrigen.getTelefono() : usuarioSeleccionadoOriginal.getTelefono());
        usuarioDestino.setCelular((usuarioOrigen.getCelular() != null) ? usuarioOrigen.getCelular() : usuarioSeleccionadoOriginal.getCelular());
        usuarioDestino.setEmail((usuarioOrigen.getEmail() != null) ? usuarioOrigen.getEmail() : usuarioSeleccionadoOriginal.getEmail());
        usuarioDestino.setVacaciones(usuarioOrigen.isVacaciones());
        usuarioDestino.setIncapacitado(usuarioOrigen.isIncapacitado());
        usuarioDestino.setActivo(usuarioOrigen.isActivo());
        if (usuarioOrigen.getRol() > 0) {
            usuarioDestino.setRol(usuarioOrigen.getRol());
            usuarioDestino.setNombreRol(buscarNombreRol(usuarioOrigen.getRol()));
        } else {
            usuarioDestino.setRol(usuarioSeleccionadoOriginal.getRol());
            usuarioDestino.setNombreRol(usuarioSeleccionadoOriginal.getNombreRol());
        }
        if (usuarioOrigen.getGrupoTecnicos() > 0) {
            usuarioDestino.setGrupoTecnicos(usuarioOrigen.getGrupoTecnicos());
            usuarioDestino.setNombreGrupoTecnico(buscarNombreGrupoTecnico(usuarioOrigen.getGrupoTecnicos()));
        } else {
            usuarioDestino.setGrupoTecnicos(usuarioSeleccionadoOriginal.getGrupoTecnicos());
            usuarioDestino.setNombreGrupoTecnico(usuarioSeleccionadoOriginal.getNombreGrupoTecnico());
        }

        if (esOperador) {
            usuarioDestino.setEsOperador("S");
        } else {
            usuarioDestino.setEsOperador("N");
        }
    }

    /**
     * Método que busca el nombre del rol recibido como parámetro
     *
     * @param codigoRol
     * @return
     */
    private String buscarNombreRol(int codigoRol) {
        for (RolesVO rol : listaRolesVO) {
            if (rol.getIdRol() == codigoRol) {
                return rol.getNombreRol();
            }
        }
        return "";
    }

    /**
     * Método que busca el nombre del grupo técnico recibido como parámetro
     *
     * @param codigoGrupoTecnico
     * @return
     */
    private String buscarNombreGrupoTecnico(int codigoGrupoTecnico) {
        for (GruposTecnicosVO grupoTecnico : listaGruposTecnicos) {
            if (grupoTecnico.getGrupoTecnico() == codigoGrupoTecnico) {
                return grupoTecnico.getNombreGrupoTecnico();
            }
        }
        return "";
    }

    /**
     * Método que restaura en la tabla los valores originales del usuario
     * seleccionado
     *
     * @param usuarioOrigen
     * @param usuarioDestino
     */
    private void mapearUsuarioOriginalAUsuarioTabla(UsuarioVO usuarioOrigen, UsuarioVO usuarioDestino) {
        usuarioDestino.setCedula(usuarioSeleccionadoOriginal.getCedula());
        usuarioDestino.setNombres(usuarioSeleccionadoOriginal.getNombres());
        usuarioDestino.setNombreUsuario(usuarioSeleccionadoOriginal.getNombreUsuario());
        usuarioDestino.setDireccion(usuarioSeleccionadoOriginal.getDireccion());
        usuarioDestino.setTelefono(usuarioSeleccionadoOriginal.getTelefono());
        usuarioDestino.setCelular(usuarioSeleccionadoOriginal.getCelular());
        usuarioDestino.setEmail(usuarioSeleccionadoOriginal.getEmail());
        usuarioDestino.setVacaciones(usuarioSeleccionadoOriginal.isVacaciones());
        usuarioDestino.setIncapacitado(usuarioSeleccionadoOriginal.isIncapacitado());
        usuarioDestino.setActivo(usuarioSeleccionadoOriginal.isActivo());
        usuarioDestino.setRol(usuarioSeleccionadoOriginal.getRol());
        usuarioDestino.setGrupoTecnicos(usuarioSeleccionadoOriginal.getGrupoTecnicos());
        if (esOperador) {
            usuarioDestino.setEsOperador("S");
        } else {
            usuarioDestino.setEsOperador("N");
        }
    }

    //-------------------------------------------------------O
    //Métodos públicos
    //-------------------------------------------------------O
    /**
     * Método que asigna el usuario seleccionado en la tabla al atributo
     * usuarioSeleccionado
     *
     * @param eventoSeleccionFila
     */
    public void filaUsuariosSeleccionada(SelectEvent eventoSeleccionFila) {
        //Se asigna el usuario seleccionado
        this.usuarioSeleccionado = (UsuarioVO) eventoSeleccionFila.getObject();
        //Se realiza una copia del usuario seleccionado0i9
        copiarUsuarioSeleccionado();
        //Una vez se ha copiado la información original del usuario seleccionado
        //se borra la contraseña para que ésta no aparezca en el formulario de
        //edición
        this.usuarioSeleccionado.setContrasenaUsuario(null);
        //Se habilita el botón para editar usuario
        deshabilitadoBotonEditar = false;
    }

    /**
     * Método que elimina limpia los datos de usuarioSeleccionado.
     *
     * @param eventoSeleccionFila
     */
    public void filaUsuariosDesSeleccionada(UnselectEvent eventoSeleccionFila) {
        limpiarFormulario();
    }

    public void actualizaCombo(ValueChangeEvent e) {
        if (e != null && e.getNewValue() != null && !e.getNewValue().toString().equals("")) {
            boolean x = Boolean.parseBoolean(e.getNewValue().toString());
            esOperador = x;
        }
    }

    /**
     * Método que toma los datos ingresados en el popup de edición y los envía
     * al método que se encargará de realizar la actualización en base de datos
     */
    public void editarUsuarioSeleccionado() {
        limpiarCamposNoEditados();
        EstadoOperacionVO resultadoOperacion = null;
        try {
            resultadoOperacion = pqrBO.cambiarDatosUsuario(usuarioSeleccionado);
            String mensajeOperacion = resultadoOperacion.getMensaje();
            if (resultadoOperacion != null
                    && resultadoOperacion.getCodigoResultado() == 1) {
                modificacionRealizada = true;
                refrescarUsuarioEnLista();
                limpiarFormulario();
                //Se realizó con satisfacción la modificación
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, mensajeOperacion, null));
            } else {
                cancelarEdicion();
                //Se presentó un error a la hora de modificar en base de datos
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, mensajeOperacion, null));
            }
        } catch (Exception e) {
            cancelarEdicion();
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Se produjo en error en la modificación", null));
        }
    }

    /**
     * Método que se ejecuta cuando se hace clic en el botón Cancelar del popup
     */
    public void cancelarEdicion() {
        //Se vuelve al estado originarl del formulario
        deshabilitadoBotonEditar = true;
        modificacionRealizada = false;
        refrescarUsuarioEnLista();
        limpiarFormulario();
    }

    @Override
    public void limpiarFormulario() {
        deshabilitadoBotonEditar = true;
        modificacionRealizada = false;
        usuarioSeleccionado = new UsuarioVO();
        usuarioSeleccionadoOriginal = new UsuarioVO();
    }

    //-------------------------------------------------------O
    //Métodos GET y SET para los atributos de la clase
    //-------------------------------------------------------O
    public List<UsuarioVO> getListaUsuarios() {
        return listaUsuarios;
    }

    public void setListaUsuarios(List<UsuarioVO> listaUsuarios) {
        this.listaUsuarios = listaUsuarios;
    }

    public List<SelectItem> getSelectRoles() {
        return selectRoles;
    }

    public void setSelectRoles(List<SelectItem> selectRoles) {
        this.selectRoles = selectRoles;
    }

    public List<SelectItem> getSelectGruposTecnicos() {
        return selectGruposTecnicos;
    }

    public void setSelectGruposTecnicos(List<SelectItem> selectGruposTecnicos) {
        this.selectGruposTecnicos = selectGruposTecnicos;
    }

    public UsuarioVO getUsuarioSeleccionado() {
        return usuarioSeleccionado;
    }

    public void setUsuarioSeleccionado(UsuarioVO usuarioSeleccionado) {
        this.usuarioSeleccionado = usuarioSeleccionado;
    }

    public boolean isModificacionRealizada() {
        return modificacionRealizada;
    }

    public void setModificacionRealizada(boolean modificacionRealizada) {
        this.modificacionRealizada = modificacionRealizada;
    }

    public boolean isDeshabilitadoBotonEditar() {
        return deshabilitadoBotonEditar;
    }

    public void setDeshabilitadoBotonEditar(boolean deshabilitadoBotonEditar) {
        this.deshabilitadoBotonEditar = deshabilitadoBotonEditar;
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
}
