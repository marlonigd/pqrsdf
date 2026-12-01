/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.negocio;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.ejb.Remote;

import com.menasoft.VO.AlertasVO;
import com.menasoft.VO.AuditoriaVO;
import com.menasoft.VO.BuscarSolicitudVO;
import com.menasoft.VO.CalcularAlertasVO;
import com.menasoft.VO.CanalAtencionVO;
import com.menasoft.VO.ClaseVO;
import com.menasoft.VO.CompromisoPagoVO;
import com.menasoft.VO.DatosAdicionalesUsuariosVO;
import com.menasoft.VO.DatosCuentaVO;
import com.menasoft.VO.DetalleFacturaVO;
import com.menasoft.VO.DocumentoPQRVO;
import com.menasoft.VO.EmailVO;
import com.menasoft.VO.EstadoOperacionVO;
import com.menasoft.VO.EstadoSolicitudVO;
import com.menasoft.VO.FacturasDuplicadoVO;
import com.menasoft.VO.FacturasVO;
import com.menasoft.VO.GestionarUsuarioVO;
import com.menasoft.VO.GrupoVO;
import com.menasoft.VO.GruposTecnicosVO;
import com.menasoft.VO.MenusVO;
import com.menasoft.VO.MinutaVO;
import com.menasoft.VO.PQRVerbalVO;
import com.menasoft.VO.PasoActualVO;
import com.menasoft.VO.PqrPqrVO;
import com.menasoft.VO.RolesVO;
import com.menasoft.VO.ServicioPrestadoVO;
import com.menasoft.VO.SolicitanteVO;
import com.menasoft.VO.SolicitudBuscarSolicitudVO;
import com.menasoft.VO.SolicitudGrupoTecnicoVO;
import com.menasoft.VO.SolicitudesTecnicoVO;
import com.menasoft.VO.SubGrupoVo;
import com.menasoft.VO.TecnicoAsignableVO;
import com.menasoft.VO.TipoMinutaVO;
import com.menasoft.VO.TipoNotificacionVO;
import com.menasoft.VO.TipoRespuestaVO;
import com.menasoft.VO.TipoSubGrupoVO;
import com.menasoft.VO.TipoTramiteVO;
import com.menasoft.VO.UsuarioVO;
import com.menasoft.VO.UsuariosVO;
import com.menasoft.VO.VersionPqrVO;

/**
 *
 * @author MarlonG
 */
@Remote
public interface PQRBeanRemote {

    public UsuarioVO obtenerUsuarioPorNombreUsuario(String nombreUsuario);

    public List<ClaseVO> obtenerCatalogoClase();

    public List<GrupoVO> obtenerCatalogoGrupo();

    public List<SubGrupoVo> obtenerCatalogoSubGrupo(int codigoGrupo);

    public Boolean verificarUsuarioClave(String usuario, String clave);

    public UsuarioVO obtenerInfoUsuario(String usuario);

    public Boolean crearMenu(MenusVO menusVO);

    public Boolean modificarMenu(MenusVO menusVO);

    public List<MenusVO> obtenerListadoMenu();

    public EstadoOperacionVO crearUsuario(UsuarioVO usuario);

    public boolean validarExistenciaUsuarioPorCodigo(UsuarioVO usuario);

    public boolean validarExistenciaUsuarioPorCedula(UsuarioVO usuario);

    public Boolean crearRoles(RolesVO rolesVO);

    public Boolean modificarRoles(RolesVO rolesVO);

    public List<RolesVO> obtenerListaRoles();

    public String guardarPQRVerbal(PQRVerbalVO pqrVerbalVO);

    public SolicitanteVO obtenerSolictantePorCedula(String cedula);

    public String obtenerEstadoSolicitud(String solicitud);

    public GestionarUsuarioVO cambiarEstadoUsuario(String usuario);

    public DatosAdicionalesUsuariosVO obtenerInfoUsuarioActulizacion(String codigoUsuario);

    public List<SolicitudesTecnicoVO> obtenerListaSolicitudesUsuario(String codigoUsuario);

    public List<MenusVO> obtenerMenusUsuario(String usuario);

    public DatosCuentaVO buscarCuentaServicio(String codigo);

    public FacturasVO buscarFacturaClientePeriodo(String numeorCuenta, String periodo);

    public List<DetalleFacturaVO> verDetalleFactura(String numeroFactura);

    public DatosAdicionalesUsuariosVO asignarTecnicoEjecutor(String idProceso);

    public Date calcularFechaVencimientoReq(Calendar fechaInicioRequerimiento, int diasACalcular);

    public List<TipoSubGrupoVO> obtenerCatalogoTipoSubgrupo(int idSubgrupo);

    public List<ClaseVO> obtenerListaClasificacionPorTipoSubGrupo(int idTipoSubgrupo);

    public List<PqrPqrVO> obtenerPQRPorUsuario(String usuario);

    public PqrPqrVO obtenerPQRPorIdProceso(String idProceso);

    public List<TecnicoAsignableVO> obtenerTecnicosArea(String rolArea, String codigoUsuario);

    public SolicitanteVO obtenerDatosMaestroUsuarioPorCodigoCuenta(String codigoCuenta);

    public String obtenerSiguienteIdProceso();

    public List<GruposTecnicosVO> obtenerCatalogoGrupoTecnico();

    public List<TecnicoAsignableVO> obtenerTecnicoPorGrupoArea(Integer grupoTecnico);

    public Date calcularFechaVencimientoPorCodigoGrupo(Calendar fechaInicioRequerimiento, String codigoGrupo);

    public List<AlertasVO> obtenerTodasLasAlertas();

    public List<AlertasVO> obtenerAlertasPorNivel(String nivelAlerta);

    public List<CalcularAlertasVO> actualizarAlertas();

    public List<AlertasVO> obtenerAlertasPorNivelyUsuario(String nivelAlerta, String codUsuario);

    public EstadoOperacionVO guardarVersionPQR(VersionPqrVO versionPqrVO);

    public Boolean enviarCorreoElectronico(EmailVO emailVO, String tipoCorreo);

    public List<EstadoSolicitudVO> obtenerEstadosSolicitud();

    public Boolean guardarDocumentosPQR(DocumentoPQRVO documento);

    public List<UsuariosVO> obtenerListaUsuarios();

    public EstadoOperacionVO cambiarClaveUsuario(UsuariosVO usuariosVO);

    public EstadoOperacionVO cambiarDatosUsuario(UsuarioVO usuarioModificado);

    public List<UsuarioVO> obtenerListaUsuariosDetallada();

    public DatosAdicionalesUsuariosVO asignarUsuarioAtencion(String idProceso, String usuario);

    public Integer obtenerRolUsuario(String usuario);

    public DatosAdicionalesUsuariosVO asignarTecnicoPruebas(VersionPqrVO versionPqrVO, String usuario);

    public EstadoOperacionVO guardarRespuestaVerbal(VersionPqrVO versionPqrVO);

    public List<CanalAtencionVO> obtenerCanalAtenciones();

    public List<CanalAtencionVO> obtenerCanalPeticiones();

    public GrupoVO obtenerGrupoPorCodigo(String codigoGrupo);

    public List<GrupoVO> obtenerCatalogoGrupoPR();

    public List<SolicitudBuscarSolicitudVO> obtenerSolicitudesPorFiltro(BuscarSolicitudVO filtro) throws Exception;

    public List<MenusVO> obtenerMenusCanal(Integer codigoCanal);

    public boolean registrarAuditoria(AuditoriaVO auditoriaVO);

    public AuditoriaVO obtenerUnaAuditoria(String idAuditoria);

    public List<AuditoriaVO> obtenerTodaAuditoria();

    public CanalAtencionVO obtenerCanalAtencionPorCodigo(String codigoCanal);

    public EstadoOperacionVO guardarPqrMinuta(MinutaVO minutaVO);

    public EstadoOperacionVO actualizarPqrMinuta(MinutaVO minutaVO);

    public MinutaVO obtenerMinutaPorIdMinuta(Integer codigoMinuta);

    public EstadoOperacionVO elminarPqrMinuta(MinutaVO minutaVO);

    public List<TipoMinutaVO> obtenerListaTipoMinuta();

    public List<MinutaVO> obtenerListaMinutaPorClase(Integer clase);

    public List<SolicitudGrupoTecnicoVO> obtenerSolicitudesGrupoTecnicoUltimaVersion(Integer grupoTecnico);

    public List<VersionPqrVO> obtenerVersionesPQR(String idProceso);

    public EstadoOperacionVO registrarPasoSiguiente(String idProceso);

    public PasoActualVO obtenerPasoActualPQRPorIdProceso(String idProceso);

    public FacturasDuplicadoVO generarDuplicadoFactura(String cuenta,int duplicado);

    public CompromisoPagoVO ajustarCompromisoPago(CompromisoPagoVO pagoVO);

    public EstadoOperacionVO buscarUsuarioPorCorreoElectronico(String email);

    public DatosAdicionalesUsuariosVO asignarTecnico(String idProceso, String codigoUsuario);

    public List<ServicioPrestadoVO> obtenerServicioPrestado();

    public List<TipoTramiteVO> obtenerTipoTramite();

    public List<TipoRespuestaVO> obtenerTipoRespuesta();

    public List<TipoNotificacionVO> obtenerTipoNotificacion();
    

}
