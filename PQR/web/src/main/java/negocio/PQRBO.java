/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.negocio;

import co.com.microshif.service.ServiceLocator;
import co.com.microshif.VO.AlertasVO;
import co.com.microshif.VO.BuscarSolicitudVO;
import co.com.microshif.VO.CalcularAlertasVO;
import co.com.microshif.VO.CanalAtencionVO;
import co.com.microshif.VO.ClaseVO;
import co.com.microshif.VO.DatosAdicionalesUsuariosVO;
import co.com.microshif.VO.DatosCuentaVO;
import co.com.microshif.VO.DocumentoPQRVO;
import co.com.microshif.VO.EstadoOperacionVO;
import co.com.microshif.VO.EstadoSolicitudVO;
import co.com.microshif.VO.EstadoUsuarioVO;
import co.com.microshif.VO.GestionarUsuarioVO;
import co.com.microshif.VO.GrupoVO;
import co.com.microshif.VO.GruposTecnicosVO;
import co.com.microshif.VO.MenusVO;
import co.com.microshif.VO.MinutaVO;
import co.com.microshif.VO.PQRVerbalVO;
import co.com.microshif.VO.PasoActualVO;
import co.com.microshif.VO.PqrPqrVO;
import co.com.microshif.VO.RolesVO;
import co.com.microshif.VO.ServicioPrestadoVO;
import co.com.microshif.VO.SolicitanteVO;
import co.com.microshif.VO.SolicitudBuscarSolicitudVO;
import co.com.microshif.VO.SolicitudGrupoTecnicoVO;
import co.com.microshif.VO.SubGrupoVo;
import co.com.microshif.VO.TecnicoAsignableVO;
import co.com.microshif.VO.TipoMinutaVO;
import co.com.microshif.VO.TipoRespuestaVO;
import co.com.microshif.VO.TipoSubGrupoVO;
import co.com.microshif.VO.TipoTramiteVO;
import co.com.microshif.VO.UsuarioVO;
import co.com.microshif.VO.UsuariosVO;
import co.com.microshif.VO.VersionPqrVO;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.apache.log4j.Logger;

/**
 *
 * @author HOME
 */
public class PQRBO implements Serializable{

    private PQRBeanRemote ejbPQR;
    private ServiceLocator sl;
    static Logger log = Logger.getLogger(PQRBO.class);
    private boolean existe;

    public PQRBO() {
        sl = new ServiceLocator();
        ejbPQR = sl.getEjbPQRBeanRemote();
    }

    /**
     *
     * @param nombreUsuario
     * @return
     */
    public UsuarioVO obtenerUsuarioPorNombreUsuario(String nombreUsuario) {
        UsuarioVO u = new UsuarioVO();
        u.setCodigoUsuario("11");
        u.setNombreUsuario("usuario1");
        return ejbPQR.obtenerUsuarioPorNombreUsuario(nombreUsuario);
    }

    /**
     * Método que realiza la creación del usuairo. Primero se valida la
     * existencia del usuario por el código del mismo. Segundo se valida la
     * existencia del usuario por la cédula del usuario. Tercero se crea el
     * usuario, solo si los resultados de las validaciones son falsos, es decir,
     * si el usuario no existe, se crea.
     *
     * @param usuario
     * @throws Exception
     */
    public EstadoOperacionVO crearUsuario(UsuarioVO usuario) throws Exception {

        EstadoOperacionVO estadoOperacioVo = null;
        try {
            estadoOperacioVo = ejbPQR.crearUsuario(usuario);
        } catch (Exception e) {
            //e.printStackTrace();
            log.error("Error al crear el usuario:", e);
        }
        return estadoOperacioVo;
    }

    /**
     *
     * @param usuarioCodigo
     * @param constraseña
     * @return
     */
    public boolean validarUsuario(String usuarioCodigo, String constraseña) {
        //return true;
        return ejbPQR.verificarUsuarioClave(usuarioCodigo, constraseña);
    }

    /**
     *
     * @param codigoUsuario
     * @return
     */
    public UsuarioVO obtenerUsuarioPorCodigo(String codigoUsuario) {
        UsuarioVO usuario = ejbPQR.obtenerInfoUsuario(codigoUsuario);
        return usuario;
    }

    /**
     *
     * @return
     */
    public UsuarioVO obtenerRolUsuario() {
        UsuarioVO usuario = new UsuarioVO();
        return usuario;
    }

    /**
     *
     * @return
     */
    public List<RolesVO> obtenerRoles() {
        List<RolesVO> roles = null;
        try {
            roles = ejbPQR.obtenerListaRoles();
        } catch (Exception e) {
            log.error("Error al obtener los roles del usuario:", e);
        }
        return roles;
    }

    /**
     *
     * @return
     */
    public List<GrupoVO> obtenerGrupos() {
        GrupoVO grupoVO = new GrupoVO();
        List<GrupoVO> grupos = new ArrayList<GrupoVO>();
        grupos = ejbPQR.obtenerCatalogoGrupo();
        return grupos;
    }

    /**
     *
     * @param codigoGrupo
     * @return
     */
    public List<SubGrupoVo> obtenerSubGrupos(int codigoGrupo) {
        SubGrupoVo subgrupoVo = new SubGrupoVo();
        List<SubGrupoVo> subgrupos = new ArrayList<SubGrupoVo>();
        subgrupos = ejbPQR.obtenerCatalogoSubGrupo(codigoGrupo);
        return subgrupos;
    }

    /**
     *
     * @return
     */
    public List<ClaseVO> obtenerClases() {
        ClaseVO claseVo = new ClaseVO();
        List<ClaseVO> clases = new ArrayList<ClaseVO>();
        clases = ejbPQR.obtenerCatalogoClase();
        return clases;
    }

    /**
     *
     * @param idSubgrupo
     * @return
     */
    public List<ClaseVO> obtenerClasesPorIdSubgrupo(int idSubgrupo) {

        List<ClaseVO> clases = null;
        try {
            clases = ejbPQR.obtenerListaClasificacionPorTipoSubGrupo(idSubgrupo);
        } catch (Exception e) {
            log.error(e);
        }
        return clases;
    }

    /**
     * Método que obtiene todos los usuarios registrados en la Base de datos
     *
     * @return
     */
    public List<GestionarUsuarioVO> obtenerListaUsuariosGU() {
        List<GestionarUsuarioVO> listaGU = null;
        List<UsuariosVO> usuariosObtenidos = ejbPQR.obtenerListaUsuarios();
        if (null != usuariosObtenidos && !usuariosObtenidos.isEmpty()) {
            listaGU = new ArrayList<GestionarUsuarioVO>();
            for (UsuariosVO usuario : usuariosObtenidos) {
                GestionarUsuarioVO datosUsuario = new GestionarUsuarioVO();
                datosUsuario.setNombreCompleto(usuario.getNombre());
                datosUsuario.setDocIdentidad(usuario.getCedula());
                String codigoEstadoUsuario = String.valueOf(usuario.getEstado());
                String descEstadoActual = obtenerDescripcionEstado(codigoEstadoUsuario);
                datosUsuario.setEstadoActual(codigoEstadoUsuario);
                datosUsuario.setDescEstadoActual(descEstadoActual);
                //Por defecto el estado nuevo se iguala al actual:
                datosUsuario.setNuevoEstado("");
                datosUsuario.setDescNuevoEstado("");
                datosUsuario.setCodigo(usuario.getCodigo());
                listaGU.add(datosUsuario);
            }
        }
        return listaGU;

    }

    /**
     * Método privado que devuelve el nombre del estado a partir del código
     * recibido
     *
     * @param codEstado
     * @return
     */
    public String obtenerDescripcionEstado(String codEstado) {
        if ("A".equals(codEstado.toUpperCase())) {
            return "ACTIVO";
        } else if ("I".equals(codEstado.toUpperCase())) {
            return "INACTIVO";
        } else {
            return "";
        }
    }

    /**
     * Permite cambiar el estado del usuario de activo a inactivo o viceversa.
     *
     * @param usuario: código de usuario a buscar
     * @return Cadena separada por '*' así: la primera parte el código de
     * usuario la segunda aprte el estado anterior(1: Activo,0:INACTIVO) y a
     * parte final el nuevo estado (1: Activo,0:INACTIVO).
     */
    public GestionarUsuarioVO cambiarEstadoUsuario(String usuario) {
        GestionarUsuarioVO usuarioActualizado = ejbPQR.cambiarEstadoUsuario(usuario);
        if (null != usuarioActualizado) {
            usuarioActualizado.setDescEstadoActual(usuarioActualizado.getNuevoEstado());
            usuarioActualizado.setEstadoActual((usuarioActualizado.getNuevoEstado().equalsIgnoreCase("ACTIVO")) ? "A" : "I");
        }
        return usuarioActualizado;
    }

    /**
     * Método que crea la lista de estados disponibles
     *
     * @return
     */
    public List<EstadoUsuarioVO> obtenerEstadosUsuario() {
        List<EstadoUsuarioVO> listaEstadosUsuario = new ArrayList<EstadoUsuarioVO>(2);

        EstadoUsuarioVO estadoA = new EstadoUsuarioVO();
        estadoA.setCodigo("A");
        estadoA.setEstado("ACTIVO");
        listaEstadosUsuario.add(estadoA);

        EstadoUsuarioVO estadoI = new EstadoUsuarioVO();
        estadoI.setCodigo("I");
        estadoI.setEstado("INACTIVO");
        listaEstadosUsuario.add(estadoI);

        return listaEstadosUsuario;
    }

    /**
     *
     */
    public List<MenusVO> obtenerMenusUsuario(String usuario) {
        return ejbPQR.obtenerMenusUsuario(usuario);
    }

    /**
     *
     * @param pqrVerbalVO
     */
    public String guardarPqrVerbal(PQRVerbalVO pqrVerbalVO) {
        String idSolicitudCreada = null;
        try {
            idSolicitudCreada = ejbPQR.guardarPQRVerbal(pqrVerbalVO);
        } catch (Exception e) {
            log.error("Se produjo un error al crear la solicitud", e);
        } finally {
            return idSolicitudCreada;
        }
    }

    /**
     *
     * @return
     */
    public String obtenerProcesoId() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    /**
     * Método con el que se obtienen los datos del solicitante a partir del
     * número de cédula recibido como parámetro.
     *
     * @param numeroCedula
     * @return
     */
    public SolicitanteVO obtenerSolictantePorCedula(String numeroCedula) {
        SolicitanteVO solicitanteObtenido = null;
        solicitanteObtenido = ejbPQR.obtenerSolictantePorCedula(numeroCedula);
        return solicitanteObtenido;
    }

    /**
     * Método que obtiene los datos de la cuenta a partir del código recibido
     * como parámetro.
     *
     * @param codigoCuenta
     */
    public DatosCuentaVO buscarCuentaServicio(String codigoCuenta) {
        DatosCuentaVO cuentaObtenida = null;
        cuentaObtenida = ejbPQR.buscarCuentaServicio(codigoCuenta);
        return cuentaObtenida;
    }

    /**
     * Método que apartir de la fecha recibida como parámetro calcula la fecha
     * de vencimiento a asignar al requerimiento
     *
     * @param fechaInicioRequerimiento
     * @return
     */
    public Date calcularFechaVencimientoReq(Calendar fechaInicioRequerimiento, int diasACalcular) {
        Date fechaCalculada = null;
        fechaCalculada = ejbPQR.calcularFechaVencimientoReq(fechaInicioRequerimiento, diasACalcular);
        return fechaCalculada;
    }

    /**
     * Método que asigna el técnico ejecutor al proceso identificado con el
     * parámetro recibido.
     *
     * @param idProceso
     * @return
     */
    public DatosAdicionalesUsuariosVO asignarTecnicoEjecutor(String idProceso) {
        DatosAdicionalesUsuariosVO datosObtenidosTE = null;
        try {
            datosObtenidosTE = ejbPQR.asignarTecnicoEjecutor(idProceso);
        } catch (Exception e) {
            log.error("No se pudo asignar un técnico a la solicitud", e);
        } finally {
            return datosObtenidosTE;
        }
    }

    public List<TipoSubGrupoVO> obtenerCatalogoTipoSubGrupo(int idSubGrupo) {
        return ejbPQR.obtenerCatalogoTipoSubgrupo(idSubGrupo);
    }

    public SolicitanteVO obtenerMaestroUsuario(String codigoCuenta) {

        return ejbPQR.obtenerDatosMaestroUsuarioPorCodigoCuenta(codigoCuenta);

    }

    /**
     * Método que obtiene las acciones (PQR_GRUPO_TECNICO) disponibles para
     * asignar a una PQR
     *
     * @return
     */
    public List<GruposTecnicosVO> obtenerCatalogoGrupoTecnico() {
        return ejbPQR.obtenerCatalogoGrupoTecnico();
    }

    /**
     * Método que retorna el ID del proceso a asignar de acuerdo al consecutivo
     * en la base de datos
     *
     * @return
     */
    public String obtenerSiguienteIdProceso() {
        return ejbPQR.obtenerSiguienteIdProceso();
    }

    /**
     * Método con el que se obtienen los datos adicionales (detalle) para un
     * usuario indicado
     *
     * @param codigoUsuario Es el código del usuario del cuál se obtendrá el
     * detalle
     * @return
     */
    public DatosAdicionalesUsuariosVO obtenerInfoUsuarioActulizacion(String codigoUsuario) {
        DatosAdicionalesUsuariosVO respuesta = null;
        respuesta = ejbPQR.obtenerInfoUsuarioActulizacion(codigoUsuario);
        return respuesta;
    }

    /**
     * Método que obtiene la fecha de vencimiento para una PQR a partir de lo
     * parametrizado en la tabla PQR_TIEMPOS_PQR
     *
     * @param fechaInicioRequerimiento Fecha de inicio de la PQR
     * @param codigoGrupo Código del grupo que servirá para determinar el tiempo
     * de una PQR
     * @return
     */
    public Date calcularFechaVencimientoPorCodigoGrupo(Calendar fechaInicioRequerimiento, String codigoGrupo) {
        return ejbPQR.calcularFechaVencimientoPorCodigoGrupo(fechaInicioRequerimiento, codigoGrupo);
    }

    /**
     * Método que obtiene una lista de técnicos de acuerdo al grupo (acción)
     * seleccionado
     *
     * @param grupoTecnico Código del grupo sobre el que se consultarán los
     * técnicos
     * @return Lista de técnicos ordenados por número de procesos asociados
     * (ascendente)
     */
    public List<TecnicoAsignableVO> obtenerTecnicoPorGrupoArea(Integer grupoTecnico) {
        return ejbPQR.obtenerTecnicoPorGrupoArea(grupoTecnico);
    }

    /**
     * Método que obtiene los técnicos disponibles para el área indicada en el
     * parámetro rolArea (el área puede ser técnica o jurídica) excluyendo al
     * técnico con el código recibido en el segundo parámetro
     *
     * @param rolArea
     * @return
     */
    public List<TecnicoAsignableVO> obtenerTecnicosArea(String rolArea, String codigousuario) {
        return ejbPQR.obtenerTecnicosArea(rolArea, codigousuario);
    }

    /**
     * Método que obtiene las alertas almacenadas para el usuario indicado por
     * el código recibido como parámetro
     *
     * @param nivelAlerta
     * @param codUsuario
     * @return
     */
    public List<AlertasVO> obtenerAlertasPorNivelyUsuario(String nivelAlerta, String codUsuario) {
        return ejbPQR.obtenerAlertasPorNivelyUsuario(nivelAlerta, codUsuario);
    }

    public List<AlertasVO> obtenerAlertas() {

        List<AlertasVO> listaAlertas = new ArrayList<AlertasVO>();
        listaAlertas = ejbPQR.obtenerTodasLasAlertas();
        return listaAlertas;
    }

    public List<AlertasVO> obtenerAlertasGraves() {

        List<AlertasVO> listaAlertas = new ArrayList<AlertasVO>();
        listaAlertas = ejbPQR.obtenerAlertasPorNivel("GRAVE");
        return listaAlertas;
    }

    public List<AlertasVO> obtenerAlertasMedias() {
        List<AlertasVO> listaAlertas = new ArrayList<AlertasVO>();
        listaAlertas = ejbPQR.obtenerAlertasPorNivel("MEDIA");
        return listaAlertas;
    }

    public List<AlertasVO> obtenerAlertasLeves() {
        List<AlertasVO> listaAlertas = new ArrayList<AlertasVO>();
        listaAlertas = ejbPQR.obtenerAlertasPorNivel("LEVE");
        return listaAlertas;
    }

    public List<AlertasVO> obtenerAlertasTerminadas() {
        List<AlertasVO> listaAlertas = new ArrayList<AlertasVO>();
        listaAlertas = ejbPQR.obtenerAlertasPorNivel("TERMINADA");
        return listaAlertas;
    }

    public List<GruposTecnicosVO> obtenerGrupoRoles() {
        List<GruposTecnicosVO> listaGrupos = null;
        try {
            listaGrupos = ejbPQR.obtenerCatalogoGrupoTecnico();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return listaGrupos;
    }

    public List<MenusVO> obtenerListadoMenus() {
        List<MenusVO> menus = null;
        try {
            menus = ejbPQR.obtenerListadoMenu();

        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return menus;
    }

    /**
     *
     * @param documento
     * @return
     */
    public Boolean crearDocumentos(DocumentoPQRVO documento) {
        return ejbPQR.guardarDocumentosPQR(documento);
    }

    /**
     *
     * @return
     */
    public List<EstadoSolicitudVO> obtenerEstadosSolicitud() {
        List<EstadoSolicitudVO> estados = null;
        try {
            estados = ejbPQR.obtenerEstadosSolicitud();
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        } finally {
            return estados;
        }
    }

    /**
     * Método que cambia la contraseña del usuario recibido como parámetro
     *
     * @param usuariosVO
     * @return
     */
    public EstadoOperacionVO cambiarClaveUsuario(UsuariosVO usuariosVO) {
        return ejbPQR.cambiarClaveUsuario(usuariosVO);
    }

    /**
     * Método que obtiene todos los usuarios registrados en base de datos con
     * información detallada como el rol, el grupo técnico, la dirección, entro
     * otros
     *
     *
     * @return
     */
    public List<UsuarioVO> obtenerListaUsuariosDetallada() {
        return ejbPQR.obtenerListaUsuariosDetallada();
    }

    /**
     * Método que modifica en base de datos los datos del usuario recibido
     *
     * @param usuarioAModificar
     * @return
     */
    public EstadoOperacionVO cambiarDatosUsuario(UsuarioVO usuarioAModificar) {
        return ejbPQR.cambiarDatosUsuario(usuarioAModificar);
    }

    /**
     * Método que asigna la PQR identificada con el ID recibido en el primer
     * parámetro al usuario identificado con el código recibido en el segundo
     * parámetro. El objeto retornado por el método contiene un objeto
     * EstadoOperacionVO con el que se puede verificar el resultado de la
     * operación realizada.
     *
     * @param idProceso
     * @param usuario
     * @return
     */
    public DatosAdicionalesUsuariosVO asignarUsuarioAtencion(String idProceso, String usuario) {
        DatosAdicionalesUsuariosVO usuarioAsignado = null;
        try {
            usuarioAsignado = ejbPQR.asignarUsuarioAtencion(idProceso, usuario);
        } catch (Exception e) {
            log.error("No se pudo asignar el usuario a la solicitud creada", e);
        } finally {
            return usuarioAsignado;
        }
    }

    /**
     * Método que a partir del código de usuario recibido obtiene el código del
     * rol que le pertenece
     *
     * @param codigoUsuario
     * @return
     */
    public Integer obtenerRolUsuario(String codigoUsuario) {
        return ejbPQR.obtenerRolUsuario(codigoUsuario);
    }

    /**
     * Método que crea una versión de la PQR recibida como parámetro
     *
     * @param versionPqrVO
     * @return
     */
    public EstadoOperacionVO guardarVersionPQR(VersionPqrVO versionPqrVO) {
        EstadoOperacionVO versionCreada = null;
        try {
            versionCreada = ejbPQR.guardarVersionPQR(versionPqrVO);
        } catch (Exception e) {
            log.error("No se pudo crear la versión de la solicitud", e);
        } finally {
            return versionCreada;
        }
    }

    /**
     * Método que asigna la versión de PQR recibida al usuario identificado con
     * el segundo parámetro
     *
     * @param versionPqrVO
     * @param usuario
     * @return
     */
    public DatosAdicionalesUsuariosVO asignarTecnicoPruebas(VersionPqrVO versionPqrVO, String usuario) {
        DatosAdicionalesUsuariosVO tecnicoAsignado = null;
        try {
            tecnicoAsignado = ejbPQR.asignarTecnicoPruebas(versionPqrVO, usuario);
        } catch (Exception e) {
            log.error("No se pudo asignar el técnico a la solicitud", e);
        } finally {
            return tecnicoAsignado;
        }
    }

    /**
     * Método que guarda la respuesta a una PQR generando su última versión.
     *
     * @param versionPqrVO
     * @return
     */
    public EstadoOperacionVO guardarRespuestaVerbal(VersionPqrVO versionPqrVO) {
        EstadoOperacionVO respuestaASolicitud = null;
        try {
            respuestaASolicitud = ejbPQR.guardarRespuestaVerbal(versionPqrVO);
        } catch (Exception e) {
            log.error("No se pudo guardar la respuesta a la solicitud", e);
        } finally {
            return respuestaASolicitud;
        }
    }

    /**
     * Método que obtiene los datos de una PQR con el código recibido como
     * parámetro
     *
     * @param idProceso
     * @return La PQR obtenida
     */
    public PqrPqrVO obtenerPQRPorIdProceso(String idProceso) {
        return ejbPQR.obtenerPQRPorIdProceso(idProceso);
    }

    /**
     * Método que obtiene el listado de Canales de atención de la base de datos
     * para el registro de una Atención
     *
     * @return
     */
    public List<CanalAtencionVO> obtenerCanalAtenciones() {
        return ejbPQR.obtenerCanalAtenciones();
    }

    /**
     * Método que obtiene un grupo de la base de datos a partir de su código.
     *
     * @param codigoGrupo
     * @return
     */
    public GrupoVO obtenerGrupoPorCodigo(String codigoGrupo) {
        return ejbPQR.obtenerGrupoPorCodigo(codigoGrupo);
    }

    /**
     * Método que obtiene los canales de atención para la creación de una PQR.
     *
     * @return
     */
    public List<CanalAtencionVO> obtenerCanalPeticiones() {
        return ejbPQR.obtenerCanalPeticiones();
    }

    /**
     * Método que obtiene los grupos a mostrar en la creación de PQR.
     *
     * @return
     */
    public List<GrupoVO> obtenerCatalogoGrupoPR() {
        return ejbPQR.obtenerCatalogoGrupoPR();

    }

    /**
     * Método que obtiene una lista de solicitudes que cumplen con las
     * condiciones del filtro recibido como parámetro
     *
     * @param filtro
     * @return
     */
    public List<SolicitudBuscarSolicitudVO> obtenerSolicitudesPorFiltro(BuscarSolicitudVO filtro) throws Exception {
        List<SolicitudBuscarSolicitudVO> respuesta = null;
        try {
            respuesta = ejbPQR.obtenerSolicitudesPorFiltro(filtro);
        } catch (Exception e) {
            log.error("Error al obtener las solicitudes");
        } finally {
            return respuesta;
        }
    }

    /**
     * Método que obtiene las opciones para un usuario a partir del código de
     * canal de atención (PQR_CANAL_ATENCION) recibido como parámetro
     *
     *
     * @param codigoCanal
     * @return La lista con los menús a cargar
     */
    public List<MenusVO> obtenerMenusCanal(Integer codigoCanal) {
        return ejbPQR.obtenerMenusCanal(codigoCanal);
    }

    /**
     * Método que obtiene en canal por su código
     *
     * @param codigoCanal El código del canal a obtener
     * @return El canal obtenido
     */
    public CanalAtencionVO obtenerCanalAtencionPorCodigo(String codigoCanal) {
        return ejbPQR.obtenerCanalAtencionPorCodigo(codigoCanal);
    }

    /**
     * Método que obtiene la lista de solicitudes asociadas al grupo técnico
     * identificado con el código recibido como parámetro
     *
     * @param grupoTecnico
     * @return
     */
    public List<SolicitudGrupoTecnicoVO> obtenerSolicitudesGrupoTecnicoUltimaVersion(Integer grupoTecnico) {
        return ejbPQR.obtenerSolicitudesGrupoTecnicoUltimaVersion(grupoTecnico);
    }

    /**
     * metodo que retorna una lista de versionPqr correspondiente al idProceso
     * que se pasa como parametro.
     *
     * @param idProceso
     * @return
     */
    public List<VersionPqrVO> obtenerVersionesPqr(String idProceso) {
        return ejbPQR.obtenerVersionesPQR(idProceso);
    }

    
    public EstadoOperacionVO actualizarMinutaVO(MinutaVO minutaVO){
        return ejbPQR.actualizarPqrMinuta(minutaVO);
    }
    
    public EstadoOperacionVO guardarMinuta(MinutaVO minutaVO) {
       return ejbPQR.guardarPqrMinuta(minutaVO);
    }

    public EstadoOperacionVO eliminarMinuta(MinutaVO minutaVO){
       return  ejbPQR.elminarPqrMinuta(minutaVO);
    }
    public List<MinutaVO> obtenerListaMinutasPorClase(Integer clase) {
        return ejbPQR.obtenerListaMinutaPorClase(clase);
    }
    
    public List<TipoMinutaVO> obtenerListaTipoMinuta(){
      return ejbPQR.obtenerListaTipoMinuta();
    }

    public MinutaVO obtenerMinutaPorCodigo(Integer codigoMinuta) {
       return ejbPQR.obtenerMinutaPorIdMinuta(codigoMinuta);
    }
    
    /**
     * metodo utilizado para registrar el paso siguiente de una solicitu. 
     * @param idProceso
     * @return 
     */
    public EstadoOperacionVO registrarPasoSiguiente(String idProceso){
        return ejbPQR.registrarPasoSiguiente(idProceso);
    }

    /**
     * metodo que corre el procedimiento para actualizar la tabla de alertas. 
     */
    public void actualizarAlertas() {
        List<CalcularAlertasVO> actualizarAlertas = ejbPQR.actualizarAlertas();
    }
    
    
    public PasoActualVO obtenerPasoActualPQR(String idProceso){
       return  ejbPQR.obtenerPasoActualPQRPorIdProceso(idProceso);
    }

    public EstadoOperacionVO buscarUsuarioPorCorreo(String email) {
        return  ejbPQR.buscarUsuarioPorCorreoElectronico(email); 
    }
    
    
    public DatosAdicionalesUsuariosVO asignarTecnico(String idProceso, String codigoUsuario){
        return ejbPQR.asignarTecnico(idProceso, codigoUsuario);
    }
    
    
    public List<ServicioPrestadoVO> obtenerListaServicioPrestado(){
        return ejbPQR.obtenerServicioPrestado();
    }

    public List<TipoRespuestaVO> obtenerTipoRespuesta() {
        return ejbPQR.obtenerTipoRespuesta();
    }

    public List<TipoTramiteVO> obtenerTipoTramite() {
        return ejbPQR.obtenerTipoTramite();
    }
   
}
