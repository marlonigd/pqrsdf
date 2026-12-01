/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.negocio;

import com.menasoft.VO.SolicitanteVO;
import com.menasoft.VO.VersionPqrVO;
import com.menasoft.VO.DetalleFacturaVO;
import com.menasoft.VO.GestionarUsuarioVO;
import com.menasoft.VO.AlertasVO;
import com.menasoft.VO.CalcularAlertasVO;
import com.menasoft.VO.MenusVO;
import com.menasoft.VO.DocumentoPQRVO;
import com.menasoft.VO.TecnicoAsignableVO;
import com.menasoft.VO.PasoActualVO;
import com.menasoft.VO.EstadoOperacionVO;
import com.menasoft.VO.UsuariosVO;
import com.menasoft.VO.EstadoSolicitudVO;
import com.menasoft.VO.TipoPqrVO;
import com.menasoft.VO.AuditoriaVO;
import com.menasoft.VO.TecnicoElegibleVO;
import com.menasoft.VO.TipoSubGrupoVO;
import com.menasoft.VO.MinutaVO;
import com.menasoft.VO.PQRVerbalVO;
import com.menasoft.VO.ClaseVO;
import com.menasoft.VO.EncabezadoFVO;
import com.menasoft.VO.FacturasDuplicadoVO;
import com.menasoft.VO.SolicitudBuscarSolicitudVO;
import com.menasoft.VO.SolicitudesTecnicoVO;
import com.menasoft.VO.UsuarioVO;
import com.menasoft.VO.PqrPqrVO;
import com.menasoft.VO.FacturasVO;
import com.menasoft.VO.DatosCuentaVO;
import com.menasoft.VO.BuscarSolicitudVO;
import com.menasoft.VO.EmailVO;
import com.menasoft.VO.CanalAtencionVO;
import com.menasoft.VO.CompromisoPagoVO;
import com.menasoft.VO.FinanciacionFVO;
import com.menasoft.VO.TipoMinutaVO;
import com.menasoft.VO.GruposTecnicosVO;
import com.menasoft.VO.SubGrupoVo;
import com.menasoft.VO.RolesVO;
import com.menasoft.VO.SolicitudGrupoTecnicoVO;
import com.menasoft.VO.DetallesFVO;
import com.menasoft.VO.GrupoVO;
import com.menasoft.VO.DatosAdicionalesUsuariosVO;
import com.menasoft.VO.ServicioPrestadoVO;
import com.menasoft.VO.TipoNotificacionVO;
import com.menasoft.VO.TipoRespuestaVO;
import com.menasoft.VO.TipoTramiteVO;
import com.menasoft.claves.ValidacionContrasena;
import com.menasoft.correo.EnviarEmail;
import com.menasoft.entidades.Barrios;
import com.menasoft.entidades.Claser;
import com.menasoft.entidades.CompromisoPago;
import com.menasoft.entidades.Conceptos;
import com.menasoft.entidades.Detafac;
import com.menasoft.entidades.DetalleFactura;
import com.menasoft.entidades.EncabezadoFactura;
import com.menasoft.entidades.Facturas;
import com.menasoft.entidades.FinanciacionFactura;
import com.menasoft.entidades.Maestro;
import com.menasoft.entidades.PqrAlertaPqr;
import com.menasoft.entidades.PqrAuditoria;
import com.menasoft.entidades.PqrCalcularAlertas;
import com.menasoft.entidades.PqrCanalAtencion;
import com.menasoft.entidades.PqrClasificacion;
import com.menasoft.entidades.PqrDatosadicionalesUsuarios;
import com.menasoft.entidades.PqrDocumentos;
import com.menasoft.entidades.PqrEstado;
import com.menasoft.entidades.PqrFestivos;
import com.menasoft.entidades.PqrGrupo;
import com.menasoft.entidades.PqrGruposTecnicos;
import com.menasoft.entidades.PqrMenus;
import com.menasoft.entidades.PqrMinutas;
import com.menasoft.entidades.PqrPasos;
import com.menasoft.entidades.PqrPqr;
import com.menasoft.entidades.PqrRoles;
import com.menasoft.entidades.PqrSecuenciaPasos;
import com.menasoft.entidades.PqrServicioPrestado;
import com.menasoft.entidades.PqrSolicitante;
import com.menasoft.entidades.PqrSolicitudesTecnico;
import com.menasoft.entidades.PqrSubgrupo;
import com.menasoft.entidades.PqrTiemposPqr;
import com.menasoft.entidades.PqrTipo;
import com.menasoft.entidades.PqrTipoMinutas;
import com.menasoft.entidades.PqrTipoNotificacion;
import com.menasoft.entidades.PqrTipoRespuesta;
import com.menasoft.entidades.PqrTipoSubgrupo;
import com.menasoft.entidades.PqrTipoTramite;
import com.menasoft.entidades.PqrVersionPqr;
import com.menasoft.entidades.PqrVersionPqrPK;
import com.menasoft.entidades.PqrVersionpqrEstado;
import com.menasoft.entidades.Soli;
import com.menasoft.entidades.Tarifas;
import com.menasoft.entidades.TarifasPK;
import com.menasoft.entidades.Usuarios;
import com.menasoft.sesion.BarriosFacadeLocal;
import com.menasoft.sesion.ClaserFacadeLocal;
import com.menasoft.sesion.CompromisoPagoFacadeLocal;
import com.menasoft.sesion.ConceptosFacadeLocal;
import com.menasoft.sesion.DetafacFacadeLocal;
import com.menasoft.sesion.DetalleFacturaFacadeLocal;
import com.menasoft.sesion.EncabezadoFacturaFacadeLocal;
import com.menasoft.sesion.FacturasFacadeLocal;
import com.menasoft.sesion.FinanciacionFacturaFacadeLocal;
import com.menasoft.sesion.MaestroFacadeLocal;
import com.menasoft.sesion.PqrAlertaPqrFacadeLocal;
import com.menasoft.sesion.PqrAuditoriaFacadeLocal;
import com.menasoft.sesion.PqrCalcularAlertasFacadeLocal;
import com.menasoft.sesion.PqrCanalAtencionFacadeLocal;
import com.menasoft.sesion.PqrClasificacionFacadeLocal;
import com.menasoft.sesion.PqrDatosadicionalesUsuariosFacade;
import com.menasoft.sesion.PqrDatosadicionalesUsuariosFacadeLocal;
import com.menasoft.sesion.PqrDocumentosFacadeLocal;
import com.menasoft.sesion.PqrEstadoFacadeLocal;
import com.menasoft.sesion.PqrFestivosFacadeLocal;
import com.menasoft.sesion.PqrGrupoFacadeLocal;
import com.menasoft.sesion.PqrGruposTecnicosFacadeLocal;
import com.menasoft.sesion.PqrMenusFacadeLocal;
import com.menasoft.sesion.PqrMinutasFacadeLocal;
import com.menasoft.sesion.PqrPasosFacadeLocal;
import com.menasoft.sesion.PqrPqrFacadeLocal;
import com.menasoft.sesion.PqrRolesFacadeLocal;
import com.menasoft.sesion.PqrSecuenciaPasosFacadeLocal;
import com.menasoft.sesion.PqrServicioPrestadoFacadeLocal;
import com.menasoft.sesion.PqrSolicitanteFacadeLocal;
import com.menasoft.sesion.PqrSolicitudesTecnicoFacadeLocal;
import com.menasoft.sesion.PqrSubgrupoFacadeLocal;
import com.menasoft.sesion.PqrTiemposPqrFacadeLocal;
import com.menasoft.sesion.PqrTipoFacadeLocal;
import com.menasoft.sesion.PqrTipoMinutasFacadeLocal;
import com.menasoft.sesion.PqrTipoNotificacionFacadeLocal;
import com.menasoft.sesion.PqrTipoRespuestaFacadeLocal;
import com.menasoft.sesion.PqrTipoSubgrupoFacadeLocal;
import com.menasoft.sesion.PqrTipoTramiteFacadeLocal;
import com.menasoft.sesion.PqrVersionPqrFacadeLocal;
import com.menasoft.sesion.SoliFacadeLocal;
import com.menasoft.sesion.TarifasFacadeLocal;
import com.menasoft.sesion.TipoSoliFacadeLocal;
import com.menasoft.sesion.TiposerFacadeLocal;
import com.menasoft.sesion.UsuariosFacadeLocal;
import com.menasoft.utils.BarCodeEAN128;
import com.menasoft.utils.PropertiesReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import org.jboss.ejb3.annotation.RemoteBinding;

/**
 *
 * @author diegof
 */
@Stateless
@RemoteBinding(jndiBinding = "PQRBean/remote")
public class PQRBean implements PQRBeanRemote {

    static Logger log = Logger.getLogger(PQRBean.class);
    @EJB
    private MaestroFacadeLocal maestroDAO;
    @EJB
    private ClaserFacadeLocal claserDAO;
    @EJB
    private FacturasFacadeLocal facturasDAO;
    @EJB
    private DetafacFacadeLocal detafacDAO;
    @EJB
    private ConceptosFacadeLocal conceptosDAO;
    @EJB
    private PqrGrupoFacadeLocal pqrGrupoDAO;
    @EJB
    private PqrSubgrupoFacadeLocal pqrSubgrupoDAO;
    @EJB
    private PqrTipoSubgrupoFacadeLocal pqrTipoSubgrupoDAO;
    @EJB
    private PqrClasificacionFacadeLocal pqrClasificacionDAO;
    @EJB
    private UsuariosFacadeLocal usuariosDAO;
    @EJB
    private PqrRolesFacadeLocal pqrRolesDAO;
    @EJB
    private PqrDatosadicionalesUsuariosFacadeLocal pqrDatosadicionalesUsuariosDao;
    @EJB
    private PqrMenusFacadeLocal pqrMenusDAO;
    @EJB
    private PqrSolicitanteFacadeLocal pqrSolicitanteDAO;
    @EJB
    private PqrTipoFacadeLocal pqrTipoDAO;
    @EJB
    private PqrPqrFacadeLocal pqrPqrDAO;
    @EJB
    private PqrVersionPqrFacadeLocal pqrVersionPqrDAO;
    @EJB
    private PqrPasosFacadeLocal pqrPasosDAO;
    @EJB
    private PqrSecuenciaPasosFacadeLocal pqrSecuenciaPasosDAO;
    @EJB
    private PqrSolicitudesTecnicoFacadeLocal pqrSolicitudesTecnicoDAO;
    @EJB
    private PqrFestivosFacadeLocal pqrFestivosDAO;
    @EJB
    private PqrGruposTecnicosFacadeLocal pqrGruposTecnicosDAO;
    @EJB
    private PqrTiemposPqrFacadeLocal pqrTiemposDAO;
    @EJB
    private PqrAlertaPqrFacadeLocal pqrAlertaDAO;
    @EJB
    private PqrCalcularAlertasFacadeLocal calcularAlertasDAO;
    @EJB
    private PqrEstadoFacadeLocal estadoSolicitudDAO;
    @EJB
    private PqrDocumentosFacadeLocal pqrDocumentosDAO;
    @EJB
    private PqrCanalAtencionFacadeLocal pqrCanalAtencionDAO;
    @EJB
    private PqrAuditoriaFacadeLocal pqrAuditoriaDAO;
    @EJB
    private PqrMinutasFacadeLocal pqrMinutasDAO;
    @EJB
    private PqrTipoMinutasFacadeLocal pqrTipoMinutasDAO;
    @EJB
    private TipoSoliFacadeLocal tipoSoliDAO;
    @EJB
    private TiposerFacadeLocal tiposerDAO;
    @EJB
    private SoliFacadeLocal soliDAO;
    @EJB
    private BarriosFacadeLocal barriosDAO;
    @EJB
    private EncabezadoFacturaFacadeLocal encabezadoFacturaDAO;
    @EJB
    private DetalleFacturaFacadeLocal detalleFacturaDAO;
    @EJB
    private FinanciacionFacturaFacadeLocal financiacionFacturaDAO;
    @EJB
    private CompromisoPagoFacadeLocal compromisoPagoDAO;
    @EJB
    private PqrServicioPrestadoFacadeLocal pqrServicioPrestadoDAO;
    @EJB
    private PqrTipoTramiteFacadeLocal pqrTipoTramiteDAO;
    @EJB
    private PqrTipoRespuestaFacadeLocal pqrTipoRespuestaDAO;
    @EJB
    private PqrTipoNotificacionFacadeLocal pqrTipoNotificacionDAO;
    @EJB
    private TarifasFacadeLocal tarifasDAO;

    public PQRBean() {
        pqrDatosadicionalesUsuariosDao = new PqrDatosadicionalesUsuariosFacade();

    }

    private String ponerCerosANumCuenta(String numCuenta) {
        String complementoCero = "";
        for (int i = 0; i < (6 - numCuenta.length()); i++) {
            complementoCero += "0";
        }
        return complementoCero + numCuenta;
    }

    @Override
    public UsuarioVO obtenerUsuarioPorNombreUsuario(String nombreUsuario) {
        UsuarioVO usuario = new UsuarioVO();
        Maestro m = maestroDAO.obtenerUsuarioPorNombreUsuario(nombreUsuario);
        if (m != null) {

            //usuario.setContrasenaUsuario(m.getClave());
//            usuario.setContrasenaUsuario(m.getClave());
            usuario.setNombreUsuario(m.getUsuarioReg());
            return usuario;
        } else {
            return null;
        }
    }

    @Override
    public List<ClaseVO> obtenerCatalogoClase() {
        List<ClaseVO> claseVOs = null;
        try {
            List<PqrClasificacion> clasers = pqrClasificacionDAO.findAll();
            if (clasers != null && !clasers.isEmpty()) {
                claseVOs = new ArrayList<ClaseVO>();
                for (PqrClasificacion c : clasers) {
                    ClaseVO claseVO = new ClaseVO();
                    claseVO.setClase(c.getNombreClase());
                    claseVO.setCodigo(Integer.parseInt(c.getIdClase()));
                    claseVO.setTipoServicio(c.getTipoServicio());
                    claseVO.setAccionOperacion(c.getAccionOperacion());
                    claseVOs.add(claseVO);
                }
            }
        } catch (Exception e) {
            log.error("Error al obtener Clase: ", e);
        } finally {
            return claseVOs;
        }
    }

    @Override
    public List<GrupoVO> obtenerCatalogoGrupo() {
        List<GrupoVO> grupoVOs = null;
        try {
            List<PqrGrupo> pqrGrupo = pqrGrupoDAO.findAll();
            if (pqrGrupo != null && !pqrGrupo.isEmpty()) {
                grupoVOs = new ArrayList<GrupoVO>();
                for (PqrGrupo pg : pqrGrupo) {
                    GrupoVO grupoVO = new GrupoVO();
                    grupoVO.setCodigo(Integer.parseInt(pg.getIdGrupo()));
                    grupoVO.setGrupo(pg.getNombreGrupo());
                    grupoVOs.add(grupoVO);
                }
            }
        } catch (Exception e) {
            log.error("Error al obtener grupo: ", e);
        } finally {
            return grupoVOs;
        }
    }

    @Override
    public List<SubGrupoVo> obtenerCatalogoSubGrupo(int codigoGrupo) {
        List<SubGrupoVo> grupoVos = null;
        try {
            PqrGrupo pqrGrupo = pqrGrupoDAO.find(String.valueOf(codigoGrupo));
            if (pqrGrupo != null) {
                if (pqrGrupo.getPqrSubgrupoList() != null && !pqrGrupo.getPqrSubgrupoList().isEmpty()) {
                    List<PqrSubgrupo> pqrSubgrupos = pqrGrupo.getPqrSubgrupoList();
                    grupoVos = new ArrayList<SubGrupoVo>();
                    for (PqrSubgrupo ps : pqrSubgrupos) {
                        SubGrupoVo sgv = new SubGrupoVo();
                        sgv.setCodigo(Integer.parseInt(ps.getIdSubgrupo()));
                        sgv.setSubgrupo(ps.getNombreSubgrupo());
                        grupoVos.add(sgv);
                    }
                }
            }
        } catch (Exception e) {
            log.error("Error al obtener catalogo subgrupo: ", e);
        } finally {
            return grupoVos;
        }
    }

    /**
     * Método encargado de verificar el usuario y la contraseña
     *
     * @param usuario: Código de usuario. Máximo 2 caracteres
     * @param clave: contraseña de maximo 12 caracteres
     * @return True: si vlaidación es correcta y False: si es incorrecta
     */
    @Override
    public Boolean verificarUsuarioClave(String usuario, String clave) {
        Boolean verifica = false;
        try {
            Usuarios usuarios = usuariosDAO.find(usuario);
            if (usuarios != null) {
                boolean valida = ValidacionContrasena.dosDesEncripta(clave, usuario, usuarios.getClave());
                if (valida) {
                    verifica = true;
                }
            }
        } catch (Exception e) {
            log.error("Error al verificar clave de usuario: ", e);
        }
        return verifica;
    }

    /**
     * Método para obtener la información del usuario cuando el acceso es
     * correcto
     *
     * @param usuario: Código de usuario logueado
     * @return Datos básicos dle Usuario
     */
    @Override
    public UsuarioVO obtenerInfoUsuario(String usuario) {
        UsuarioVO usuariosVO = null;
        try {
            Usuarios usuarios = usuariosDAO.find(usuario);
            if (usuarios != null) {
                usuariosVO = new UsuarioVO();
                usuariosVO.setCodigoUsuario(usuarios.getCodigo());

                if (usuarios.getEstado() != null) {
                    usuariosVO.setEstadoUsuario(usuarios.getEstado().toString());
                }

                usuariosVO.setFechaVence(usuarios.getFechaVence());
                usuariosVO.setHabilitado("" + usuarios.getHabilitado());
                if (usuarios.getPqrDatosadicionalesUsuarios().getEstadoDetausu() == (short) 1) {
                    usuariosVO.setActivo(true);
                } else {
                    usuariosVO.setActivo(false);
                }
                usuariosVO.setNombreUsuario(usuarios.getNombre());
                usuariosVO.setEmail(usuarios.getPqrDatosadicionalesUsuarios().getEmailDetausu());
                usuariosVO.setCedula(usuarios.getCedula());
                usuariosVO.setRolDescripcion(usuarios.getPqrDatosadicionalesUsuarios().getRolDetausu().getNombreRol());
                usuariosVO.setEsOperador(usuarios.getPqrDatosadicionalesUsuarios().getEsOperador());
                if (usuariosVO.getEsOperador().equalsIgnoreCase("s")) {
                    usuariosVO.setCanal("" + usuarios.getPqrDatosadicionalesUsuarios().getCanalAtencion().getIdCanalAtencion());
                } else {
                    if (null != usuarios.getPqrDatosadicionalesUsuarios()
                            && null != usuarios.getPqrDatosadicionalesUsuarios().getGrupoTecnico()) {
                        usuariosVO.setGrupoTecnicos(usuarios.getPqrDatosadicionalesUsuarios().getGrupoTecnico().getIdGrupoTecnico());
                        usuariosVO.setNombreGrupoTecnico(usuarios.getPqrDatosadicionalesUsuarios().getGrupoTecnico().getNombreGrupoTecnico());
                    }
                }

            }
        } catch (Exception e) {
            log.error("Error al obtener info usuario", e);
            e.printStackTrace();
        } finally {
            return usuariosVO;
        }
    }

    /**
     * Permite la creación de menu solo opciones principales no esta pensado
     * para crear opciones incluidas en dichos menus.
     *
     * @param menusVO: Objeto de la vista que contien la información de los
     * menús y su posible relación con rol;
     * @return
     */
    @Override
    public Boolean crearMenu(MenusVO menusVO) {
        Boolean resultado = false;
        try {
            if (menusVO != null) {
                PqrMenus menus = new PqrMenus();
                menus.setAccionMenu(menusVO.getAccionMenu());
                menus.setDescripcionMenu(menusVO.getDescripcionMenu());
                menus.setOpcionMenu(menus.getOpcionMenu());
                menus.setPermitidoMenu(menusVO.getPermitidoMenu().equals("SI") ? Short.valueOf("1") : Short.valueOf("0"));
                menus.setUrlMenu(menusVO.getUrlMenu());
            }
        } catch (Exception e) {
            log.error("Error al crear menu: ", e);
        } finally {
            return resultado;
        }
    }

    /**
     * Permite la modificación de los menús existentes
     *
     * @param menusVO: Objeto de la vista que contien la informacion de los
     * menús
     * @return
     */
    @Override
    public Boolean modificarMenu(MenusVO menusVO) {
        Boolean resultado = false;
        try {
            if (menusVO != null) {
                PqrMenus menus = new PqrMenus();
                menus.setAccionMenu(menusVO.getAccionMenu());
                menus.setDescripcionMenu(menusVO.getDescripcionMenu());
                menus.setOpcionMenu(menus.getOpcionMenu());
                menus.setPermitidoMenu(menusVO.getPermitidoMenu().equals("SI") ? Short.valueOf("1") : Short.valueOf("0"));
                menus.setUrlMenu(menusVO.getUrlMenu());
                if (menusVO.getRolesMenu() != null && !menusVO.getRolesMenu().isEmpty()) {
                    List<PqrRoles> pqrRoleses = new ArrayList<PqrRoles>();
                    for (RolesVO rvo : menusVO.getRolesMenu()) {
                        PqrRoles pr = new PqrRoles();
                        pr.setDescripcionRol(rvo.getDescripcionRol());
                        pr.setIdRol(rvo.getIdRol());
                        pr.setNombreRol(rvo.getNombreRol());
                        pr.setPqrDatosadicionalesUsuariosList(null);
                        pr.setPqrMenusList(null);
                        pqrRoleses.add(pr);
                    }
                } else {
                    menus.setPqrRolesList(null);
                }
                pqrMenusDAO.edit(menus);
                resultado = true;
            }
        } catch (Exception e) {
            log.error("Error al crear menu: ", e);
        } finally {
            return resultado;
        }
    }

    /**
     * Permite opbtener la lista de menús.
     *
     * @return Listado de MenusVO
     */
    @Override
    public List<MenusVO> obtenerListadoMenu() {
        List<MenusVO> menusVOs = null;
        try {
            List<PqrMenus> menusList = pqrMenusDAO.findAll();
            if (menusList != null && !menusList.isEmpty()) {
                //Pasar menu a manu VO
                menusVOs = new ArrayList<MenusVO>();
                for (PqrMenus pm : menusList) {
                    MenusVO menusVO = new MenusVO();
                    menusVO.setAccionMenu(pm.getAccionMenu());
                    menusVO.setDescripcionMenu(pm.getDescripcionMenu());
                    menusVO.setOpcionMenu(pm.getOpcionMenu());
                    menusVO.setPermitidoMenu(pm.getPermitidoMenu().intValue() == 1 ? "SI" : "NO");
                    menusVO.setUrlMenu(pm.getUrlMenu());
                    if (pm.getPqrRolesList() != null && !pm.getPqrRolesList().isEmpty()) {
                        List<RolesVO> rolesVOs = new ArrayList<RolesVO>();
                        for (PqrRoles pr : pm.getPqrRolesList()) {
                            RolesVO rolesVO = new RolesVO();
                            rolesVO.setDescripcionRol(pr.getDescripcionRol());
                            rolesVO.setIdRol(pr.getIdRol());
                            rolesVO.setMenusList(null);
                            rolesVO.setNombreRol(pr.getNombreRol());
                            rolesVOs.add(rolesVO);
                        }
                        menusVO.setRolesMenu(rolesVOs);
                    } else {
                        menusVO.setRolesMenu(null);
                    }
                    menusVOs.add(menusVO);
                }
            }
        } catch (Exception e) {
            log.error("Error al obtener listado menus", e);
        } finally {
            return menusVOs;
        }
    }

    /**
     * Metodo utilizado para crear los operarios y tecnicos que utilizaran el
     * sistema PQR
     *
     * @param usuario
     * @return
     */
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    @Override
    public EstadoOperacionVO crearUsuario(UsuarioVO usuario) {
        EstadoOperacionVO creado = null;
        try {
            PqrDatosadicionalesUsuarios datosadicionalesUsuarios = pasarDatosVoAEntidadDatosAdicionales(usuario);
            Usuarios usuarios = pasarDatosVoAEntidadUsuario(usuario);
            /**
             * Verificar si el codigo de usuario existe
             */
            Usuarios u = usuariosDAO.obtenerUsuarioPorCodigo(usuarios.getCodigo());
            /*
             * Si el objeto u es nulo, quiere decir que el código del usuairo no existe,
             * por lo tanto, se procede a buscar el usuario por cédula
             */
            if (u == null) {
                u = usuariosDAO.obtenerUsuarioPorCedula(usuarios.getCedula());
                /**
                 * Si el objeto u es nulo, quiere decir que la cédula no existe,
                 * por lo tanto, se puede crear el usuario
                 */
                if (u == null) {

                    usuariosDAO.create(usuarios);
                    datosadicionalesUsuarios.setUsuarios(usuarios);
                    pqrDatosadicionalesUsuariosDao.create(datosadicionalesUsuarios);
                    creado = respuestaEstadoOperacion(Integer.valueOf("1"), "Usuario Creado con éxito", "OK!!");
                } else {
                    creado = respuestaEstadoOperacion(Integer.valueOf("0"), "No es posible crear el usuario", "Documento duplicado");

                }
            } else {
                creado = respuestaEstadoOperacion(Integer.valueOf("0"), "No es posible crear el usuario", "Login de usuario ya existe");
            }
        } catch (Exception e) {
            log.error("Error al crear el usuario:", e);
            creado = respuestaEstadoOperacion(Integer.valueOf("0"), "No es posible crear usuario", "Error Técnico");
        }
        return creado;
    }

    /**
     * Método que consulta un usuario por el código del usuario, para validar su
     * existencia en el sistema.
     *
     * @param usuario - Objeto UsuarioVO
     * @return true: Usuario existe / false: Usuario no existe
     */
    @Override
    public boolean validarExistenciaUsuarioPorCodigo(UsuarioVO usuario) {
        boolean existe = false;
        Usuarios usuarios = null;
        try {
            usuarios = usuariosDAO.obtenerUsuarioPorCodigo(usuario.getCodigoUsuario());
            if (usuarios != null) {
                existe = true;
            }

        } catch (Exception e) {
            log.error("Error al consultar la existencia del usuario:\n" + e.getMessage(), e);
        }
        return existe;
    }

    /**
     * Método que consulta un usuario por la cédula o documento de
     * identificación, para validar su existencia en el sistema.
     *
     * @param usuario Objeto UsuarioVO
     * @return true: Usuario existe / false: Usuario no existe.
     */
    @Override
    public boolean validarExistenciaUsuarioPorCedula(UsuarioVO usuario) {
        boolean existe = false;
        Usuarios usuarios = null;
        try {
            usuarios = usuariosDAO.obtenerUsuarioPorCedula(usuario.getCedula());
            if (usuarios != null) {
                existe = true;
            }

        } catch (Exception e) {
            log.error("Error al consultar la existencia del usuario:\n" + e.getMessage(), e);
        }
        return existe;
    }

    /**
     * Método que realiza la asignación de los datos de UsuarioVO obtenido en el
     * formulario al bean de entidad PqrDatosadicionalesUsuarios.
     *
     * @param usuario Objeto UsuarioVo
     * @return Objeto tipo PqrDatosadicionalesUsuarios
     */
    private PqrDatosadicionalesUsuarios pasarDatosVoAEntidadDatosAdicionales(UsuarioVO usuario) {

        PqrDatosadicionalesUsuarios datosadicionalesUsuarios = new PqrDatosadicionalesUsuarios();
        datosadicionalesUsuarios.setCelularDetausu(usuario.getCelular());
        datosadicionalesUsuarios.setDireccionDetausu(usuario.getDireccion());
        datosadicionalesUsuarios.setEmailDetausu(usuario.getEmail());
        datosadicionalesUsuarios.setEstadoDetausu((short) (usuario.isActivo() == true ? 1 : 0));
        datosadicionalesUsuarios.setIncapacidadDetausu((short) (usuario.isIncapacitado() == true ? 1 : 0));
        datosadicionalesUsuarios.setEsOperador(usuario.getEsOperador());

        if (usuario.getEsOperador().equalsIgnoreCase("N")) {
            usuario.setCanal("0");
        }
        PqrCanalAtencion canalAtencion = pqrCanalAtencionDAO.find(Integer.parseInt(usuario.getCanal()));
        if (canalAtencion != null) {
            datosadicionalesUsuarios.setCanalAtencion(canalAtencion);
        }

        PqrRoles pqrRoles = pqrRolesDAO.find(usuario.getRol());
        if (pqrRoles != null) {
            datosadicionalesUsuarios.setRolDetausu(pqrRoles);
            //INICIO BLOQUE
            //El siguiente bloque de código se incluye para asegurar la asignación
            //del usuario al rol en la tabla PQR_USUARIOSROLES
            List<PqrRoles> listaPrueba = new ArrayList<PqrRoles>();
            listaPrueba.add(pqrRoles);
            datosadicionalesUsuarios.setPqrRolesList(listaPrueba);
            //FIN BLOQUE
        } else {
            datosadicionalesUsuarios.setRolDetausu(null);
        }
        //se itera la lista de codigos de grupos tecnicos del usuario para asignar los grupos tecnicos entity que haya seleccionado


        PqrGruposTecnicos pqrGrupotecnico = null;
        pqrGrupotecnico = pqrGruposTecnicosDAO.find((usuario.getGrupoTecnicos()));

        datosadicionalesUsuarios.setGrupoTecnico(pqrGrupotecnico);

        datosadicionalesUsuarios.setTelefonoDetausu(usuario.getTelefono());
        datosadicionalesUsuarios.setVacacionesDetausu((short) (usuario.isVacaciones() == true ? 1 : 0));
        datosadicionalesUsuarios.setCodigoDetausu(usuario.getCodigoUsuario());
        return datosadicionalesUsuarios;
    }

    /**
     * Método que realiza la asignación de los datos de UsuarioVo obtenido en el
     * formulario al bean de entidad Usuarios.
     *
     * @param usuario Objeto UsuarioVo
     * @return Objeto tipo Usuarios
     */
    private Usuarios pasarDatosVoAEntidadUsuario(UsuarioVO usuario) {
        Usuarios usuariosBean = new Usuarios();
        usuariosBean.setCedula(usuario.getCedula());
        String nombreCompleto = usuario.getNombres();
        if (null != usuario.getApellidos() && !"".equals(usuario.getApellidos())) {
            nombreCompleto += " " + usuario.getApellidos();
        }
        usuariosBean.setNombre(nombreCompleto);
        usuariosBean.setUserCreo(usuario.getNombreUsuario());
        usuariosBean.setCodigo(usuario.getCodigoUsuario());
        usuariosBean.setClave(new ValidacionContrasena().dosEncripta(usuario.getContrasenaUsuario(), usuario.getCodigoUsuario()));
        /**
         * Datos obligatorios que no trae el objeto UsuarioVO se "queman"
         */
        usuariosBean.setFechaVence(new Date());
        usuariosBean.setLunes('S');
        usuariosBean.setMartes('S');
        usuariosBean.setMiercoles('S');
        usuariosBean.setJueves('S');
        usuariosBean.setViernes('S');
        usuariosBean.setSabado('S');
        usuariosBean.setDomingo('S');
        usuariosBean.setHabilitado('S');

        return usuariosBean;
    }

    /**
     * Método encargado de crear roles asociados a lso diferentes usuarios y con
     * las opcines permitidas del menú
     *
     * @param rolesVO: Datos del rol y viene con una lista de los menpus a los
     * cuales puede acceder
     * @return TRUE: Si es creado el rol |FALSE: si se presenta algun error
     */
    @Override
    public Boolean crearRoles(RolesVO rolesVO) {
        Boolean resultado = false;
        try {
            if (rolesVO != null) {
                PqrRoles pqrRoles = new PqrRoles();
                pqrRoles.setDescripcionRol(rolesVO.getDescripcionRol());
                pqrRoles.setIdRol(rolesVO.getIdRol());
                pqrRoles.setNombreRol(rolesVO.getNombreRol());
                pqrRoles.setPqrDatosadicionalesUsuariosList(null);
                if (rolesVO.getMenusList() != null && !rolesVO.getMenusList().isEmpty()) {
                    List<PqrMenus> menuses = new ArrayList<PqrMenus>();
                    for (MenusVO mvo : rolesVO.getMenusList()) {
                        PqrMenus menus = new PqrMenus();
                        menus.setAccionMenu(mvo.getAccionMenu());
                        menus.setDescripcionMenu(mvo.getDescripcionMenu());
                        menus.setOpcionMenu(mvo.getOpcionMenu());
                        menus.setPermitidoMenu(Short.valueOf(mvo.getPermitidoMenu()));
                        menus.setPqrRolesList(null);
                        menus.setUrlMenu(mvo.getUrlMenu());
                        menuses.add(menus);
                    }
                } else {
                    pqrRoles.setPqrMenusList(null);
                }
                pqrRolesDAO.create(pqrRoles);
                resultado = true;
            }
        } catch (Exception e) {
            log.error("Error al crear rol", e);
        } finally {
            return resultado;
        }
    }

    /**
     * Permite Modificar los roles roels creados, así como las opciones de menú
     * asociadas al mismo
     *
     * @param rolesVO: Obejto que contiene la información de la vista
     * @return TRUE: modificación Exitosa|FALSE: eroro en la modificación
     */
    @Override
    public Boolean modificarRoles(RolesVO rolesVO) {
        Boolean resultado = false;
        try {
            if (rolesVO != null) {
                PqrRoles pqrRoles = new PqrRoles();
                pqrRoles.setDescripcionRol(rolesVO.getDescripcionRol());
                pqrRoles.setIdRol(rolesVO.getIdRol());
                pqrRoles.setNombreRol(rolesVO.getNombreRol());
                pqrRoles.setPqrDatosadicionalesUsuariosList(null);
                if (rolesVO.getMenusList() != null && !rolesVO.getMenusList().isEmpty()) {
                    List<PqrMenus> menuses = new ArrayList<PqrMenus>();
                    for (MenusVO mvo : rolesVO.getMenusList()) {
                        PqrMenus menus = new PqrMenus();
                        menus.setAccionMenu(mvo.getAccionMenu());
                        menus.setDescripcionMenu(mvo.getDescripcionMenu());
                        menus.setOpcionMenu(mvo.getOpcionMenu());
                        menus.setPermitidoMenu(Short.valueOf(mvo.getPermitidoMenu()));
                        menus.setPqrRolesList(null);
                        menus.setUrlMenu(mvo.getUrlMenu());
                        menuses.add(menus);
                    }
                } else {
                    pqrRoles.setPqrMenusList(null);
                }
                pqrRolesDAO.edit(pqrRoles);
                resultado = true;
            }
        } catch (Exception e) {
            log.error("Error al crear rol", e);
        } finally {
            return resultado;
        }
    }

    /**
     * Permite obtener listado de los roles almacenados en labase de datos
     *
     * @return Listado de Roles
     */
    @Override
    public List<RolesVO> obtenerListaRoles() {
        List<RolesVO> rolesVOs = null;
        try {
            List<PqrRoles> pqrRoleses = pqrRolesDAO.findAll();
            if (pqrRoleses != null && !pqrRoleses.isEmpty()) {
                rolesVOs = new ArrayList<RolesVO>();
                for (PqrRoles pr : pqrRoleses) {
                    RolesVO rvo = new RolesVO();
                    rvo.setDescripcionRol(pr.getDescripcionRol());
                    rvo.setIdRol(pr.getIdRol());
                    rvo.setNombreRol(pr.getNombreRol());
                    if (pr.getPqrMenusList() != null && !pr.getPqrDatosadicionalesUsuariosList().isEmpty()) {
                        List<MenusVO> mvos = new ArrayList<MenusVO>();
                        for (PqrMenus pm : pr.getPqrMenusList()) {
                            MenusVO mvo = new MenusVO();
                            mvo.setAccionMenu(pm.getAccionMenu());
                            mvo.setDescripcionMenu(pm.getDescripcionMenu());
                            mvo.setOpcionMenu(pm.getOpcionMenu());
                            mvo.setPermitidoMenu(pm.getPermitidoMenu().intValue() == 1 ? "SI" : "NO");
                            mvo.setRolesMenu(null);
                            mvo.setUrlMenu(pm.getUrlMenu());
                            mvos.add(mvo);
                        }
                        rvo.setMenusList(mvos);
                    } else {
                        rvo.setMenusList(null);
                    }
                    rolesVOs.add(rvo);
                }
            }
        } catch (Exception e) {
            log.error("Error al obtener lista Roles: ", e);
        } finally {
            return rolesVOs;
        }
    }

    /**
     * metodo utilizado para guardar una pqrVerbal, se debe asociar un
     * solicitante a la pqr, primero se busca si existe el solicitante que ha
     * presentado la pqr. si existe se asigna. si no existe se crea y se asigna.
     * primero se guarda en la tabla pqr. luego se asocia a esta una version pqr
     * tambien un registro en estado "radicado" en pasospqr para saber en que
     * paso se encuentra
     *
     * @param pqrVerbalVO
     */
    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public String guardarPQRVerbal(PQRVerbalVO pqrVerbalVO) {
        log.info("Entrando a GuardarPQR");

        PqrPqr pqrEntity = new PqrPqr();
        pqrEntity.setFechaFinalizacion(pqrVerbalVO.getFechaVencimiento());
        pqrEntity.setFechaSolicitudPqr(pqrVerbalVO.getFechaSolicitud());
        pqrEntity.setPretensionPqr(pqrVerbalVO.getPretension());

        PqrClasificacion clase;
        clase = this.obtenerClasePorCodigo("" + pqrVerbalVO.getClaseCodigo().toString());
        pqrEntity.setCodigoClase(clase);
        PqrClasificacion pqrClasificacion = this.obtenerClasificacionPorId(pqrVerbalVO.getClaseCodigo().toString());
        pqrEntity.setCodigoClase(pqrClasificacion);
        //crear el solicitante
        PqrSolicitante solicitante = obtenerSolictanteEntityPorCedula(pqrVerbalVO.getSolicitante().getCedula());
        if (solicitante == null) {
            solicitante = new PqrSolicitante();
            log.info("Apellidos-->" + pqrVerbalVO.getSolicitante().getApellido());
            log.info("Nombres-->" + pqrVerbalVO.getSolicitante().getNombre());
            log.info("Nombre Completo -->" + pqrVerbalVO.getSolicitante().getNombreCompleto());
            String apellidos = (pqrVerbalVO.getSolicitante().getApellido() != null && !pqrVerbalVO.getSolicitante().getApellido().equals("")) ? pqrVerbalVO.getSolicitante().getApellido() : pqrVerbalVO.getSolicitante().getNombre();
            solicitante.setApellidosSolicitante(apellidos);
            log.info("Apellidos Solicitante-->" + solicitante.getApellidosSolicitante());
            solicitante.setNombresSolicitante(pqrVerbalVO.getSolicitante().getNombre());
            solicitante.setCedula(pqrVerbalVO.getSolicitante().getCedula());
            solicitante.setTelefonoSolicitante(pqrVerbalVO.getSolicitante().getTelefono());
            solicitante.setCelularSolictante((pqrVerbalVO.getSolicitante().getCelular() != null && pqrVerbalVO.getSolicitante().getCelular() != "") ? pqrVerbalVO.getSolicitante().getCelular() : "0");
            solicitante.setDireccionSolicitante(pqrVerbalVO.getSolicitante().getDireccion() != null ? pqrVerbalVO.getSolicitante().getDireccion() : "X");
            solicitante.setEmailSolicitante(pqrVerbalVO.getSolicitante().getCorreoElectronico());
            log.info("vvvvvvSOLICITANTE " + pqrSolicitanteDAO.count() + 1);
            try {
                solicitante.setIdSolicitante(pqrSolicitanteDAO.count() + 1);
            } catch (Exception e) {
                log.error("Error al calcular consecutivo solicitante");
            }
            try {
                pqrSolicitanteDAO.create(solicitante);
                log.info("Solicitante Creado");
            } catch (Exception e) {
                log.error("Error al persistir solicitante: ", e);

            }
        }
        //Se asigna el solicitante creado u obtenido a la solicitud
        pqrEntity.setIdSolicitante(solicitante);

        PqrGrupo pqrGrupo = pqrGrupoDAO.find(pqrVerbalVO.getGrupoCodigo());
        pqrEntity.setIdGrupo(pqrGrupo);
        //PqrSubgrupo pqrSubgrupo = pqrSubgrupoDAO.find(pqrVerbalVO.getSubGrupoCodigo());
        PqrSubgrupo pqrSubgrupo = pqrSubgrupoDAO.find(pqrVerbalVO.getSubGrupoCodigo());
        pqrEntity.setIdSubgrupo(pqrSubgrupo);
        //se asigna el tipo de PQR de acuerdo al canal
        Integer tipo = 0;
        if (pqrVerbalVO.getTipoCanal().equals("1") || pqrVerbalVO.getTipoCanal().equals("4") || pqrVerbalVO.getTipoCanal().equals("100")) {
            tipo = 1;
        } else {
            tipo = 2;
        }
        PqrTipo pqrTipo = new PqrTipo();
        pqrTipo = pqrTipoDAO.find(tipo);
        pqrEntity.setIdTipo(pqrTipo);
        //String idPro = "" + (pqrPqrDAO.count() + 1);
        String idPro = pqrVerbalVO.getProcesoID();
        log.info("IDPROOCEDSOOOO " + (pqrPqrDAO.count() + 1));
        pqrEntity.setIdproceso(idPro);
        //Se establece el código de la cuenta
        pqrEntity.setCodigoCuenta(pqrVerbalVO.getIdCuenta());

        //Se establece el CANAL DE ATENCIÓN
        PqrCanalAtencion pqrCanalAtencion = new PqrCanalAtencion();
        pqrCanalAtencion = pqrCanalAtencionDAO.find(Integer.parseInt(pqrVerbalVO.getTipoCanal()));
        pqrEntity.setTipoCanal(pqrCanalAtencion);

        try {
            pqrPqrDAO.create(pqrEntity);
        } catch (Exception e) {
            log.error("error al guardar PQR", e);
        }
        //se crea un registro en version pqr asociado a la solicitu. 

        PqrVersionPqr pqrVersion = new PqrVersionPqr();

        PqrVersionPqrPK pqrVersionPqrPK = new PqrVersionPqrPK();
        pqrVersionPqrPK.setIdVersionPqr(pqrVersionPqrDAO.contarVersiones(idPro) + 1);
        pqrVersionPqrPK.setIdproceso(pqrEntity.getIdproceso());
        pqrVersion.setPqrVersionPqrPK(pqrVersionPqrPK);
        pqrVersion.setFechaFinalVerpqr(pqrVerbalVO.getFechaVencimiento());
        pqrVersion.setFechaRegistroVerpqr(pqrVerbalVO.getFechaSolicitud());
        pqrVersion.setEstado('A');
        pqrVersion.setRequierePruebasVerpqr("N");
        try {
            pqrVersion.setPqrPqr(pqrEntity);
            pqrVersion.setObservacionesVerpqr(pqrEntity.getPretensionPqr());
            pqrVersionPqrDAO.create(pqrVersion);
        } catch (Exception e) {
            log.error("Error al asignar pqr a version", e);
        }
        // se crea un registro en pqr pasos para asociar un paso determinado a la pqr.
        // en este caso se crea en radicado. 
        //si es pedido no se asigna paso

        if (!pqrVerbalVO.getGrupoCodigo().equals("6")) {
            try {
                PqrPasos pqrPasos = new PqrPasos();
                pqrPasos.setIdPasos(pqrPasosDAO.count() + 1);
                pqrPasos.setIdTipo(pqrTipoDAO.find(1));
                pqrPasos.setIdEstado("A");
                pqrPasos.setPqrVersionPqr(pqrVersion);
                PqrSecuenciaPasos pasos = pqrSecuenciaPasosDAO.find(obtenerPaso(pqrVerbalVO.getGrupoCodigo(), null, false, false));
                pqrPasos.setActualPasos(pasos);
                if (pasos.getPasoSiguiente() != null) {
                    pqrPasos.setSiguientePasos(pasos.getPasoSiguiente().getIdPaso() != null ? pasos.getPasoSiguiente().getIdPaso() : -1);
                } else {
                    pqrPasos.setSiguientePasos(-1);
                }
                pqrPasosDAO.create(pqrPasos);
            } catch (Exception e) {
                log.error("Error al crear pasos para pqr", e);
            }
        }
        //Se dispara el evento dependiendo del tipo de operacion invocada
        //para generar orden en comercial
        if (clase != null && clase.getAccionOperacion() != null && !clase.getAccionOperacion().equals("")) {
            char opcion = clase.getAccionOperacion().charAt(0);
            switch (opcion) {
                //Ejecutar la creacion d eun aorden de trabajo
                case 'O': {
                    int accion = this.guardarOrdenDetrabajo(pqrVerbalVO, clase, pqrVersion);
                    if (accion != 1) {
                        try {
                            throw new Exception("Error al crear orden de trabajo en comercial");
                        } catch (Exception ex) {
                            log.error("Error al crear orden de trabajo", ex);
                        }
                    }
                    break;
                }
//                case 'D':{
//                    
//                }
            }
        }
        //Se retorna el ID del proceso creado para asignarlo al técnico receptor
        return pqrVersion.getPqrPqr().getIdproceso();
    }

    /**
     * Permite obtener el solicitante por numero de documento.
     *
     * @param cedula: Nunmero de c´duela deba ser una cadena de carácteres
     * numérica
     * @return Los datos de Solcitantio al objeti SolicitanteVO
     */
    @Override
    public SolicitanteVO obtenerSolictantePorCedula(String cedula) {

        SolicitanteVO solicitanteVO = null;
        try {
            PqrSolicitante pqrSolicitante = pqrSolicitanteDAO.findByCedula(Integer.valueOf(cedula));
            if (pqrSolicitante != null) {
                solicitanteVO = new SolicitanteVO();
                solicitanteVO.setNombre(pqrSolicitante.getNombresSolicitante());
                solicitanteVO.setApellido(pqrSolicitante.getApellidosSolicitante());
                solicitanteVO.setCelular(pqrSolicitante.getCelularSolictante());
                solicitanteVO.setDireccion(pqrSolicitante.getDireccionSolicitante());
                solicitanteVO.setIdSolicitante(pqrSolicitante.getIdSolicitante());
                solicitanteVO.setCedula(pqrSolicitante.getCedula());
                solicitanteVO.setCedula(pqrSolicitante.getCedula());
                solicitanteVO.setTelefono(pqrSolicitante.getTelefonoSolicitante());
            }
        } catch (Exception e) {
            log.error("Error al obtener Solictante por cedula: ", e);
        } finally {
            return solicitanteVO;
        }
    }

    /**
     *
     * Permite obtener el estado de una solicitud.
     *
     * @return Retorna una cadena con el estado de la solicitud
     *
     * Permite obtener el estado de una solicitud.
     *
     * @return Retorna una cadena con el estado de la solicitud, separada por
     * '*' la primer aprart ees el id de proceso, la seguna es el idversion,el
     * tercero es la descripcion del estado y el cuarto y ultimo es la id de
     * estado
     */
    @Override
    public String obtenerEstadoSolicitud(String solicitud) {
        String estadoSolicitud = "NA";
        try {
            List<PqrVersionPqr> pqr = pqrVersionPqrDAO.findByIdProceso(solicitud);
            if (pqr != null && !pqr.isEmpty()) {
                PqrVersionPqr pvp = pqr.get(pqr.size());
                if (pvp != null) {
                    if (pvp.getPqrVersionpqrEstadoList() != null && !pvp.getPqrVersionpqrEstadoList().isEmpty()) {
                        boolean sw = false;
                        for (Iterator i = pvp.getPqrVersionpqrEstadoList().iterator(); (i.hasNext() && !sw);) {
                            PqrVersionpqrEstado a = (PqrVersionpqrEstado) i.next();
                            if (a.getActivo() == 1) {
                                sw = true;
                                estadoSolicitud = pvp.getPqrVersionPqrPK().getIdproceso() + "*" + String.valueOf(pvp.getPqrVersionPqrPK().getIdVersionPqr()) + "*" + a.getPqrEstado().getDescripcionEstado() + "*" + a.getPqrEstado().getIdEstado();
                            }
                        }
                    }
                }

            }
        } catch (Exception e) {
            log.error("Error al obtenr estado de la solicitud: ", e);
        } finally {
            return estadoSolicitud;
        }
    }

    /**
     * permite obtener la claser por codigo de clase
     *
     * @param claseCodigo
     * @return
     */
    private PqrClasificacion obtenerClasePorCodigo(String claseCodigo) {
        PqrClasificacion clase = null;
        try {
            clase = pqrClasificacionDAO.find(claseCodigo);
        } catch (Exception e) {
            log.error("Error al obtener claser por codigo", e);
        }
        return clase;

    }

    /**
     * obtienen la clasificacion del Pqr por id
     *
     * @param i
     * @return
     */
    private PqrClasificacion obtenerClasificacionPorId(String i) {
        PqrClasificacion pqrClasificacion = null;
        try {
            pqrClasificacion = pqrClasificacionDAO.find(i);
        } catch (Exception e) {
            log.error("Error al obtener claser por codigo");
            e.printStackTrace();
        }
        return pqrClasificacion;

    }

    private PqrSolicitante obtenerSolictanteEntityPorCedula(int cedula) {
        PqrSolicitante pqrSolicitante = null;
        try {
            pqrSolicitante = pqrSolicitanteDAO.findByCedula(cedula);
        } catch (Exception e) {
            log.error("Error al obtener Solictante por cedula: ", e);
            e.printStackTrace();
        } finally {
            return pqrSolicitante;
        }
    }

    /**
     * obtiene la lista de clasificacion para cada subgrupo.
     *
     * @param idSubgrupo
     * @return
     */
    @Override
    public List<ClaseVO> obtenerListaClasificacionPorTipoSubGrupo(int idTipoSubgrupo) {

        List<ClaseVO> listaClasificacion = new ArrayList<ClaseVO>();
        List<PqrClasificacion> listaClasificacionEntity = pqrClasificacionDAO.obtenerClasificacionPorIdTipoSubgrupo(String.valueOf(idTipoSubgrupo));
        for (PqrClasificacion pqrClasificacion : listaClasificacionEntity) {
            ClaseVO claseVO = new ClaseVO();
            claseVO.setClase(pqrClasificacion.getDescripcionClase());
            claseVO.setCodigo(Integer.parseInt(pqrClasificacion.getIdClase()));
            claseVO.setTipoServicio(pqrClasificacion.getTipoServicio());
            claseVO.setAccionOperacion(pqrClasificacion.getAccionOperacion());
            listaClasificacion.add(claseVO);
        }
        return listaClasificacion;
    }

    /**
     * Obtiene el catalogo de tipo por sugbrupo seleccionado
     *
     * @param idSubgrupo: id del subgrupo seleecionado
     * @return Lista de tipo Subgrupo
     */
    @Override
    public List<TipoSubGrupoVO> obtenerCatalogoTipoSubgrupo(int idSubgrupo) {
        List<TipoSubGrupoVO> grupoVOs = null;
        try {
            List<PqrTipoSubgrupo> pqrTipoSubgruposEntity = pqrTipoSubgrupoDAO.findByTipoPorSugbrupo(String.valueOf(idSubgrupo));
            if (pqrTipoSubgruposEntity != null && !pqrTipoSubgruposEntity.isEmpty()) {
                grupoVOs = new ArrayList<TipoSubGrupoVO>();
                for (PqrTipoSubgrupo pts : pqrTipoSubgruposEntity) {
                    TipoSubGrupoVO tsgvo = new TipoSubGrupoVO();
                    tsgvo.setId(Integer.parseInt(pts.getIdTipoSubgrupo()));
                    tsgvo.setIdSubgrupo(pts.getIdSubgrupo().getIdSubgrupo());
                    tsgvo.setNombre(pts.getNombreTipoSbgrp());
                    grupoVOs.add(tsgvo);
                }
            }
        } catch (Exception e) {
            log.error("Error al ontenr tipo subgrupo: ", e);
        } finally {
            return grupoVOs;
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
    @Override
    public GestionarUsuarioVO cambiarEstadoUsuario(String usuario) {
        GestionarUsuarioVO estadoUsuario = null;
        try {
            Usuarios usuarios = usuariosDAO.obtenerUsuarioPorCodigo(usuario);
            if (usuarios != null) {
                PqrDatosadicionalesUsuarios datosadicionalesUsuarios = pqrDatosadicionalesUsuariosDao.find(usuarios.getCodigo());
                if (datosadicionalesUsuarios != null) {
                    if (datosadicionalesUsuarios.getEstadoDetausu().intValue() == 1) {
                        estadoUsuario = new GestionarUsuarioVO();
                        estadoUsuario.setApellidos(usuarios.getNombre());
                        estadoUsuario.setDocIdentidad(usuarios.getCedula());
                        estadoUsuario.setEstadoActual((datosadicionalesUsuarios.getEstadoDetausu().intValue() == 0 ? "INACTIVO" : "ACTIVO"));
                        datosadicionalesUsuarios.setEstadoDetausu(Short.valueOf("0"));
                        datosadicionalesUsuarios.getUsuarios().setHabilitado('N');
                        estadoUsuario.setLogin(datosadicionalesUsuarios.getCodigoDetausu());
                        estadoUsuario.setNombres(usuarios.getNombre());
                        estadoUsuario.setNuevoEstado((datosadicionalesUsuarios.getEstadoDetausu().intValue() == 0 ? "INACTIVO" : "ACTIVO"));
                        if (datosadicionalesUsuarios.getPqrRolesList() != null && !datosadicionalesUsuarios.getPqrSolicitudesTecnicoList().isEmpty()) {
                            List<RolesVO> rolesVOs = new ArrayList<RolesVO>();
                            for (PqrRoles r : datosadicionalesUsuarios.getPqrRolesList()) {
                                RolesVO rolesVO = new RolesVO();
                                rolesVO.setDescripcionRol(r.getDescripcionRol());
                                rolesVO.setIdRol(r.getIdRol());
                                rolesVO.setMenusList(null);
                                rolesVO.setNombreRol(r.getNombreRol());
                                rolesVOs.add(rolesVO);
                            }
                            estadoUsuario.setRol(rolesVOs);
                        } else {
                            estadoUsuario.setRol(null);
                        }
                        pqrDatosadicionalesUsuariosDao.edit(datosadicionalesUsuarios);
                    } else {
                        if (datosadicionalesUsuarios.getEstadoDetausu().intValue() == 0) {
                            estadoUsuario = new GestionarUsuarioVO();
                            estadoUsuario.setApellidos(usuarios.getNombre());
                            estadoUsuario.setDocIdentidad(usuarios.getCedula());
                            estadoUsuario.setEstadoActual((datosadicionalesUsuarios.getEstadoDetausu().intValue() == 0 ? "INACTIVO" : "ACTIVO"));
                            datosadicionalesUsuarios.setEstadoDetausu(Short.valueOf("1"));
                            datosadicionalesUsuarios.getUsuarios().setHabilitado('S');
                            estadoUsuario.setLogin(datosadicionalesUsuarios.getCodigoDetausu());
                            estadoUsuario.setNombres(usuarios.getNombre());
                            estadoUsuario.setNuevoEstado((datosadicionalesUsuarios.getEstadoDetausu().intValue() == 0 ? "INACTIVO" : "ACTIVO"));
                            if (datosadicionalesUsuarios.getPqrRolesList() != null && !datosadicionalesUsuarios.getPqrSolicitudesTecnicoList().isEmpty()) {
                                List<RolesVO> rolesVOs = new ArrayList<RolesVO>();
                                for (PqrRoles r : datosadicionalesUsuarios.getPqrRolesList()) {
                                    RolesVO rolesVO = new RolesVO();
                                    rolesVO.setDescripcionRol(r.getDescripcionRol());
                                    rolesVO.setIdRol(r.getIdRol());
                                    rolesVO.setMenusList(null);
                                    rolesVO.setNombreRol(r.getNombreRol());
                                    rolesVOs.add(rolesVO);
                                }
                                estadoUsuario.setRol(rolesVOs);
                            } else {
                                estadoUsuario.setRol(null);
                            }
                            pqrDatosadicionalesUsuariosDao.edit(datosadicionalesUsuarios);
                        }
                    }
                }
            }
        } catch (Exception e) {
            log.error("Error al cambiar estado usuario: ", e);
        } finally {
            return estadoUsuario;
        }
    }

    /**
     * Permite obtener los datos adicionales del usuario.
     *
     * @param codigoUsuario: codigo usuario para buscar información de
     * actualización
     * @return
     */
    @Override
    public DatosAdicionalesUsuariosVO obtenerInfoUsuarioActulizacion(String codigoUsuario) {
        DatosAdicionalesUsuariosVO adicionalesUsuariosVO = null;
        try {
            Usuarios usuarios = usuariosDAO.obtenerUsuarioPorCodigo(codigoUsuario);
            if (usuarios != null) {
                PqrDatosadicionalesUsuarios datosadicionalesUsuarios = pqrDatosadicionalesUsuariosDao.find(usuarios.getCodigo());
                if (datosadicionalesUsuarios != null) {
                    adicionalesUsuariosVO = new DatosAdicionalesUsuariosVO();
                    adicionalesUsuariosVO.setCelularDetausu(datosadicionalesUsuarios.getCelularDetausu());
                    adicionalesUsuariosVO.setCodigoDetausu(datosadicionalesUsuarios.getCodigoDetausu());
                    adicionalesUsuariosVO.setDireccionDetausu(datosadicionalesUsuarios.getDireccionDetausu());
                    adicionalesUsuariosVO.setEmailDetausu(datosadicionalesUsuarios.getEmailDetausu());
                    adicionalesUsuariosVO.setEstadoDetausu((datosadicionalesUsuarios.getEstadoDetausu().intValue() == 0) ? "INACTIVO" : "ACTIVO");
                    adicionalesUsuariosVO.setIncapacidadDetausu((datosadicionalesUsuarios.getIncapacidadDetausu().intValue() == 0) ? 'N' : 'S');
                    //Se obtienen los detalles del rol del usuario
                    if (datosadicionalesUsuarios.getRolDetausu() != null) {
                        adicionalesUsuariosVO.setRolDetausu(datosadicionalesUsuarios.getRolDetausu().getIdRol());
                        adicionalesUsuariosVO.setNombreRolDetausu(datosadicionalesUsuarios.getRolDetausu().getNombreRol());
                    }
                    if (datosadicionalesUsuarios.getPqrRolesList() != null && !datosadicionalesUsuarios.getPqrRolesList().isEmpty()) {
                        List<RolesVO> rolesVOs = new ArrayList<RolesVO>();
                        for (PqrRoles pr : datosadicionalesUsuarios.getPqrRolesList()) {
                            RolesVO r = new RolesVO();
                            r.setDescripcionRol(pr.getDescripcionRol());
                            r.setIdRol(pr.getIdRol());
                            r.setMenusList(null);
                            r.setNombreRol(pr.getNombreRol());
                            rolesVOs.add(r);
                        }
                        adicionalesUsuariosVO.setRolesVOList(rolesVOs);
                    } else {
                        adicionalesUsuariosVO.setRolesVOList(null);
                    }
                    adicionalesUsuariosVO.setSolicitudesTecnicoVOList(null);
                    adicionalesUsuariosVO.setTelefonoDetausu(datosadicionalesUsuarios.getTelefonoDetausu());
                    UsuariosVO usuarioVO = new UsuariosVO();
                    usuarioVO.setClave(datosadicionalesUsuarios.getUsuarios().getClave());
                    usuarioVO.setCedula(datosadicionalesUsuarios.getUsuarios().getCedula());
                    usuarioVO.setCodigo(datosadicionalesUsuarios.getUsuarios().getCodigo());
                    usuarioVO.setFechaVence(datosadicionalesUsuarios.getUsuarios().getFechaVence());
                    usuarioVO.setHabilitado(datosadicionalesUsuarios.getUsuarios().getHabilitado());
                    usuarioVO.setNombre(datosadicionalesUsuarios.getUsuarios().getNombre());
                    adicionalesUsuariosVO.setUsuarios(usuarioVO);
                    adicionalesUsuariosVO.setVacacionesDetausu((datosadicionalesUsuarios.getVacacionesDetausu().intValue() == 0) ? 'N' : 'S');
                    CanalAtencionVO atencionVO = new CanalAtencionVO();
                    atencionVO.setCodigoCanal(datosadicionalesUsuarios.getCanalAtencion().getIdCanalAtencion());
                    atencionVO.setNombreCanal(datosadicionalesUsuarios.getCanalAtencion().getNombreCanal());
                    atencionVO.setTipoSolicitud(datosadicionalesUsuarios.getCanalAtencion().getTipoSolicitud());
                    adicionalesUsuariosVO.setCanalAtencionVO(atencionVO);
                }
            }
        } catch (Exception e) {
            log.error("Error al obtner información adicional de usuario", e);
        } finally {
            return adicionalesUsuariosVO;
        }
    }

    /**
     * Permite obtener el listado de asiganciones a un usuario del sistema
     *
     * @param codigoUsuario: codigo de login
     * @return Lsitado de solicitudes asignada aun técnico
     */
    @Override
    public List<SolicitudesTecnicoVO> obtenerListaSolicitudesUsuario(String codigoUsuario) {
        List<SolicitudesTecnicoVO> solicitudesTecnicoVOs = null;
        try {
            Usuarios usuarios = usuariosDAO.obtenerUsuarioPorCodigo(codigoUsuario);
            if (usuarios != null) {
                PqrDatosadicionalesUsuarios pdu = pqrDatosadicionalesUsuariosDao.find(usuarios);
                if (pdu != null && pdu.getPqrSolicitudesTecnicoList() != null && !pdu.getPqrSolicitudesTecnicoList().isEmpty()) {
                    solicitudesTecnicoVOs = new ArrayList<SolicitudesTecnicoVO>();
                    for (PqrSolicitudesTecnico pst : pdu.getPqrSolicitudesTecnicoList()) {
                        SolicitudesTecnicoVO stvo = new SolicitudesTecnicoVO();
                        stvo.setDetalle(pst.getDetalle());
                        stvo.setFechaFinal(pst.getFechaFinal());
                        stvo.setFechaInicio(pst.getFechaInicio());
                        stvo.setIdSolicitudTecnico(pst.getIdSolicitudTecnico());
                        solicitudesTecnicoVOs.add(stvo);
                    }
                }
            }
        } catch (Exception e) {
            log.error("Error al obtener listado nde asignaciones técnico", e);
        } finally {
            return solicitudesTecnicoVOs;
        }
    }

    private EstadoOperacionVO respuestaEstadoOperacion(Integer codigo, String mensaje, String motivo) {
        EstadoOperacionVO estadoOperacionVO = null;
        try {
            if (codigo != null && mensaje != null && !mensaje.equals("")) {
                estadoOperacionVO = new EstadoOperacionVO();
                estadoOperacionVO.setCodigoResultado(codigo);
                estadoOperacionVO.setMensaje(mensaje);
                estadoOperacionVO.setMotivo(motivo);
            }
        } catch (Exception e) {
            log.error("Error al obtener estado de operación: ", e);
        } finally {
            return estadoOperacionVO;
        }
    }

    /**
     *
     * @param pqrVerbalVO
     */
    public void guardarPQR(PQRVerbalVO pqrVerbalVO) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    /**
     *
     * @param usuario
     * @return
     */
    @Override
    public List<MenusVO> obtenerMenusUsuario(String usuario) {
        List<MenusVO> menusSalida = new ArrayList<MenusVO>();
        List<PqrMenus> menus = pqrMenusDAO.findByUsuario(usuario);
        // conversion a menusVO
        for (PqrMenus menu : menus) {
            MenusVO menuVO = new MenusVO();
            menuVO.setAccionMenu(menu.getAccionMenu());
            menuVO.setDescripcionMenu(menu.getDescripcionMenu());
            menuVO.setOpcionMenu(menu.getOpcionMenu());
            menuVO.setPermitidoMenu(menu.getPermitidoMenu().toString());
            menuVO.setUrlMenu(menu.getUrlMenu());
            menuVO.setMostrar((menu.getMostrar().equals("1")) ? true : false);
            menusSalida.add(menuVO);
        }
        return menusSalida;
    }

    /**
     * Consulta la información de la cuenta de servicios publicos sobre la cual
     * se esta realizando el requerimiento
     *
     * @param codigo: Códig d ela cuenta de servicios publicos
     * @return DatosCuentaVO: contien ela información básica de los servicisio
     * públicos
     */
    @Override
    public DatosCuentaVO buscarCuentaServicio(String codigo) {
        DatosCuentaVO cuentaVO = null;
        try {
            Maestro m = maestroDAO.find(codigo);
            if (m != null) {
                cuentaVO = new DatosCuentaVO();
                cuentaVO.setCiclo(m.getCiclo());
                cuentaVO.setDireccion(m.getDir());
                cuentaVO.setEstrato(m.getEstrato());
                cuentaVO.setMes1(m.getMes1().toString());
                cuentaVO.setMes2(m.getMes2().toString());
                cuentaVO.setMes3(m.getMes3().toString());
                cuentaVO.setMes4(m.getMes4().toString());
                cuentaVO.setMes5(m.getMes5().toString());
                cuentaVO.setMes6(m.getMes6().toString());
                cuentaVO.setNombre(m.getNombre());
                cuentaVO.setNumeroCuenta(m.getCodigo());
                cuentaVO.setPromedio(m.getPromedio().toString());
                Claser claser = claserDAO.find(m.getUso());
                if (claser != null) {
                    cuentaVO.setUso(claser.getCodigo() + " - " + claser.getNombre());
                } else {
                    cuentaVO.setUso(m.getUso());
                }
                cuentaVO.setRuta(m.getRuta());


            }
        } catch (Exception e) {
            log.error("Error al obtener datos de la cuenta de seervicio", e);
        } finally {
            return cuentaVO;
        }
    }

    /**
     * Buscar la factura por usuario en el periodo solicitado
     *
     * @param numeorCuenta: numeor de la cuenta de servicio publico
     * @param periodo: periodo de facturacion (MMAAAA)
     * @return FacturasVO: información básica de la factura requerida
     */
    @Override
    public FacturasVO buscarFacturaClientePeriodo(String numeorCuenta, String periodo) {
        FacturasVO facturasVO = null;
        try {
            Facturas f = facturasDAO.findByPeriodo(numeorCuenta, periodo);
            if (f != null) {
                facturasVO = new FacturasVO();
                facturasVO.setConsumo(f.getConsumo().toString());
                String msgEstado = "";
                //P: PENDIENTE; C: CANCELADA; N:NO PAGA
                switch (f.getEstado()) {
                    case 'N':
                        msgEstado = "NO PAGA";
                        break;
                    case 'P':
                        msgEstado = "PENDIENTE";
                        break;
                    case 'C':
                        msgEstado = "CANCELADA";
                        break;
                }
                facturasVO.setEstado(msgEstado);
                facturasVO.setFechaPago(f.getFechapago());
                facturasVO.setLecturaActual(f.getLactual().toString());
                facturasVO.setLecturaAnterior(f.getLanterior().toString());
                facturasVO.setNumeroCuenta(f.getUsuario());
                facturasVO.setNumeroFactura(f.getNumero().toString());
                facturasVO.setPeriodo(f.getPeriodo());
                facturasVO.setPeriodoFinal(f.getPeriodof());
                facturasVO.setPeriodoInicial(f.getPeriodoi());
                facturasVO.setTotalAPagar(f.getTotalapagar().toString());
                facturasVO.setValorPago(f.getValorpago() != null ? f.getValorpago().toString() : "0.00");
            }
        } catch (Exception e) {
            log.error("Error al obtner periodo: ", e);
        } finally {
            return facturasVO;
        }
    }

    /**
     * Permite buscar el detalle de la factura con sus repspectivos conceptos
     *
     * @param numeroFactura: numeor de la factura a detallar
     * @return DetalleFacturaVO, contiene los detalles de las facturas
     * seleccionadas para ampliar información
     */
    @Override
    public List<DetalleFacturaVO> verDetalleFactura(String numeroFactura) {
        List<DetalleFacturaVO> detalleFacturaVO = null;
        try {
            List<Detafac> detafac = detafacDAO.findByNumero(new Double(numeroFactura));
            if (detafac != null && !detafac.isEmpty()) {
                detalleFacturaVO = new ArrayList<DetalleFacturaVO>();
                for (Detafac d : detafac) {
                    DetalleFacturaVO df = new DetalleFacturaVO();
                    df.setCodigoConcepto(d.getDetafacPK().getConcepto());
                    log.info("COD. CONCEPTO: " + d.getDetafacPK().getConcepto());
                    Conceptos c = conceptosDAO.find(d.getDetafacPK().getConcepto());
                    df.setDetalleConcepto(c.getNombre());
                    df.setDocumento(d.getDocumento());
                    df.setNumeroFactura(d.getDetafacPK().getNumero().toString());
                    df.setSaldo(d.getSaldo() != null ? d.getSaldo().toString() : "0.00");
                    df.setValorFactura(d.getValor() != null ? d.getValor().toString() : "0.00");
                    detalleFacturaVO.add(df);
                }
            }
        } catch (Exception e) {
            log.error("Error al obtener detalle de la factura: ", e);
        } finally {
            return detalleFacturaVO;
        }
    }

    /**
     * asigna el tecnico con el codigo que se recibe por parametro a la pqr con
     * idProceso recibido en los parametros
     *
     * @param idProceso
     * @param codigoUsuario
     * @return
     */
    @Override
    public DatosAdicionalesUsuariosVO asignarTecnico(String idProceso, String codigoUsuario) {

        EstadoOperacionVO estadoOperacion = new EstadoOperacionVO();
        PqrPqr pqr = pqrPqrDAO.find(idProceso);
        DatosAdicionalesUsuariosVO adicionalesUsuariosVO = null;
        if (pqr != null) {

            PqrDatosadicionalesUsuarios pdu = pqrDatosadicionalesUsuariosDao.find(codigoUsuario);

            PqrSolicitudesTecnico pqrSolicitudesTecnicoSave = new PqrSolicitudesTecnico();
            pqrSolicitudesTecnicoSave.setFechaFinal(pqr.getFechaFinalizacion());
            pqrSolicitudesTecnicoSave.setDetalle("ASIGNACION INICIAL");
            pqrSolicitudesTecnicoSave.setFechaInicio(pqr.getFechaSolicitudPqr());
            pqrSolicitudesTecnicoSave.setIdVersionPqr(pqr.getPqrVersionPqrList().get(0));
            pqrSolicitudesTecnicoSave.setPqrDatosadicionalesUsuariosList(null);
            pqrSolicitudesTecnicoSave.setPqrDocumentoList(null);
            pqrSolicitudesTecnicoSave.setTecnicoUsuario(codigoUsuario);
            pqrSolicitudesTecnicoSave.setIdSolicitudTecnico(pqrSolicitudesTecnicoDAO.count() + 1);

            adicionalesUsuariosVO = new DatosAdicionalesUsuariosVO();

            adicionalesUsuariosVO.setCelularDetausu(pdu.getCelularDetausu());
            adicionalesUsuariosVO.setCodigoDetausu(pdu.getCodigoDetausu());
            adicionalesUsuariosVO.setDireccionDetausu(pdu.getDireccionDetausu());
            adicionalesUsuariosVO.setEmailDetausu(pdu.getEmailDetausu());
            adicionalesUsuariosVO.setEstadoDetausu(pdu.getEstadoDetausu().intValue() == 0 ? "INACTIVO" : "ACTIVO");
            adicionalesUsuariosVO.setIncapacidadDetausu(pdu.getIncapacidadDetausu().intValue() == 0 ? 'N' : 'S');
            adicionalesUsuariosVO.setRolDetausu(pdu.getRolDetausu().getIdRol());

            try {
                pqrSolicitudesTecnicoDAO.create(pqrSolicitudesTecnicoSave);
                estadoOperacion.setCodigoResultado(1);
                estadoOperacion.setMensaje("Usuario Asignado a la pqr " + idProceso);
            } catch (Exception e) {
                estadoOperacion.setCodigoResultado(0);
                estadoOperacion.setMensaje("Usuario No Asignado a la pqr " + idProceso + "Error " + e.getMessage());
                log.error("no se pudo asignar el usuairo inicial " + e.getMessage());
            }

        }

        adicionalesUsuariosVO.setEstadoOperacionVO(estadoOperacion);

        return adicionalesUsuariosVO;
    }

    /**
     * Asigna el técnico ejecutor del PQR
     *
     * @return Los datos del tecnico ejecutor.
     */
    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public DatosAdicionalesUsuariosVO asignarTecnicoEjecutor(String idProceso) {
        DatosAdicionalesUsuariosVO adicionalesUsuariosVO = null;
        try {
            if (!verificarTecnicoNoAsginado(idProceso)) {
                List<PqrDatosadicionalesUsuarios> datosadicionalesUsuarioses = pqrDatosadicionalesUsuariosDao.findByUserRol(Integer.valueOf("3"));
                List<TecnicoElegibleVO> elegibleVOs = null;
                if (datosadicionalesUsuarioses != null && !datosadicionalesUsuarioses.isEmpty()) {
                    elegibleVOs = new ArrayList<TecnicoElegibleVO>();
                    for (PqrDatosadicionalesUsuarios pdu : datosadicionalesUsuarioses) {
                        Integer conteo = pqrSolicitudesTecnicoDAO.contarProcesosByUsuario(pdu.getCodigoDetausu());
                        TecnicoElegibleVO elegibleVO = new TecnicoElegibleVO(pdu.getCodigoDetausu(), conteo);
                        elegibleVOs.add(elegibleVO);
                    }
                    Collections.sort(elegibleVOs, new Comparator() {
                        @Override
                        public int compare(Object o1, Object o2) {
                            TecnicoElegibleVO t1 = (TecnicoElegibleVO) o1;
                            TecnicoElegibleVO t2 = (TecnicoElegibleVO) o2;
                            return t1.getNumeroProcesos().compareTo(t2.getNumeroProcesos());
                        }
                    });
                    TecnicoElegibleVO elegibleVO = elegibleVOs.get(0);
                    PqrPqr pqr = pqrPqrDAO.find(idProceso);
                    if (pqr != null) {
                        PqrDatosadicionalesUsuarios pdu = pqrDatosadicionalesUsuariosDao.find(elegibleVO.getUsuario());
                        PqrSolicitudesTecnico pqrSolicitudesTecnicoSave = new PqrSolicitudesTecnico();
                        pqrSolicitudesTecnicoSave.setFechaFinal(pqr.getFechaFinalizacion());
                        pqrSolicitudesTecnicoSave.setDetalle("ASIGNACION INICIAL");
                        pqrSolicitudesTecnicoSave.setFechaInicio(pqr.getFechaSolicitudPqr());
                        pqrSolicitudesTecnicoSave.setIdVersionPqr(pqr.getPqrVersionPqrList().get(0));
                        pqrSolicitudesTecnicoSave.setPqrDatosadicionalesUsuariosList(null);
                        pqrSolicitudesTecnicoSave.setPqrDocumentoList(null);
                        pqrSolicitudesTecnicoSave.setTecnicoUsuario(elegibleVO.getUsuario());
                        pqrSolicitudesTecnicoSave.setIdSolicitudTecnico(pqrSolicitudesTecnicoDAO.count() + 1);
                        pqrSolicitudesTecnicoDAO.create(pqrSolicitudesTecnicoSave);
                        //Actualizar funcionario en orden de trabajo
                        int funcionario = actualizarFuncionarioOrdendeTrabajo(idProceso, elegibleVO.getUsuario());
                        if (funcionario != 1) {
                            throw new Exception("Error al modificar orden de trabajo en comercial");
                        }
                        adicionalesUsuariosVO = new DatosAdicionalesUsuariosVO();
                        adicionalesUsuariosVO.setCelularDetausu(pdu.getCelularDetausu());
                        adicionalesUsuariosVO.setCodigoDetausu(pdu.getCodigoDetausu());
                        adicionalesUsuariosVO.setDireccionDetausu(pdu.getDireccionDetausu());
                        adicionalesUsuariosVO.setEmailDetausu(pdu.getEmailDetausu());
                        adicionalesUsuariosVO.setEstadoDetausu(pdu.getEstadoDetausu().intValue() == 0 ? "INACTIVO" : "ACTIVO");
                        adicionalesUsuariosVO.setIncapacidadDetausu(pdu.getIncapacidadDetausu().intValue() == 0 ? 'N' : 'S');
                        adicionalesUsuariosVO.setRolDetausu(pdu.getRolDetausu().getIdRol());
                        if (pdu.getPqrRolesList() != null && !pdu.getPqrRolesList().isEmpty()) {
                            List<RolesVO> rolesVOs = new ArrayList<RolesVO>();
                            for (PqrRoles pr : pdu.getPqrRolesList()) {
                                RolesVO r = new RolesVO();
                                r.setDescripcionRol(pr.getDescripcionRol());
                                r.setIdRol(pr.getIdRol());
                                r.setMenusList(null);
                                r.setNombreRol(pr.getNombreRol());
                                rolesVOs.add(r);
                            }
                            adicionalesUsuariosVO.setRolesVOList(rolesVOs);
                        } else {
                            adicionalesUsuariosVO.setRolesVOList(null);
                        }
                        adicionalesUsuariosVO.setSolicitudesTecnicoVOList(null);
                        adicionalesUsuariosVO.setTelefonoDetausu(pdu.getTelefonoDetausu());
                        UsuariosVO usuarioVO = new UsuariosVO();
                        usuarioVO.setClave(pdu.getUsuarios().getClave());
                        usuarioVO.setCedula(pdu.getUsuarios().getCedula());
                        usuarioVO.setCodigo(pdu.getUsuarios().getCodigo());
                        usuarioVO.setFechaVence(pdu.getUsuarios().getFechaVence());
                        usuarioVO.setHabilitado(pdu.getUsuarios().getHabilitado());
                        usuarioVO.setNombre(pdu.getUsuarios().getNombre());
                        adicionalesUsuariosVO.setUsuarios(usuarioVO);
                        adicionalesUsuariosVO.setVacacionesDetausu(pdu.getVacacionesDetausu().intValue() == 0 ? 'N' : 'S');
                        EstadoOperacionVO operacionVO = new EstadoOperacionVO();
                        operacionVO.setCodigoResultado(1);
                        operacionVO.setMensaje("Operacion realizada con éxito");
                        operacionVO.setMotivo("");
                        adicionalesUsuariosVO.setEstadoOperacionVO(operacionVO);


                    }
                }
            } else {
                //objeto de respuesta
                EstadoOperacionVO eovo = new EstadoOperacionVO();
                eovo.setCodigoResultado(0);
                eovo.setMensaje("No es posible asignar Tecnico");
                eovo.setMotivo("YA tiene técnico asignado");
                adicionalesUsuariosVO = new DatosAdicionalesUsuariosVO();
                adicionalesUsuariosVO.setEstadoOperacionVO(eovo);
            }
        } catch (Exception e) {
            log.error("Error al asignar tecnico ejecutor: ", e);
        } finally {
            return adicionalesUsuariosVO;
        }
    }

    /**
     * Verifica si el pqr ya tiene o no técnico asignado
     *
     * @param idProceso númeor de PQR a verificar
     * @return False no asignado, True asignado ya
     */
    private Boolean verificarTecnicoNoAsginado(String idProceso) {
        Boolean resultado = false;
        try {

            PqrPqr pqr = pqrPqrDAO.find(idProceso);
            if (pqr != null) {

                PqrSolicitudesTecnico pqrSolicitudesTecnico = pqrSolicitudesTecnicoDAO.findByIdProceso(pqr.getPqrVersionPqrList().get(0));
                if (pqrSolicitudesTecnico != null) {
                    resultado = true;
                }
            }
        } catch (Exception e) {
            log.error("Error al verificar técnico no asignado aun: ", e);
        } finally {
            return resultado;
        }
    }

    @Override
    public Date calcularFechaVencimientoReq(Calendar fechaInicioRequerimiento, int diasACalcular) {
        //Se calculan los quince días hábiles posteriores a la fecha actual
        int diasHabilesCalculados = 0;
        //Se obtienen los posibles festivos
        Calendar fechaFinFestivos = Calendar.getInstance();
        fechaFinFestivos.setTime(fechaInicioRequerimiento.getTime());
        fechaFinFestivos.add(Calendar.MONTH, 3);
        //Se crea la lista para guardar las fechas de festivo como String
        List<String> stringsFestivos = null;
        List<PqrFestivos> listaFestivos = pqrFestivosDAO.findRangoFestivos(fechaInicioRequerimiento.getTime(), fechaFinFestivos.getTime());
        if (null != listaFestivos && listaFestivos.size() > 0) {
            //Se transforman las fechas de la lista a String para no tener problemas
            //de comparación por zonas horarias
            stringsFestivos = fechasFestivosComoString(listaFestivos);
            listaFestivos = null;
        }
        //La fecha de vencimiento se inicia con la fecha de inicio del
        //requerimiento para realizar el conteo a partir de ese punto
        Calendar fechaVencimientoCalculada = fechaInicioRequerimiento;
        while (diasHabilesCalculados < diasACalcular) {
            //Se hace el cálculo adicionando un día a la vez para poder 
            //determinar si es o no hábil            
            if (Calendar.SATURDAY != fechaVencimientoCalculada.get(Calendar.DAY_OF_WEEK)
                    && Calendar.SUNDAY != fechaVencimientoCalculada.get(Calendar.DAY_OF_WEEK)
                    && !(esFestivo(fechaVencimientoCalculada.getTime(), stringsFestivos))) {
                //Si el día adicionado no es Sábado, ni Domingo, ni festivo
                //entonces se aumentará el contador de días hábiles calculados
                diasHabilesCalculados++;
            }
            //Se adiciona un día
            fechaVencimientoCalculada.add(Calendar.DAY_OF_YEAR, 1);
        }
        return fechaVencimientoCalculada.getTime();
    }

    private Boolean esFestivo(Date fechaAConsultar, List<String> listaStringFestivos) {
        Boolean respuesta = Boolean.FALSE;
        if (null != listaStringFestivos) {
            SimpleDateFormat fechaConsultaConFormato = new SimpleDateFormat("dd-MM-yyyy");
            String textoFechaConsulta = fechaConsultaConFormato.format(fechaAConsultar);
            try {
                for (String fechaFestivoString : listaStringFestivos) {
                    if (textoFechaConsulta.equals(fechaFestivoString)) {
                        respuesta = Boolean.TRUE;
                        listaStringFestivos.remove(fechaFestivoString);
                        break;
                    }
                }
            } catch (Exception e) {
                log.error("Error al consultar una fecha festivo", e);
            } finally {
                return respuesta;
            }
        }
        return respuesta;
    }

    private List<String> fechasFestivosComoString(List<PqrFestivos> listaFestivos) {
        List<String> respuesta = new ArrayList<String>(listaFestivos.size());
        for (PqrFestivos pqrFestivos : listaFestivos) {
            SimpleDateFormat fechaFestivoConFormato = new SimpleDateFormat("dd-MM-yyyy");
            String textoFechaFestivo = fechaFestivoConFormato.format(pqrFestivos.getFechaFestivo());
            respuesta.add(textoFechaFestivo);
        }
        return respuesta;
    }

    /**
     * Permite obtener el listado de PQR asociados al usuario que ha ingresado
     * en la solución
     *
     * @param usuario: Nombre de usuario
     * @return Lista de Pqr pertenecientes a un usuario
     */
    @Override
    public List<PqrPqrVO> obtenerPQRPorUsuario(String usuario) {
        List<PqrPqrVO> pqrPqrVOs = null;
        try {
            List<PqrSolicitudesTecnico> solicitudesTecnicos = pqrSolicitudesTecnicoDAO.findByTecnicoUsuario(usuario);
            if (solicitudesTecnicos != null && !solicitudesTecnicos.isEmpty()) {
                pqrPqrVOs = new ArrayList<PqrPqrVO>();
                for (PqrSolicitudesTecnico pst : solicitudesTecnicos) {
                    PqrPqr pqr = pqrPqrDAO.find(pst.getIdVersionPqr().getPqrVersionPqrPK().getIdproceso());
                    if (pqr != null) {
                        PqrPqrVO pqrPqrVO = new PqrPqrVO();
                        ClaseVO claseVO = new ClaseVO();
                        claseVO.setClase(pqr.getCodigoClase().getNombreClase());
                        claseVO.setCodigo(Integer.parseInt(pqr.getCodigoClase().getIdClase()));
                        claseVO.setTipoServicio(pqr.getCodigoClase().getTipoServicio());
                        claseVO.setAccionOperacion(pqr.getCodigoClase().getAccionOperacion());
                        pqrPqrVO.setCodigoClase(claseVO);
                        pqrPqrVO.setCodigoCuenta(pqr.getCodigoCuenta());
                        pqrPqrVO.setFechaFinalizacion(pqr.getFechaFinalizacion());
                        pqrPqrVO.setFechaSolicitudPqr(pqr.getFechaSolicitudPqr());
                        GrupoVO grupoVO = new GrupoVO();
                        grupoVO.setCodigo(Integer.parseInt(pqr.getIdGrupo().getIdGrupo()));
                        grupoVO.setGrupo(pqr.getIdGrupo().getNombreGrupo());
                        pqrPqrVO.setIdGrupo(grupoVO);
                        SolicitanteVO solicitanteVO = new SolicitanteVO();
                        solicitanteVO.setApellido(pqr.getIdSolicitante().getApellidosSolicitante());
                        solicitanteVO.setCedula(pqr.getIdSolicitante().getCedula());
                        solicitanteVO.setCelular(pqr.getIdSolicitante().getCelularSolictante());
                        solicitanteVO.setDireccion(pqr.getIdSolicitante().getDireccionSolicitante());
                        solicitanteVO.setIdSolicitante(pqr.getIdSolicitante().getIdSolicitante());
                        solicitanteVO.setNombre(pqr.getIdSolicitante().getNombresSolicitante());
                        solicitanteVO.setTelefono(pqr.getIdSolicitante().getTelefonoSolicitante());
                        pqrPqrVO.setIdSolicitante(solicitanteVO);
                        SubGrupoVo subGrupoVo = new SubGrupoVo();
                        subGrupoVo.setCodigo(Integer.parseInt(pqr.getIdSubgrupo().getIdSubgrupo()));
                        subGrupoVo.setSubgrupo(pqr.getIdSubgrupo().getNombreSubgrupo());
                        pqrPqrVO.setIdSubgrupo(subGrupoVo);
                        TipoPqrVO tipoPqrVO = new TipoPqrVO();
                        tipoPqrVO.setIdTipo(pqr.getIdTipo().getIdTipo());
                        tipoPqrVO.setNombre(pqr.getIdTipo().getNombreTipo());
                        pqrPqrVO.setIdTipo(tipoPqrVO);
                        pqrPqrVO.setIdproceso(pqr.getIdproceso());
                        if (pqr.getPqrVersionPqrList() != null && !pqr.getPqrVersionPqrList().isEmpty()) {
                            List<VersionPqrVO> versionPqrVOs = new ArrayList<VersionPqrVO>();
                            for (PqrVersionPqr pvp : pqr.getPqrVersionPqrList()) {
                                VersionPqrVO versionPqrVO = new VersionPqrVO();
                                versionPqrVO.setFechaFinalVerpqr(pvp.getFechaFinalVerpqr());
                                versionPqrVO.setFechaRegistroVerpqr(pvp.getFechaRegistroVerpqr());
                                versionPqrVO.setIdPasos(pvp.getIdPasos() != null ? pvp.getIdPasos() : 0);
                                versionPqrVO.setIdVersionPqr(pvp.getPqrVersionPqrPK().getIdVersionPqr());
                                versionPqrVO.setIdproceso(pvp.getPqrVersionPqrPK().getIdproceso());
                                versionPqrVO.setObservacionesVerpqr(pvp.getObservacionesVerpqr());
                                versionPqrVO.setTipoSoporteVerpqr(pvp.getTipoSoporteVerpqr());
                                PqrSolicitudesTecnico solicitudesTecnico = pqrSolicitudesTecnicoDAO.findByIdProceso(pvp);
                                if (solicitudesTecnico != null) {
                                    PqrDatosadicionalesUsuarios datosadicionalesUsuarios = pqrDatosadicionalesUsuariosDao.find(solicitudesTecnico.getTecnicoUsuario());
                                    if (datosadicionalesUsuarios != null) {
                                        versionPqrVO.setCodigoTecnico(datosadicionalesUsuarios.getCodigoDetausu());
                                        versionPqrVO.setNombreTecnico(datosadicionalesUsuarios.getUsuarios().getNombre());
                                    }
                                }
                                versionPqrVOs.add(versionPqrVO);
                            }
                            pqrPqrVO.setPqrVersionPqrList(versionPqrVOs);
                        } else {
                            pqrPqrVO.setPqrVersionPqrList(null);
                        }
                        pqrPqrVO.setPretensionPqr(pqr.getPretensionPqr());
                        pqrPqrVO.setNombreCanal(pqr.getTipoCanal().getNombreCanal());
                        pqrPqrVOs.add(pqrPqrVO);
                    }
                }
            }
        } catch (Exception e) {
            log.error("Error al obtener lista de PQR asociados al usuario: ", e);
        } finally {
            return pqrPqrVOs;
        }

    }

    /**
     * Obtiene un Pqr por IDPROCESO
     *
     * @param idProceso: id del proceso a buscar
     * @return Obejto de consulta PQRPQR con sus respectivas vaersiones
     */
    @Override
    public PqrPqrVO obtenerPQRPorIdProceso(String idProceso) {
        PqrPqrVO pqrPqrVOs = null;
        try {
            PqrPqr pqr = pqrPqrDAO.find(idProceso);
            if (pqr != null) {
                PqrPqrVO pqrPqrVO = new PqrPqrVO();
                ClaseVO claseVO = new ClaseVO();
                claseVO.setClase(pqr.getCodigoClase().getNombreClase());
                claseVO.setCodigo(Integer.parseInt(pqr.getCodigoClase().getIdClase()));
                claseVO.setAccionOperacion(pqr.getCodigoClase().getAccionOperacion());
                claseVO.setTipoServicio(pqr.getCodigoClase().getTipoServicio());
                pqrPqrVO.setCodigoClase(claseVO);
                pqrPqrVO.setCodigoCuenta(pqr.getCodigoCuenta());
                pqrPqrVO.setFechaFinalizacion(pqr.getFechaFinalizacion());
                pqrPqrVO.setFechaSolicitudPqr(pqr.getFechaSolicitudPqr());
                GrupoVO grupoVO = new GrupoVO();
                grupoVO.setCodigo(Integer.parseInt(pqr.getIdGrupo().getIdGrupo()));
                grupoVO.setGrupo(pqr.getIdGrupo().getNombreGrupo());
                pqrPqrVO.setIdGrupo(grupoVO);
                SolicitanteVO solicitanteVO = new SolicitanteVO();
                solicitanteVO.setApellido(pqr.getIdSolicitante().getApellidosSolicitante());
                solicitanteVO.setCedula(pqr.getIdSolicitante().getCedula());
                solicitanteVO.setIdentificacion("" + pqr.getIdSolicitante().getCedula());
                solicitanteVO.setCelular(pqr.getIdSolicitante().getCelularSolictante());
                solicitanteVO.setDireccion(pqr.getIdSolicitante().getDireccionSolicitante());
                solicitanteVO.setIdSolicitante(pqr.getIdSolicitante().getIdSolicitante());
                solicitanteVO.setNombre(pqr.getIdSolicitante().getNombresSolicitante());
                solicitanteVO.setNombreCompleto(pqr.getIdSolicitante().getNombresSolicitante());
                solicitanteVO.setTelefono(pqr.getIdSolicitante().getTelefonoSolicitante());
                pqrPqrVO.setIdSolicitante(solicitanteVO);
                SubGrupoVo subGrupoVo = new SubGrupoVo();
                subGrupoVo.setCodigo(Integer.parseInt(pqr.getIdSubgrupo().getIdSubgrupo()));
                subGrupoVo.setSubgrupo(pqr.getIdSubgrupo().getNombreSubgrupo());
                pqrPqrVO.setIdSubgrupo(subGrupoVo);
                TipoPqrVO tipoPqrVO = new TipoPqrVO();
                tipoPqrVO.setIdTipo(pqr.getIdTipo().getIdTipo());
                tipoPqrVO.setNombre(pqr.getIdTipo().getNombreTipo());
                pqrPqrVO.setIdTipo(tipoPqrVO);
                pqrPqrVO.setIdproceso(pqr.getIdproceso());
                if (pqr.getPqrVersionPqrList() != null && !pqr.getPqrVersionPqrList().isEmpty()) {
                    List<VersionPqrVO> versionPqrVOs = new ArrayList<VersionPqrVO>();
                    for (PqrVersionPqr pvp : pqr.getPqrVersionPqrList()) {
                        VersionPqrVO versionPqrVO = new VersionPqrVO();
                        versionPqrVO.setFechaFinalVerpqr(pvp.getFechaFinalVerpqr());
                        versionPqrVO.setFechaRegistroVerpqr(pvp.getFechaRegistroVerpqr());
                        versionPqrVO.setIdPasos(pvp.getIdPasos() != null ? pvp.getIdPasos() : 0);
                        versionPqrVO.setIdVersionPqr(pvp.getPqrVersionPqrPK().getIdVersionPqr());
                        versionPqrVO.setIdproceso(pvp.getPqrVersionPqrPK().getIdproceso());
                        versionPqrVO.setObservacionesVerpqr(pvp.getObservacionesVerpqr());
                        versionPqrVO.setTipoSoporteVerpqr(pvp.getTipoSoporteVerpqr());
                        switch (versionPqrVO.getTipoSoporteVerpqr()) {
                            case 0:
                                versionPqrVO.setNombreTipoSoporte("Soporte técnico");
                                break;
                            case 1:
                                versionPqrVO.setNombreTipoSoporte("Soporte jurídico");
                                break;
                        }
                        PqrSolicitudesTecnico solicitudesTecnico = pqrSolicitudesTecnicoDAO.findByIdProceso(pvp);
                        if (solicitudesTecnico != null) {
                            PqrDatosadicionalesUsuarios datosadicionalesUsuarios = pqrDatosadicionalesUsuariosDao.find(solicitudesTecnico.getTecnicoUsuario());
                            if (datosadicionalesUsuarios != null) {
                                versionPqrVO.setCodigoTecnico(datosadicionalesUsuarios.getCodigoDetausu());
                                versionPqrVO.setNombreTecnico(datosadicionalesUsuarios.getUsuarios().getNombre());
                                versionPqrVO.setNombreEstadoTecnico((datosadicionalesUsuarios.getEstadoDetausu() == 1) ? "Activo" : "Inactivo");
                                if (null != datosadicionalesUsuarios.getGrupoTecnico()) {
                                    versionPqrVO.setNombreGrupoTecnico(datosadicionalesUsuarios.getGrupoTecnico().getNombreGrupoTecnico());
                                }
                            }
                        }
                        versionPqrVOs.add(versionPqrVO);
                    }
                    pqrPqrVO.setPqrVersionPqrList(versionPqrVOs);
                } else {
                    pqrPqrVO.setPqrVersionPqrList(null);
                }
                pqrPqrVO.setPretensionPqr(pqr.getPretensionPqr());
                pqrPqrVO.setNombreCanal(pqr.getTipoCanal().getNombreCanal());
                CanalAtencionVO canalAtencion = new CanalAtencionVO();
                canalAtencion.setCodigoCanal(pqr.getTipoCanal().getIdCanalAtencion());
                canalAtencion.setNombreCanal(pqr.getTipoCanal().getNombreCanal());
                canalAtencion.setTipoSolicitud(pqr.getTipoCanal().getTipoSolicitud());
                pqrPqrVO.setCanalAtencion(canalAtencion);
                pqrPqrVOs = pqrPqrVO;
            }
        } catch (Exception e) {
            log.error("Error al obtener PQR por IdProceso: ", e);
        } finally {
            return pqrPqrVOs;
        }

    }

    /**
     * Consulta los tecnicos por el area indicada para suministrar insumnos de
     * información al técnico ejecutor
     *
     * @param rolArea: 3 Área Técnica; 5 Área Jurídica
     * @return: lsiatdos de tecnicos asignables
     */
    @Override
    public List<TecnicoAsignableVO> obtenerTecnicosArea(String rolArea, String codigoUsuario) {
        List<TecnicoAsignableVO> tecnicoElegibleVOs = null;
        try {
            List<PqrDatosadicionalesUsuarios> datosadicionalesUsuarioses = pqrDatosadicionalesUsuariosDao.findByUserRol(Integer.valueOf(rolArea));
            if (datosadicionalesUsuarioses != null && !datosadicionalesUsuarioses.isEmpty()) {
                tecnicoElegibleVOs = new ArrayList<TecnicoAsignableVO>();
                for (PqrDatosadicionalesUsuarios pdu : datosadicionalesUsuarioses) {
                    if (!codigoUsuario.equals(pdu.getCodigoDetausu())) {
                        TecnicoAsignableVO tavo = new TecnicoAsignableVO();
                        tavo.setCelularDetausu(pdu.getCelularDetausu());
                        tavo.setCodigoDetausu(pdu.getCodigoDetausu());
                        tavo.setDireccionDetausu(pdu.getDireccionDetausu());
                        tavo.setEmailDetausu(pdu.getEmailDetausu());
                        tavo.setEstadoDetausu(pdu.getEstadoDetausu());
                        tavo.setIncapacidadDetausu(pdu.getIncapacidadDetausu());
                        tavo.setNumeroProcesos(pqrSolicitudesTecnicoDAO.contarProcesosByUsuario(pdu.getCodigoDetausu()));
                        tavo.setRolDetausu(pdu.getRolDetausu().getIdRol());
                        tavo.setTelefonoDetausu(pdu.getTelefonoDetausu());
                        UsuariosVO usuariosVO = new UsuariosVO();
                        usuariosVO.setCedula(pdu.getUsuarios().getCedula());
                        usuariosVO.setClave(pdu.getUsuarios().getClave());
                        usuariosVO.setCodigo(pdu.getUsuarios().getCodigo());
                        usuariosVO.setEstado(pdu.getUsuarios().getEstado() != null ? pdu.getUsuarios().getEstado() : 'N');
                        usuariosVO.setFechaVence(pdu.getUsuarios().getFechaVence());
                        usuariosVO.setHabilitado(pdu.getUsuarios().getEstado() != null ? pdu.getUsuarios().getEstado() : 'N');
                        usuariosVO.setNombre(pdu.getUsuarios().getNombre());
                        tavo.setUsuarios(usuariosVO);
                        tavo.setVacacionesDetausu(pdu.getVacacionesDetausu());

                        //Se asigna el grupo técnico
                        if (pdu.getGrupoTecnico() != null) {
                            tavo.setCodigoGrupoTecnico(pdu.getGrupoTecnico().getIdGrupoTecnico());
                            tavo.setNombreGrupoTecnico(pdu.getGrupoTecnico().getNombreGrupoTecnico());
                        }

                        tecnicoElegibleVOs.add(tavo);
                    }
                }
                Collections.sort(tecnicoElegibleVOs, new Comparator() {
                    @Override
                    public int compare(Object o1, Object o2) {
                        TecnicoAsignableVO ta1 = (TecnicoAsignableVO) o1;
                        TecnicoAsignableVO ta2 = (TecnicoAsignableVO) o2;
                        return ta1.getNumeroProcesos().compareTo(ta2.getNumeroProcesos());
                    }
                });
            }
        } catch (Exception e) {
            log.error("Error al obtener tecnicos elegibles para Area", e);
        } finally {
            return tecnicoElegibleVOs;
        }
    }

    @Override
    public String obtenerSiguienteIdProceso() {
        StringBuilder radicado = new StringBuilder();
        String idSolicitud = "" + (pqrPqrDAO.count() + 1);
        String codigoDependencia = "100";
        //EL numero de radicación es así:
        //Año(4)dependencia(3)Consecutivo(3) ej: 2013100002
        String anio = Integer.toString(Calendar.getInstance().get(Calendar.YEAR));
        String dependencia = new String(codigoDependencia);
        Formatter fmt = new Formatter();
        idSolicitud = fmt.format("%03d", Integer.parseInt(idSolicitud)).toString();
        radicado.append(anio).append(dependencia).append(idSolicitud);
        fmt = new Formatter();
        return radicado.toString();


        //return ponerCerosANumCuenta(idSolicitud);


    }

    /**
     * *
     * obtiene los datos asociados a la entidada Maestro a partir del codigo
     *
     * @param codigoCuenta
     */
    @Override
    public SolicitanteVO obtenerDatosMaestroUsuarioPorCodigoCuenta(String codigoCuenta) {
        SolicitanteVO maestroUsuario = null;
        try {
            Maestro maestro = maestroDAO.obtenerUsuarioPorCodigoCuenta(codigoCuenta);
            if (maestro != null) {
                maestroUsuario = new SolicitanteVO();
                maestroUsuario.setNombre(maestro.getNombre());
                maestroUsuario.setIdentificacion(maestro.getCedula());
                maestroUsuario.setDireccion(maestro.getDir());
                maestroUsuario.setTelefono(maestro.getTel());
                //maestroUsuario.setCorreoElectronico(maestro.getCorreo());
            }
        } catch (Exception e) {
            log.error("Error al obtene detalel de cuenta ", e);
        } finally {
            return maestroUsuario;
        }
    }

    /**
     * Obtiene la lista del grupo técncio al cual se va a asignar la PQR
     *
     * @return Lista de Grupos Técnciso con su respectivo código para buscar
     * usuarios porteriormente
     */
    @Override
    public List<GruposTecnicosVO> obtenerCatalogoGrupoTecnico() {
        List<GruposTecnicosVO> gruposTecnicosVOs = null;
        try {
            List<PqrGruposTecnicos> gruposTecnicos = pqrGruposTecnicosDAO.findAll();
            if (gruposTecnicos != null && !gruposTecnicos.isEmpty()) {
                gruposTecnicosVOs = new ArrayList<GruposTecnicosVO>();
                for (PqrGruposTecnicos pgt : gruposTecnicos) {
                    GruposTecnicosVO gtvo = new GruposTecnicosVO();
                    gtvo.setGrupoTecnico(pgt.getIdGrupoTecnico());
                    gtvo.setNombreGrupoTecnico(pgt.getNombreGrupoTecnico());
                    gruposTecnicosVOs.add(gtvo);
                }
            }
        } catch (Exception e) {
            log.error("Error al Obtener Grupos Técnicos: ", e);
        } finally {
            return gruposTecnicosVOs;
        }
    }

    /**
     * Obtiene el lista de técnicos ordenados por numero de procesos asociados
     *
     * @param grupoTecnico
     * @return Lista de Tecnicos asignable
     *
     */
    @Override
    public List<TecnicoAsignableVO> obtenerTecnicoPorGrupoArea(Integer grupoTecnico) {
        List<TecnicoAsignableVO> tecnicoElegibleVOs = null;
        try {
            List<PqrDatosadicionalesUsuarios> datosadicionalesUsuarioses = pqrDatosadicionalesUsuariosDao.findByUserRolGrupoTecnico(Integer.valueOf(grupoTecnico));
            if (datosadicionalesUsuarioses != null && !datosadicionalesUsuarioses.isEmpty()) {
                tecnicoElegibleVOs = new ArrayList<TecnicoAsignableVO>();
                for (PqrDatosadicionalesUsuarios pdu : datosadicionalesUsuarioses) {
                    TecnicoAsignableVO tavo = new TecnicoAsignableVO();
                    tavo.setCelularDetausu(pdu.getCelularDetausu());
                    tavo.setCodigoDetausu(pdu.getCodigoDetausu());
                    tavo.setDireccionDetausu(pdu.getDireccionDetausu());
                    tavo.setEmailDetausu(pdu.getEmailDetausu());
                    tavo.setEstadoDetausu(pdu.getEstadoDetausu());
                    tavo.setIncapacidadDetausu(pdu.getIncapacidadDetausu());
                    tavo.setNumeroProcesos(pqrSolicitudesTecnicoDAO.contarProcesosByUsuario(pdu.getCodigoDetausu()));
                    tavo.setRolDetausu(pdu.getRolDetausu().getIdRol());
                    tavo.setTelefonoDetausu(pdu.getTelefonoDetausu());
                    UsuariosVO usuariosVO = new UsuariosVO();
                    usuariosVO.setCedula(pdu.getUsuarios().getCedula());
                    usuariosVO.setClave(pdu.getUsuarios().getClave());
                    usuariosVO.setCodigo(pdu.getUsuarios().getCodigo());
                    usuariosVO.setEstado(pdu.getUsuarios().getEstado() != null ? pdu.getUsuarios().getEstado() : ' ');
                    usuariosVO.setFechaVence(pdu.getUsuarios().getFechaVence());
                    usuariosVO.setHabilitado(pdu.getUsuarios().getEstado() != null ? pdu.getUsuarios().getEstado() : ' ');
                    usuariosVO.setNombre(pdu.getUsuarios().getNombre());
                    tavo.setUsuarios(usuariosVO);
                    tavo.setVacacionesDetausu(pdu.getVacacionesDetausu());
                    tecnicoElegibleVOs.add(tavo);
                }
                Collections.sort(tecnicoElegibleVOs, new Comparator() {
                    @Override
                    public int compare(Object o1, Object o2) {
                        TecnicoAsignableVO ta1 = (TecnicoAsignableVO) o1;
                        TecnicoAsignableVO ta2 = (TecnicoAsignableVO) o2;
                        return ta1.getNumeroProcesos().compareTo(ta2.getNumeroProcesos());
                    }
                });
            }
        } catch (Exception e) {
            log.error("Error al obtener tecnicos elegibles para Area", e);
        } finally {
            return tecnicoElegibleVOs;
        }
    }

    /**
     * Método que se encarga de calcular la fecha de vencimiento para el grupo
     * que coincida con el código recibido como parámetro. 14-05-2013 : 21:37
     *
     * @param codigoGrupo
     * @return
     */
    @Override
    public Date calcularFechaVencimientoPorCodigoGrupo(Calendar fechaInicioRequerimiento, String codigoGrupo) {
        Date tiempoRespuesta = null;
        try {
            List<PqrTiemposPqr> tiemposGrupos = pqrTiemposDAO.findAll();
            if (null != tiemposGrupos && !tiemposGrupos.isEmpty()) {
                int diasACalcular = 15;
                for (PqrTiemposPqr pqrTiemposPqr : tiemposGrupos) {
                    if (pqrTiemposPqr.getIdGrupo().getIdGrupo().equals(codigoGrupo)) {
                        diasACalcular = pqrTiemposPqr.getDuracionDias();
                        break;
                    }
                }
                tiempoRespuesta = this.calcularFechaVencimientoReq(fechaInicioRequerimiento, diasACalcular);
            }

        } catch (Exception e) {
            log.error("Error al calcular la fecha de vencimiento a partir del código de grupo", e);
        } finally {
            return tiempoRespuesta;
        }

    }

    /**
     * metodo que obtiene todas las alertas reportadas en la tabla PQR_ALERTAS
     *
     * @return
     */
    @Override
    public List<AlertasVO> obtenerTodasLasAlertas() {

        List<AlertasVO> listaAlertasVO = new ArrayList<AlertasVO>();
        List<PqrAlertaPqr> listaAlertasEntity = pqrAlertaDAO.findAll();
        if (listaAlertasEntity != null && !listaAlertasEntity.isEmpty()) {
            for (PqrAlertaPqr pqrAlertaPqr : listaAlertasEntity) {
                AlertasVO alerta = new AlertasVO();
                alerta.setIdProceso(pqrAlertaPqr.getIdproceso());
                alerta.setDiasFaltantes(pqrAlertaPqr.getDiasFaltantes());
                alerta.setNivel(pqrAlertaPqr.getNivelAlerta().getNombreAlerta());
                listaAlertasVO.add(alerta);
            }
            return listaAlertasVO;
        } else {
            return null;
        }
    }

    /**
     * obtiene las alertas de acuerdo al nivel.
     *
     * @param nivelAlerta
     * @return
     */
    @Override
    public List<AlertasVO> obtenerAlertasPorNivel(String nivelAlerta) {
        List<AlertasVO> listaAlertasVO = new ArrayList<AlertasVO>();
        List<PqrAlertaPqr> listaAlertasEntity = pqrAlertaDAO.obtenerAlertasPorNivel(nivelAlerta);
        if (listaAlertasEntity != null && !listaAlertasEntity.isEmpty()) {
            for (PqrAlertaPqr pqrAlertaPqr : listaAlertasEntity) {
                AlertasVO alerta = new AlertasVO();
                alerta.setIdProceso(pqrAlertaPqr.getIdproceso());
                alerta.setDiasFaltantes(pqrAlertaPqr.getDiasFaltantes());
                alerta.setNivel(pqrAlertaPqr.getNivelAlerta().getNombreAlerta());
                listaAlertasVO.add(alerta);
            }
            return listaAlertasVO;
        } else {
            return null;
        }
    }

    @Override
    public List<AlertasVO> obtenerAlertasPorNivelyUsuario(String nivelAlerta, String codUsuario) {
        List<AlertasVO> listaAlertasVO = null;
        try {
            List<PqrAlertaPqr> listaAlertasEntity = pqrAlertaDAO.obtenerListaAlertasPorNivelyUsuario(nivelAlerta, codUsuario);
            if (listaAlertasEntity != null && !listaAlertasEntity.isEmpty()) {
                listaAlertasVO = new ArrayList<AlertasVO>();
                for (PqrAlertaPqr pqrAlertaPqr : listaAlertasEntity) {
                    AlertasVO alerta = new AlertasVO();
                    alerta.setIdProceso(pqrAlertaPqr.getIdproceso());
                    alerta.setDiasFaltantes(pqrAlertaPqr.getDiasFaltantes());
                    alerta.setNivel(pqrAlertaPqr.getNivelAlerta().getNombreAlerta());
                    alerta.setFecha(pqrAlertaPqr.getPqrPqr().getFechaFinalizacion());
                    //Se obtiene la última versión de la pqr
                    List<PqrVersionPqr> versionesPQR = pqrAlertaPqr.getPqrPqr().getPqrVersionPqrList();
                    for (PqrVersionPqr pqrVersionPqr : versionesPQR) {
                        if (pqrVersionPqr.getEstado() == 'A') {
                            //La versión activa es la última registrada
                            if (pqrVersionPqr.getObservacionesVerpqr().length() > 140) {
                                alerta.setDescripcion(pqrVersionPqr.getObservacionesVerpqr().substring(0, 70) + "...");
                            } else {
                                alerta.setDescripcion(pqrVersionPqr.getObservacionesVerpqr());
                            }
                        }
                    }

                    listaAlertasVO.add(alerta);
                }
            }
        } catch (Exception e) {
            log.error("Se produjo un error al intentar obtener las alertas por nivel y usuario");
        } finally {
            return listaAlertasVO;
        }
    }

    /**
     * Se encarga de actualizar el estado de los procesos para la generación de
     * alertas.
     *
     * @return Lista de Proceso y días faltantes para su terminación.
     */
    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public List<CalcularAlertasVO> actualizarAlertas() {
        List<CalcularAlertasVO> alertasVOs = null;
        try {
            List<PqrCalcularAlertas> alertases = calcularAlertasDAO.pqrCalcularAlertas();
            if (alertases != null && !alertases.isEmpty()) {
                alertasVOs = new ArrayList<CalcularAlertasVO>();
                for (PqrCalcularAlertas pca : alertases) {
                    CalcularAlertasVO cavo = new CalcularAlertasVO();
                    cavo.setDiasFaltantes(pca.getDiasFaltantes());
                    cavo.setProceso(pca.getProceso());
                    cavo.setRespuesta(pca.getRespuesta());
                    alertasVOs.add(cavo);
                }
            }
        } catch (Exception e) {
            log.error("Erro al generar alertas", e);
        } finally {
            return alertasVOs;
        }
    }

    /**
     * Guarda la version einactiva la version o acción anterior
     *
     * @param versionPqrVO: contiebne la información de la cción o versión
     * asociada.
     * @return EstadoOperación VO, si es correcto retorna el numero de versión
     * para en mensaje .getMensaje()
     */
    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public EstadoOperacionVO guardarVersionPQR(VersionPqrVO versionPqrVO) {
        EstadoOperacionVO respuesta = null;
        try {
            if (versionPqrVO != null) {
                PqrVersionPqr pqrVersionPqr = new PqrVersionPqr();
                PqrVersionPqrPK pqrVersionPqrPK = new PqrVersionPqrPK();
                pqrVersionPqrPK.setIdVersionPqr(pqrVersionPqrDAO.contarVersiones(versionPqrVO.getIdproceso()) + 1);
                pqrVersionPqrPK.setIdproceso(versionPqrVO.getIdproceso());
                pqrVersionPqr.setPqrVersionPqrPK(pqrVersionPqrPK);
                pqrVersionPqr.setEstado('A');
                pqrVersionPqr.setFechaFinalVerpqr(versionPqrVO.getFechaFinalVerpqr());
                pqrVersionPqr.setFechaRegistroVerpqr(versionPqrVO.getFechaRegistroVerpqr());
                pqrVersionPqr.setIdPasos(null);
                pqrVersionPqr.setObservacionesVerpqr(versionPqrVO.getObservacionesVerpqr());
                pqrVersionPqr.setPqrComunicainList(null);
                pqrVersionPqr.setPqrComunicaoutList(null);
                pqrVersionPqr.setPqrPasosList(null);
                PqrPqr pqr = pqrPqrDAO.find(versionPqrVO.getIdproceso());
                pqrVersionPqr.setPqrPqr(pqr);
                pqrVersionPqr.setPqrVersionpqrEstadoList(null);
                pqrVersionPqr.setTipoSoporteVerpqr(0);
                pqrVersionPqr.setRequierePruebasVerpqr(versionPqrVO.getRequierePruebas() != null && versionPqrVO.getRequierePruebas() ? "S" : "N");
                pqrVersionPqrDAO.create(pqrVersionPqr);
                //corre el procedimiento para calcular las alertas
                List<CalcularAlertasVO> alertasVOs = null;
                this.actualizarAlertas();
                //Inactivar accion o versión anterior
                PqrVersionPqrPK pqrPK = new PqrVersionPqrPK();
                pqrPK.setIdVersionPqr(pqrVersionPqrPK.getIdVersionPqr() - 1);
                pqrPK.setIdproceso(versionPqrVO.getIdproceso());
                PqrVersionPqr inactivarVersion = pqrVersionPqrDAO.find(pqrPK);
                if (inactivarVersion != null) {
                    inactivarVersion.setEstado('I');
                    pqrVersionPqrDAO.edit(inactivarVersion);
                }
                //Registrar los pasos
                try {
                    PqrPasos pqrPasos = new PqrPasos();
                    pqrPasos.setIdPasos(pqrPasosDAO.count() + 1);
                    pqrPasos.setIdTipo(pqrTipoDAO.find(1));
                    pqrPasos.setIdEstado("A");
                    pqrPasos.setPqrVersionPqr(pqrVersionPqr);
                    PqrPasos pasoAnterior = pqrPasosDAO.obtenerUltimoPaso(versionPqrVO.getIdproceso());
                    PqrSecuenciaPasos pasos = pqrSecuenciaPasosDAO.find(obtenerPaso(pqr.getIdGrupo().getIdGrupo(), pasoAnterior.getActualPasos().getIdPaso(), true, versionPqrVO.getRequierePruebas()));
                    pqrPasos.setActualPasos(pasos);
                    if (pasos.getPasoSiguiente() != null) {
                        pqrPasos.setSiguientePasos(pasos.getPasoSiguiente().getIdPaso() != null ? pasos.getPasoSiguiente().getIdPaso() : -1);
                    } else {
                        pqrPasos.setSiguientePasos(-1);
                    }
                    pqrPasosDAO.create(pqrPasos);
                    //inactiva el paso anterior
                    pasoAnterior.setIdEstado("I");
                    pqrPasosDAO.edit(pasoAnterior);
                } catch (Exception e) {
                    log.error("Error al crear pasos para pqr", e);
                }
                //Obtener respuesta
                respuesta = new EstadoOperacionVO();
                respuesta.setCodigoResultado(1);
                respuesta.setMensaje(String.valueOf(pqrVersionPqrPK.getIdVersionPqr()));
                respuesta.setMotivo("");
            } else {
                respuesta = new EstadoOperacionVO();
                respuesta.setCodigoResultado(0);
                respuesta.setMensaje("Error al guardar version");
                respuesta.setMotivo("Información de entrada vacia");
            }
        } catch (Exception e) {
            log.error("Error al guardar version PQR: ", e);
            respuesta = new EstadoOperacionVO();
            respuesta.setCodigoResultado(0);
            respuesta.setMensaje("Error al guardar version");
            respuesta.setMotivo(e.toString());
        } finally {
            return respuesta;
        }
    }

    /**
     * Metodo para enviar correo electronico
     *
     * @param emailVO
     * @param tipoCorreo
     * @return
     */
    @Override
    public Boolean enviarCorreoElectronico(EmailVO emailVO, String tipoCorreo) {
        if (EmailVO.TIPO_CORREO_SIN_ADJUNTO.equals(tipoCorreo)) {
            return EnviarEmail.enviarConSubject(emailVO.getFrom(), emailVO.getTo(), emailVO.getSubject(), emailVO.getMensaje());
        }

        if (EmailVO.TIPO_CORREO_ADJUNTO.equals(tipoCorreo)) {
            return EnviarEmail.enviarConSubject(emailVO.getFrom(), emailVO.getTo(), emailVO.getSubject(), emailVO.getMensaje(), emailVO.getAdjunto(), emailVO.getNombreAdjunto());
        }

        return false;
    }

    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public Boolean guardarDocumentosPQR(DocumentoPQRVO documento) {
        PqrDocumentos documentos = new PqrDocumentos();
        documentos.setIdDocumento(pqrDocumentosDAO.contarDocumentos() + 1);
        documentos.setArchivo(documento.getArchivo());
        documentos.setNombreDoc(documento.getNombreDocumento());
        pqrDocumentosDAO.create(documentos);
        return true;
    }

    @Override
    public List<EstadoSolicitudVO> obtenerEstadosSolicitud() {
        List<EstadoSolicitudVO> estadosVo = new ArrayList<EstadoSolicitudVO>();
        List<PqrEstado> estadosBean = null;
        EstadoSolicitudVO estadoVo = null;
        try {
            estadosBean = estadoSolicitudDAO.findAll();
            if (estadosBean != null) {
                for (PqrEstado pqrEstado : estadosBean) {
                    estadoVo = new EstadoSolicitudVO();
                    estadoVo.setId(pqrEstado.getIdEstado());
                    estadoVo.setDescripcion(pqrEstado.getDescripcionEstado());
                    estadosVo.add(estadoVo);
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        } finally {
            return estadosVo;
        }
    }

    /**
     * Permite Cambiar la contraseña
     *
     * @param usuariosVO: Objeto con la información que proviene desde la
     * pantalla de cambiar contraseña
     * @return Objeto que indica si la operación fue exitosa o no,1: existosa;
     * 0: no exitosa. Con su respectivo mensaje asociado.
     */
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    @Override
    public EstadoOperacionVO cambiarClaveUsuario(UsuariosVO usuariosVO) {
        EstadoOperacionVO operacionVO = null;
        try {
            if (usuariosVO != null) {
                Usuarios usuarios = usuariosDAO.obtenerUsuarioPorCodigo(usuariosVO.getCodigo());
                if (usuarios != null) {

                    if (ValidacionContrasena.dosDesEncripta(usuariosVO.getClaveAnterior(), usuariosVO.getCodigo(), usuarios.getClave())) {
                        String rclave = ValidacionContrasena.dosEncripta(usuariosVO.getClave(), usuariosVO.getCodigo());
                        usuarios.setClave(rclave);
                        usuariosDAO.edit(usuarios);
                        operacionVO = new EstadoOperacionVO();
                        operacionVO.setCodigoResultado(1);
                        operacionVO.setMensaje("Contraseña Cambiada con exito");
                        operacionVO.setMotivo("");
                    } else {
                        operacionVO = new EstadoOperacionVO();
                        operacionVO.setCodigoResultado(0);
                        operacionVO.setMensaje("Usuario o Contraseña anterior no corresponde");
                        operacionVO.setMotivo("Contraseña anterior errada");
                    }
                } else {
                    operacionVO = new EstadoOperacionVO();
                    operacionVO.setCodigoResultado(0);
                    operacionVO.setMensaje("Usuario no encontrado");
                    operacionVO.setMotivo("Usuario no existe");
                }
            } else {
                //Si el valor es nulo 
                operacionVO = new EstadoOperacionVO();
                operacionVO.setCodigoResultado(0);
                operacionVO.setMensaje("PArametro de entrada vacio");
                operacionVO.setMotivo("Objeto vacio");
            }
        } catch (Exception e) {
            log.error("Error al cambiar contraseña:", e);
            operacionVO = new EstadoOperacionVO();
            operacionVO.setCodigoResultado(0);
            operacionVO.setMensaje("Error al cambiar contraseña");
            operacionVO.setMotivo(e.toString());
        } finally {
            return operacionVO;
        }
    }

    /**
     * Método que actualiza en base de datos uno o varios datos del usuario que
     * recibe como parámetro
     *
     * @param usuarioAModificar
     * @return
     */
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    @Override
    public EstadoOperacionVO cambiarDatosUsuario(UsuarioVO usuarioModificadoVO) {
        EstadoOperacionVO operacionVO = null;
        try {
            if (usuarioModificadoVO != null) {
                //Se obtiene el usuario a modificar de la base de datos para no
                //pereder datos que en el VO lleguen nulos
                Usuarios usuarioAModificarBD = usuariosDAO.obtenerUsuarioPorCodigo(usuarioModificadoVO.getCodigoUsuario());
                mapearUsuarioModificadoAEntidadUsuario(usuarioModificadoVO, usuarioAModificarBD);

                //Aquí hay que hacer lo mismo que atracito pero con los datos adicionales
                PqrDatosadicionalesUsuarios datosadicionalesUsuarios = pqrDatosadicionalesUsuariosDao.find(usuarioAModificarBD.getCodigo());
                mapearUsuarioModificadoADatosAdicionalesBD(usuarioModificadoVO, datosadicionalesUsuarios);

                //Se actualizan los datos del usuario y detalle del mismo
                usuariosDAO.edit(usuarioAModificarBD);
                datosadicionalesUsuarios.setUsuarios(usuarioAModificarBD);
                pqrDatosadicionalesUsuariosDao.edit(datosadicionalesUsuarios);

                operacionVO = new EstadoOperacionVO();
                operacionVO.setCodigoResultado(1);
                operacionVO.setMensaje("Usuario modificado");
                operacionVO.setMotivo("");
            } else {
                //Si el valor es nulo 
                operacionVO = new EstadoOperacionVO();
                operacionVO.setCodigoResultado(0);
                operacionVO.setMensaje("Parámetro de entrada vacío");
                operacionVO.setMotivo("Objeto vacío");
            }
        } catch (Exception e) {
            log.error("Error al actualizar los datos del usuario", e);
            operacionVO = new EstadoOperacionVO();
            operacionVO.setCodigoResultado(0);
            operacionVO.setMensaje("Error al actualizar los datos del usuario");
            operacionVO.setMotivo(e.toString());
        } finally {
            return operacionVO;
        }
    }

    /**
     * Método que mapea los datos del primer parámetro al objeto del segundo
     * parámetro. Este método se usa en la edición de usuario para alterar sólo
     * aquellos campos que se modificaron en el formulario.
     *
     * @param usuarioModificado
     * @param usuarioAModificarBD
     */
    private void mapearUsuarioModificadoAEntidadUsuario(UsuarioVO usuarioModificadoVO, Usuarios usuarioAModificarBD) {
        //Sólo se mapearán los datos que vengan informados en el VO (o sea los modificados)
        if (stringValido(usuarioModificadoVO.getCedula())) {
            usuarioAModificarBD.setCedula(usuarioModificadoVO.getCedula());
        }
        if (stringValido(usuarioModificadoVO.getNombres())) {
            usuarioAModificarBD.setNombre(usuarioModificadoVO.getNombres());
        }
        if (stringValido(usuarioModificadoVO.getNombreUsuario())) {
            usuarioAModificarBD.setUserCreo(usuarioModificadoVO.getNombreUsuario());
        }
        if (stringValido(usuarioModificadoVO.getContrasenaUsuario())) {
            usuarioAModificarBD.setClave(ValidacionContrasena.dosEncripta(usuarioModificadoVO.getContrasenaUsuario(), usuarioModificadoVO.getCodigoUsuario()));
        }


    }

    /**
     * Método que mapea los datos del primer parámetro al objeto del segundo
     * parámetro. Este método se usa en la edición de usuario para alterar sólo
     * aquellos campos que se modificaron en el formulario.
     *
     * @param usuarioModificadoVO
     * @param datosadicionalesUsuarios
     */
    private void mapearUsuarioModificadoADatosAdicionalesBD(UsuarioVO usuarioModificadoVO, PqrDatosadicionalesUsuarios datosadicionalesUsuarios) {
        if (stringValido(usuarioModificadoVO.getDireccion())) {
            datosadicionalesUsuarios.setDireccionDetausu(usuarioModificadoVO.getDireccion());
        }
        if (stringValido(usuarioModificadoVO.getTelefono())) {
            datosadicionalesUsuarios.setTelefonoDetausu(usuarioModificadoVO.getTelefono());
        }
        if (stringValido(usuarioModificadoVO.getCelular())) {
            datosadicionalesUsuarios.setCelularDetausu(usuarioModificadoVO.getCelular());
        }
        if (stringValido(usuarioModificadoVO.getEmail())) {
            datosadicionalesUsuarios.setEmailDetausu(usuarioModificadoVO.getEmail());
        }

        datosadicionalesUsuarios.setVacacionesDetausu((short) (usuarioModificadoVO.isVacaciones() == true ? 1 : 0));
        datosadicionalesUsuarios.setEstadoDetausu((short) (usuarioModificadoVO.isActivo() == true ? 1 : 0));
        datosadicionalesUsuarios.setIncapacidadDetausu((short) (usuarioModificadoVO.isIncapacitado() == true ? 1 : 0));

        //Si el rol del VO no es mayor que 0 entonces no se hizo cambio en el
        //formulario
        if (usuarioModificadoVO.getRol() > 0) {
            PqrRoles pqrRoles = pqrRolesDAO.find(usuarioModificadoVO.getRol());
            if (pqrRoles != null) {
                datosadicionalesUsuarios.setRolDetausu(pqrRoles);
            } else {
                datosadicionalesUsuarios.setRolDetausu(null);
            }
        }

        //Si el grupo técnico del VO no es mayor que 0 entonces no se hizo
        //cambio en el formulario
        if (usuarioModificadoVO.getGrupoTecnicos() > 0) {
            PqrGruposTecnicos pqrGrupotecnico = null;
            pqrGrupotecnico = pqrGruposTecnicosDAO.find((usuarioModificadoVO.getGrupoTecnicos()));
            datosadicionalesUsuarios.setGrupoTecnico(pqrGrupotecnico);
        }

        if (!usuarioModificadoVO.getCanal().equals("")) {
            PqrCanalAtencion canalAtencion = pqrCanalAtencionDAO.find(Integer.parseInt(usuarioModificadoVO.getCanal()));
            if (canalAtencion != null) {
                datosadicionalesUsuarios.setCanalAtencion(canalAtencion);
            }
        }

    }

    /**
     * Método que verifica si la cadena recibida como parámetro es diferente de
     * nulo y vacío
     *
     * @param cadenaAValidar
     * @return
     */
    private boolean stringValido(String cadenaAValidar) {
        if (cadenaAValidar != null
                && !"".equals(cadenaAValidar.trim())
                && !"".equals(cadenaAValidar.replaceAll("\\s", ""))) {
            return true;
        }
        return false;
    }

    /**
     * Obtiene el listo de usuarios independiente del estado que tenga.
     *
     * @return Listado de UsuariosVO
     */
    @Override
    public List<UsuariosVO> obtenerListaUsuarios() {
        List<UsuariosVO> usuariosVOs = null;
        try {
            List<PqrDatosadicionalesUsuarios> datosadicionalesUsuarioses = pqrDatosadicionalesUsuariosDao.findAll();
            if (datosadicionalesUsuarioses != null && !datosadicionalesUsuarioses.isEmpty()) {
                usuariosVOs = new ArrayList<UsuariosVO>();
                for (PqrDatosadicionalesUsuarios pdu : datosadicionalesUsuarioses) {
                    UsuariosVO uvo = new UsuariosVO();
                    uvo.setCedula(pdu.getUsuarios().getCedula());
                    uvo.setClave(pdu.getUsuarios().getClave());
                    uvo.setCodigo(pdu.getCodigoDetausu());
                    uvo.setEstado(pdu.getEstadoDetausu().intValue() == 0 ? 'I' : 'A');
                    uvo.setFechaVence(pdu.getUsuarios().getFechaVence());
                    uvo.setHabilitado(pdu.getUsuarios().getHabilitado());
                    uvo.setNombre(pdu.getUsuarios().getNombre());
                    usuariosVOs.add(uvo);
                }
            }
        } catch (Exception e) {
            log.error("Error al ontener lista de usuarios", e);
        } finally {
            return usuariosVOs;
        }
    }

    /**
     * Obtiene los usuarios almacenados en base de datos con detalles de rol y
     * grupo técnico entre otros.
     *
     * @return Listado de UsuariosVO
     */
    @Override
    public List<UsuarioVO> obtenerListaUsuariosDetallada() {
        List<UsuarioVO> listaUsuariosRespuesta = null;
        try {
            List<PqrDatosadicionalesUsuarios> usuariosObtenidos = pqrDatosadicionalesUsuariosDao.findAll();
            if (usuariosObtenidos != null && !usuariosObtenidos.isEmpty()) {
                listaUsuariosRespuesta = new ArrayList<UsuarioVO>();
                for (PqrDatosadicionalesUsuarios usuarioEnBD : usuariosObtenidos) {
                    UsuarioVO usuarioRespuesta = new UsuarioVO();

                    //Se mapean los datos del usuario
                    if (null != usuarioEnBD.getUsuarios()) {
                        usuarioRespuesta.setCedula(usuarioEnBD.getUsuarios().getCedula());
                        usuarioRespuesta.setContrasenaUsuario(usuarioEnBD.getUsuarios().getClave());//¿Sería mejor no devolverlo?
                        usuarioRespuesta.setApellidos(usuarioEnBD.getUsuarios().getNombre());
                        usuarioRespuesta.setNombres(usuarioEnBD.getUsuarios().getNombre());
                        usuarioRespuesta.setNombreUsuario(usuarioEnBD.getUsuarios().getUserCreo());
                    }

                    //Se mapean los datos del detalle usuario
                    usuarioRespuesta.setCodigoUsuario(usuarioEnBD.getCodigoDetausu());
                    usuarioRespuesta.setDireccion(usuarioEnBD.getDireccionDetausu());
                    usuarioRespuesta.setTelefono(usuarioEnBD.getTelefonoDetausu());
                    usuarioRespuesta.setCelular(usuarioEnBD.getCelularDetausu());
                    usuarioRespuesta.setEmail(usuarioEnBD.getEmailDetausu());
                    if (null != usuarioEnBD.getRolDetausu()) {
                        usuarioRespuesta.setRol(usuarioEnBD.getRolDetausu().getIdRol());
                        usuarioRespuesta.setNombreRol(usuarioEnBD.getRolDetausu().getNombreRol());
                    }
                    usuarioRespuesta.setVacaciones((null != usuarioEnBD.getVacacionesDetausu() && usuarioEnBD.getVacacionesDetausu() == 1) ? true : false);
                    usuarioRespuesta.setNombreVacaciones((null != usuarioEnBD.getVacacionesDetausu() && usuarioEnBD.getVacacionesDetausu() == 1) ? "SÍ" : "NO");
                    usuarioRespuesta.setIncapacitado((null != usuarioEnBD.getIncapacidadDetausu() && usuarioEnBD.getIncapacidadDetausu() == 1) ? true : false);
                    usuarioRespuesta.setNombreIncapacitado((null != usuarioEnBD.getIncapacidadDetausu() && usuarioEnBD.getIncapacidadDetausu() == 1) ? "SÍ" : "NO");
                    usuarioRespuesta.setActivo((null != usuarioEnBD.getEstadoDetausu() && usuarioEnBD.getEstadoDetausu() == 1) ? true : false);
                    usuarioRespuesta.setNombreActivo((null != usuarioEnBD.getEstadoDetausu() && usuarioEnBD.getEstadoDetausu() == 1) ? "1" : "2");
                    if (null != usuarioEnBD.getGrupoTecnico()) {
                        usuarioRespuesta.setGrupoTecnicos(usuarioEnBD.getGrupoTecnico().getIdGrupoTecnico());
                        usuarioRespuesta.setNombreGrupoTecnico(usuarioEnBD.getGrupoTecnico().getNombreGrupoTecnico());
                    }
                    if (null != usuarioEnBD.getCanalAtencion()) {
                        usuarioRespuesta.setCanal("" + usuarioEnBD.getCanalAtencion().getIdCanalAtencion());
                        usuarioRespuesta.setNombreCanal(usuarioEnBD.getCanalAtencion().getNombreCanal());
                    }

                    listaUsuariosRespuesta.add(usuarioRespuesta);
                }
            }
        } catch (Exception e) {
            log.error("Error al ontener lista de usuarios", e);
        } finally {
            return listaUsuariosRespuesta;
        }
    }

    /**
     * Asigna el usuario en atenciones, quejas y daño a terceros, ya que es el
     * mismo funcionario que atiende en la ventanilla
     *
     * @param versionPqrVO: contien la información de version para asignar.
     * @return Objeto estado operación con 1: si es exitoso el registro y 0: si
     * no es correcto
     */
    @Override
    public DatosAdicionalesUsuariosVO asignarUsuarioAtencion(String idProceso, String usuario) {
        DatosAdicionalesUsuariosVO adicionalesUsuariosVO = null;
        try {
            PqrPqr pqr = pqrPqrDAO.find(idProceso);
            if (pqr != null) {
                PqrDatosadicionalesUsuarios pdu = pqrDatosadicionalesUsuariosDao.find(usuario);
                PqrSolicitudesTecnico pqrSolicitudesTecnicoSave = new PqrSolicitudesTecnico();
                pqrSolicitudesTecnicoSave.setFechaFinal(pqr.getFechaFinalizacion());
                pqrSolicitudesTecnicoSave.setDetalle("ASIGNACION INICIAL");
                pqrSolicitudesTecnicoSave.setFechaInicio(pqr.getFechaSolicitudPqr());
                pqrSolicitudesTecnicoSave.setIdVersionPqr(pqr.getPqrVersionPqrList().get(0));
                pqrSolicitudesTecnicoSave.setPqrDatosadicionalesUsuariosList(null);
                pqrSolicitudesTecnicoSave.setPqrDocumentoList(null);
                pqrSolicitudesTecnicoSave.setTecnicoUsuario(usuario);
                pqrSolicitudesTecnicoSave.setIdSolicitudTecnico(pqrSolicitudesTecnicoDAO.count() + 1);
                pqrSolicitudesTecnicoDAO.create(pqrSolicitudesTecnicoSave);
                adicionalesUsuariosVO = new DatosAdicionalesUsuariosVO();
                adicionalesUsuariosVO.setCelularDetausu(pdu.getCelularDetausu());
                adicionalesUsuariosVO.setCodigoDetausu(pdu.getCodigoDetausu());
                adicionalesUsuariosVO.setDireccionDetausu(pdu.getDireccionDetausu());
                adicionalesUsuariosVO.setEmailDetausu(pdu.getEmailDetausu());
                adicionalesUsuariosVO.setEstadoDetausu(pdu.getEstadoDetausu().intValue() == 0 ? "INACTIVO" : "ACTIVO");
                adicionalesUsuariosVO.setIncapacidadDetausu(pdu.getIncapacidadDetausu().intValue() == 0 ? 'N' : 'S');
                adicionalesUsuariosVO.setRolDetausu(pdu.getRolDetausu().getIdRol());
                if (pdu.getPqrRolesList() != null && !pdu.getPqrRolesList().isEmpty()) {
                    List<RolesVO> rolesVOs = new ArrayList<RolesVO>();
                    for (PqrRoles pr : pdu.getPqrRolesList()) {
                        RolesVO r = new RolesVO();
                        r.setDescripcionRol(pr.getDescripcionRol());
                        r.setIdRol(pr.getIdRol());
                        r.setMenusList(null);
                        r.setNombreRol(pr.getNombreRol());
                        rolesVOs.add(r);
                    }
                    adicionalesUsuariosVO.setRolesVOList(rolesVOs);
                } else {
                    adicionalesUsuariosVO.setRolesVOList(null);
                }
                adicionalesUsuariosVO.setSolicitudesTecnicoVOList(null);
                adicionalesUsuariosVO.setTelefonoDetausu(pdu.getTelefonoDetausu());
                UsuariosVO usuarioVO = new UsuariosVO();
                usuarioVO.setClave(pdu.getUsuarios().getClave());
                usuarioVO.setCedula(pdu.getUsuarios().getCedula());
                usuarioVO.setCodigo(pdu.getUsuarios().getCodigo());
                usuarioVO.setHabilitado(pdu.getUsuarios().getHabilitado());
                usuarioVO.setNombre(pdu.getUsuarios().getNombre());
                adicionalesUsuariosVO.setUsuarios(usuarioVO);
                adicionalesUsuariosVO.setVacacionesDetausu(pdu.getVacacionesDetausu().intValue() == 0 ? 'N' : 'S');
                CanalAtencionVO canalAtencionVO = new CanalAtencionVO();
                canalAtencionVO.setCodigoCanal(pdu.getCanalAtencion().getIdCanalAtencion());
                canalAtencionVO.setNombreCanal(pdu.getCanalAtencion().getNombreCanal());
                canalAtencionVO.setTipoSolicitud(pdu.getCanalAtencion().getTipoSolicitud());
                adicionalesUsuariosVO.setCanalAtencionVO(canalAtencionVO);
                EstadoOperacionVO operacionVO = new EstadoOperacionVO();
                operacionVO.setCodigoResultado(1);
                operacionVO.setMensaje("Operacion realizada con éxito");
                operacionVO.setMotivo("");
                adicionalesUsuariosVO.setEstadoOperacionVO(operacionVO);
            } else {
                //objeto de respuesta
                EstadoOperacionVO eovo = new EstadoOperacionVO();
                eovo.setCodigoResultado(0);
                eovo.setMensaje("No es posible asignar técnico");
                eovo.setMotivo("Ya tiene técnico asignado");
                adicionalesUsuariosVO = new DatosAdicionalesUsuariosVO();
                adicionalesUsuariosVO.setEstadoOperacionVO(eovo);
            }
        } catch (Exception e) {
            log.error("Error al asignar usuario Atención:", e);
            EstadoOperacionVO eovo = new EstadoOperacionVO();
            eovo.setCodigoResultado(0);
            eovo.setMensaje("Error al asignar usuario Atención");
            eovo.setMotivo(e.toString());
            adicionalesUsuariosVO = new DatosAdicionalesUsuariosVO();
            adicionalesUsuariosVO.setEstadoOperacionVO(eovo);
        } finally {
            return adicionalesUsuariosVO;
        }
    }

    /**
     * Encargado de entragr el rol de usuario para cargue d elas pantallas
     *
     * @param usuario: nombre de usuario o codigo de usuario
     * @return: Rol de usuario si retorna -1 es que no encontro el Rol asociado.
     */
    @Override
    public Integer obtenerRolUsuario(String usuario) {
        Integer rol = -1;
        try {
            rol = pqrDatosadicionalesUsuariosDao.findRolByUser(usuario);
        } catch (Exception e) {
            log.error("Error al obtner rol de usuario", e);
        } finally {
            return rol;
        }
    }

    /**
     * permite obtener el paso a asignar en guardar version, guardar respuesta y
     * guardar pqr Verbal
     *
     * @param grupo: el grupo al que pertence la pqr
     * @param pasoActual:el paso actual de la pqr
     * @param asigna: si hay un usuario asignado a la pqr. es true
     * @return
     */
    private Integer obtenerPaso(String grupo, Integer pasoActual, boolean asigna, Boolean requierePruebas) {
        Integer paso = -1;
        try {
            if (pasoActual != null && asigna) {
                //Asignar a tecnico así sea automatico
                PqrSecuenciaPasos pasos = pqrSecuenciaPasosDAO.findNextStep(grupo, pasoActual);
                if (pasos != null) {
                    if (requierePruebas != null && !requierePruebas) {
                        paso = pasos.getIdPaso();
                    } else {
                        paso = pasos.getPasoOpcional().getIdPaso();
                    }
                }
            } else {
                if ((pasoActual == null || pasoActual == 0) && !asigna) {
                    //Asignar para repsuesta
                    PqrSecuenciaPasos pasos = pqrSecuenciaPasosDAO.findFirstStep(grupo, pasoActual);
                    if (pasos != null) {
                        if (!requierePruebas) {
                            paso = pasos.getIdPaso();
                        } else {
                            paso = pasos.getPasoOpcional().getIdPaso();
                        }
                    }
                } else {
                    //Asignara para cierre
                    PqrSecuenciaPasos pasos = pqrSecuenciaPasosDAO.findLastStep(grupo, pasoActual);
                    if (pasos != null) {
                        if (requierePruebas != null && !requierePruebas) {
                            paso = pasos.getIdPaso();
                        } else {
                            paso = pasos.getPasoOpcional().getIdPaso();
                        }
                    }
                }
            }
        } catch (Exception e) {
            log.error("Error al obtener paso", e);
        } finally {
            return paso;
        }
    }

    /**
     * asigna el tecnico para versiones adicionales ala incial
     *
     * @param versionPqrVO: obketo con la información d ela version
     * @param usuario: código dle usuario
     * @return
     */
    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public DatosAdicionalesUsuariosVO asignarTecnicoPruebas(VersionPqrVO versionPqrVO, String usuario) {
        DatosAdicionalesUsuariosVO adicionalesUsuariosVO = null;
        try {
            PqrPqr pqr = pqrPqrDAO.find(versionPqrVO.getIdproceso());
            if (pqr != null) {
                PqrDatosadicionalesUsuarios pdu = pqrDatosadicionalesUsuariosDao.find(usuario);
                PqrSolicitudesTecnico pqrSolicitudesTecnicoSave = new PqrSolicitudesTecnico();
                pqrSolicitudesTecnicoSave.setFechaFinal(versionPqrVO.getFechaFinalVerpqr());
                pqrSolicitudesTecnicoSave.setDetalle(versionPqrVO.getObservacionesVerpqr());
                pqrSolicitudesTecnicoSave.setFechaInicio(versionPqrVO.getFechaRegistroVerpqr());
                PqrVersionPqrPK pqrVersionPK = new PqrVersionPqrPK(versionPqrVO.getIdVersionPqr(), versionPqrVO.getIdproceso());
                PqrVersionPqr idVersion = pqrVersionPqrDAO.find(pqrVersionPK);
                pqrSolicitudesTecnicoSave.setIdVersionPqr(idVersion);
                pqrSolicitudesTecnicoSave.setPqrDatosadicionalesUsuariosList(null);
                pqrSolicitudesTecnicoSave.setPqrDocumentoList(null);
                pqrSolicitudesTecnicoSave.setTecnicoUsuario(usuario);
                pqrSolicitudesTecnicoSave.setIdSolicitudTecnico(pqrSolicitudesTecnicoDAO.count() + 1);
                pqrSolicitudesTecnicoDAO.create(pqrSolicitudesTecnicoSave);
                adicionalesUsuariosVO = new DatosAdicionalesUsuariosVO();
                adicionalesUsuariosVO.setCelularDetausu(pdu.getCelularDetausu());
                adicionalesUsuariosVO.setCodigoDetausu(pdu.getCodigoDetausu());
                adicionalesUsuariosVO.setDireccionDetausu(pdu.getDireccionDetausu());
                adicionalesUsuariosVO.setEmailDetausu(pdu.getEmailDetausu());
                adicionalesUsuariosVO.setEstadoDetausu(pdu.getEstadoDetausu().intValue() == 0 ? "INACTIVO" : "ACTIVO");
                adicionalesUsuariosVO.setIncapacidadDetausu(pdu.getIncapacidadDetausu().intValue() == 0 ? 'N' : 'S');
                adicionalesUsuariosVO.setRolDetausu(pdu.getRolDetausu().getIdRol());
                if (pdu.getPqrRolesList() != null && !pdu.getPqrRolesList().isEmpty()) {
                    List<RolesVO> rolesVOs = new ArrayList<RolesVO>();
                    for (PqrRoles pr : pdu.getPqrRolesList()) {
                        RolesVO r = new RolesVO();
                        r.setDescripcionRol(pr.getDescripcionRol());
                        r.setIdRol(pr.getIdRol());
                        r.setMenusList(null);
                        r.setNombreRol(pr.getNombreRol());
                        rolesVOs.add(r);
                    }
                    adicionalesUsuariosVO.setRolesVOList(rolesVOs);
                } else {
                    adicionalesUsuariosVO.setRolesVOList(null);
                }
                adicionalesUsuariosVO.setSolicitudesTecnicoVOList(null);
                adicionalesUsuariosVO.setTelefonoDetausu(pdu.getTelefonoDetausu());
                UsuariosVO usuarioVO = new UsuariosVO();
                usuarioVO.setClave(pdu.getUsuarios().getClave());
                usuarioVO.setCedula(pdu.getUsuarios().getCedula());
                usuarioVO.setCodigo(pdu.getUsuarios().getCodigo());
                usuarioVO.setHabilitado(pdu.getUsuarios().getHabilitado());
                usuarioVO.setNombre(pdu.getUsuarios().getNombre());
                adicionalesUsuariosVO.setUsuarios(usuarioVO);
                adicionalesUsuariosVO.setVacacionesDetausu(pdu.getVacacionesDetausu().intValue() == 0 ? 'N' : 'S');
                EstadoOperacionVO operacionVO = new EstadoOperacionVO();
                operacionVO.setCodigoResultado(1);
                operacionVO.setMensaje("Operacion realizada con éxito");
                operacionVO.setMotivo("");
                adicionalesUsuariosVO.setEstadoOperacionVO(operacionVO);
            } else {
                //objeto de respuesta
                EstadoOperacionVO eovo = new EstadoOperacionVO();
                eovo.setCodigoResultado(0);
                eovo.setMensaje("No es posible asignar técnico");
                eovo.setMotivo("Ya tiene técnico asignado");
                adicionalesUsuariosVO = new DatosAdicionalesUsuariosVO();
                adicionalesUsuariosVO.setEstadoOperacionVO(eovo);
            }
        } catch (Exception e) {
            log.error("Error al asignar usuario Pruebas:", e);
            EstadoOperacionVO eovo = new EstadoOperacionVO();
            eovo.setCodigoResultado(0);
            eovo.setMensaje("Error al asignar usuario");
            eovo.setMotivo(e.toString());
            adicionalesUsuariosVO = new DatosAdicionalesUsuariosVO();
            adicionalesUsuariosVO.setEstadoOperacionVO(eovo);
        } finally {
            return adicionalesUsuariosVO;
        }
    }

    /**
     * Guarda la ultima version de PQR y la respuesta asociada
     *
     * @param versionPqrVO: información proveniente de la éstaña de respuesta
     * @return Objteo que contiene la información de rrsultado de la operación
     * 1: si es correcta; 0: si no es correcta.
     */
    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public EstadoOperacionVO guardarRespuestaVerbal(VersionPqrVO versionPqrVO) {
        EstadoOperacionVO operacionVO = null;
        try {
            //primeor verifica paso siguiente es final y si del anterior lo puede obtener
            PqrPqr pqr = pqrPqrDAO.find(versionPqrVO.getIdproceso());
            if (pqr != null) {
                PqrVersionPqr pvp = pqrVersionPqrDAO.findLastVersion(versionPqrVO.getIdproceso());
                if (pvp != null) {
                    PqrSecuenciaPasos pasoActual = pqrSecuenciaPasosDAO.findLastStep(pqr.getIdGrupo().getIdGrupo(), pvp.getIdPasos());
                    if (pasoActual != null) {
                        PqrPasos pasoSiguiente = pqrPasosDAO.find(obtenerPaso(pqr.getIdGrupo().getIdGrupo(), pasoActual.getIdPaso(), false, versionPqrVO.getRequierePruebas()));
                        if (pasoSiguiente != null) {
                            // si encuentra el paso y es correcot procesde a guardar la versión que contine la respuesta
                            PqrVersionPqr versionPqrSave = new PqrVersionPqr();
                            PqrVersionPqrPK versionPqrPK = new PqrVersionPqrPK(pqrVersionPqrDAO.contarVersiones(versionPqrVO.getIdproceso()) + 1, versionPqrVO.getIdproceso());
                            versionPqrSave.setPqrVersionPqrPK(versionPqrPK);
                            versionPqrSave.setEstado('A');
                            versionPqrSave.setFechaFinalVerpqr(versionPqrVO.getFechaFinalVerpqr());
                            versionPqrSave.setFechaRegistroVerpqr(versionPqrVO.getFechaRegistroVerpqr());
                            versionPqrSave.setIdPasos(pasoSiguiente.getIdPasos());
                            versionPqrSave.setObservacionesVerpqr(versionPqrVO.getObservacionesVerpqr());
                            versionPqrSave.setPqrComunicainList(null);
                            versionPqrSave.setPqrComunicaoutList(null);
                            versionPqrSave.setPqrPqr(pqr);
                            versionPqrSave.setPqrVersionpqrEstadoList(null);
                            versionPqrSave.setTipoSoporteVerpqr(0);
                            pqrVersionPqrDAO.create(versionPqrSave);
                            PqrVersionPqrPK pqrPK = new PqrVersionPqrPK();
                            pqrPK.setIdVersionPqr(versionPqrPK.getIdVersionPqr() - 1);
                            pqrPK.setIdproceso(versionPqrVO.getIdproceso());
                            PqrVersionPqr inactivarVersion = pqrVersionPqrDAO.find(pqrPK);
                            if (inactivarVersion != null) {
                                inactivarVersion.setEstado('I');
                                pqrVersionPqrDAO.edit(inactivarVersion);
                            }
                            //Pasos para esta version
                            //Registrar los pasos
                            try {
                                PqrPasos pqrPasos = new PqrPasos();
                                pqrPasos.setIdPasos(pqrPasosDAO.count() + 1);
                                pqrPasos.setIdTipo(pqrTipoDAO.find(1));
                                pqrPasos.setIdEstado("A");
                                pqrPasos.setPqrVersionPqr(versionPqrSave);
                                PqrPasos pasoAnterior = pqrPasosDAO.obtenerUltimoPaso(versionPqrVO.getIdproceso());
                                PqrSecuenciaPasos pasos = pqrSecuenciaPasosDAO.find(obtenerPaso(pqr.getIdGrupo().getIdGrupo(), pasoAnterior.getIdPasos(), true, versionPqrVO.getRequierePruebas()));
                                pqrPasos.setActualPasos(pasos);
                                if (pasos.getPasoSiguiente() != null) {
                                    pqrPasos.setSiguientePasos(pasos.getPasoSiguiente().getIdPaso() != null ? pasos.getPasoSiguiente().getIdPaso() : -1);
                                } else {
                                    pqrPasos.setSiguientePasos(-1);
                                }
                                pqrPasosDAO.create(pqrPasos);
                                //inactiva el paso anterior
                                pasoAnterior.setIdEstado("I");
                                pqrPasosDAO.edit(pasoAnterior);
                            } catch (Exception e) {
                                log.error("Error al crear pasos para pqr", e);
                            }
                            //Guardar la respuesta de salida
                            //OJO Falta implementara la logicA OJO
                            //Obtener resultado de la operacion
                            operacionVO = new EstadoOperacionVO();
                            operacionVO.setCodigoResultado(1);
                            operacionVO.setMensaje(String.valueOf(versionPqrPK.getIdVersionPqr()));
                            operacionVO.setMotivo("");
                        } else {
                            //no es posible alcanzr el ultimo paso PQR en un paso que no es anterior a la generación de respuesta
                            operacionVO = new EstadoOperacionVO();
                            operacionVO.setCodigoResultado(0);
                            operacionVO.setMensaje("Paso no encontrado");
                            operacionVO.setMotivo("no es posible alcanzr el ultimo paso PQR en un paso que no es anterior a la generación de respuesta");
                        }
                    } else {
                        // no s eencuntra paso asociado a la versión
                        operacionVO = new EstadoOperacionVO();
                        operacionVO.setCodigoResultado(0);
                        operacionVO.setMensaje("Paso no encontrado");
                        operacionVO.setMotivo(" no s eencuntra paso asociado a la versión");
                    }
                } else {
                    //no es posible generar respuesta por que no tiene version la PQR
                    operacionVO = new EstadoOperacionVO();
                    operacionVO.setCodigoResultado(0);
                    operacionVO.setMensaje("Versión no encontrada");
                    operacionVO.setMotivo("no es posible generar respuesta por que no tiene version la PQR");
                }
            } else {
                //No se encuentra proceso
                operacionVO = new EstadoOperacionVO();
                operacionVO.setCodigoResultado(0);
                operacionVO.setMensaje("Proceso no existe");
                operacionVO.setMotivo("No se encuentra proceso");
            }
        } catch (Exception e) {
            log.error("Error al generar Respuesta: ", e);
            operacionVO = new EstadoOperacionVO();
            operacionVO.setCodigoResultado(0);
            operacionVO.setMensaje("Error técnico");
            operacionVO.setMotivo(e.toString());
        } finally {
            return operacionVO;
        }
    }

    /**
     * Método que obtiene el grupo identificado con el código recibido.
     *
     * @param codigoGrupo
     * @return
     */
    @Override
    public GrupoVO obtenerGrupoPorCodigo(String codigoGrupo) {
        GrupoVO grupoARetornar = null;
        try {
            PqrGrupo grupoBD = pqrGrupoDAO.find(codigoGrupo);
            if (null != grupoBD) {
                grupoARetornar = new GrupoVO();
                grupoARetornar.setCodigo(Integer.parseInt(grupoBD.getIdGrupo()));
                grupoARetornar.setGrupo(grupoBD.getNombreGrupo());
            }
        } catch (Exception e) {
            log.error("Error al obtener un grupo por código: " + codigoGrupo, e);
        } finally {
            return grupoARetornar;
        }
    }

    /**
     * Obtiene el listado de los canales por los cuales se repota la Atención,
     * Queja o Daños a terceros; Se pasa de 0 a 10 para obtener los que aplican
     * a este tipo de PQR.
     *
     * @return Lista con los datos de los tipos de Canal.
     */
    @Override
    public List<CanalAtencionVO> obtenerCanalAtenciones() {
        List<CanalAtencionVO> atencionVOs = null;
        try {
            List<PqrCanalAtencion> atencion = pqrCanalAtencionDAO.findByTipoPQR(1, 10);
            if (atencion != null && !atencion.isEmpty()) {
                atencionVOs = new ArrayList<CanalAtencionVO>();
                for (PqrCanalAtencion pca : atencion) {
                    CanalAtencionVO cavo = new CanalAtencionVO();
                    cavo.setCodigoCanal(pca.getIdCanalAtencion());
                    cavo.setNombreCanal(pca.getNombreCanal());
                    cavo.setTipoSolicitud(pca.getTipoSolicitud());
                    atencionVOs.add(cavo);
                }
            }
        } catch (Exception e) {
            log.error("Error al Obtener canales", e);
        } finally {
            return atencionVOs;
        }
    }

    /**
     * Obtiene el listado de los canales por los cuales se repota la Peticiones
     * o reclamaciones; Se pasa de 100 a 110 para obtener los que aplican a este
     * tipo de PQR.
     *
     * @return Lista con los datos de los tipos de Canal
     */
    @Override
    public List<CanalAtencionVO> obtenerCanalPeticiones() {
        List<CanalAtencionVO> atencionVOs = null;
        try {
            List<PqrCanalAtencion> atencion = pqrCanalAtencionDAO.findByTipoPQR(100, 110);
            if (atencion != null && !atencion.isEmpty()) {
                atencionVOs = new ArrayList<CanalAtencionVO>();
                for (PqrCanalAtencion pca : atencion) {
                    CanalAtencionVO cavo = new CanalAtencionVO();
                    cavo.setCodigoCanal(pca.getIdCanalAtencion());
                    cavo.setNombreCanal(pca.getNombreCanal());
                    cavo.setTipoSolicitud(pca.getTipoSolicitud());
                    atencionVOs.add(cavo);
                }
            }
        } catch (Exception e) {
            log.error("Error al Obtener canales", e);
        } finally {
            return atencionVOs;
        }
    }

    @Override
    public List<GrupoVO> obtenerCatalogoGrupoPR() {
        List<GrupoVO> grupoVOs = null;
        try {
            List<PqrGrupo> pqrGrupo = pqrGrupoDAO.obtenerGruposPR("2", "4");

            if (pqrGrupo != null && !pqrGrupo.isEmpty()) {
                grupoVOs = new ArrayList<GrupoVO>();
                for (PqrGrupo pg : pqrGrupo) {
                    GrupoVO grupoVO = new GrupoVO();
                    grupoVO.setCodigo(Integer.parseInt(pg.getIdGrupo()));
                    grupoVO.setGrupo(pg.getNombreGrupo());
                    grupoVOs.add(grupoVO);
                }
            }
        } catch (Exception e) {
            log.error("Error al obtener grupo: ", e);
        } finally {
            return grupoVOs;
        }
    }

    /**
     * Método que recibe como parámetro un objeto con los parámetros de búsqueda
     * de una lista de solicitudes. Si el objeto es nulo se obtendrán todas las
     * solicitudes almacenadas en la base de datos.
     *
     * @param filtro Objeto con los parámetros que condicionarán la búsqueda
     * @return La lista de PqrPqrVO con la información de las solicitudes
     * almacenadas en base de datos
     */
    @Override
    public List<SolicitudBuscarSolicitudVO> obtenerSolicitudesPorFiltro(BuscarSolicitudVO filtro) throws Exception {
        List<SolicitudBuscarSolicitudVO> listaSolicitudesBD = null;
        try {
            if (filtro != null) {
                if (!stringValido(filtro.getCedPeticionario())) {
                    filtro.setCedPeticionario(null);
                }
                if (!stringValido(filtro.getCtaContrato())) {
                    filtro.setCtaContrato(null);
                }
                if (!stringValido(filtro.getNroRad())) {
                    filtro.setNroRad(null);
                }
            }
            List<PqrPqr> pqrsBD = pqrPqrDAO.findPQRByFiltro(filtro);
            if (pqrsBD != null && !pqrsBD.isEmpty()) {
                listaSolicitudesBD = new ArrayList<SolicitudBuscarSolicitudVO>();
                for (PqrPqr pqr : pqrsBD) {
                    if (pqr != null) {

                        SolicitudBuscarSolicitudVO datosSolicitud = new SolicitudBuscarSolicitudVO();
                        VersionPqrVO ultimaVersion = null;

                        //1. Se obtienen los datos básicos de la solicitud
                        PqrPqrVO pqrPqrVO = new PqrPqrVO();

                        ClaseVO claseVO = new ClaseVO();
                        claseVO.setClase(pqr.getCodigoClase().getNombreClase());
                        claseVO.setCodigo(Integer.parseInt(pqr.getCodigoClase().getIdClase()));
                        claseVO.setAccionOperacion(pqr.getCodigoClase().getAccionOperacion());
                        claseVO.setTipoServicio(pqr.getCodigoClase().getTipoServicio());
                        pqrPqrVO.setCodigoClase(claseVO);
                        pqrPqrVO.setCodigoCuenta(pqr.getCodigoCuenta());
                        pqrPqrVO.setFechaFinalizacion(pqr.getFechaFinalizacion());
                        pqrPqrVO.setFechaSolicitudPqr(pqr.getFechaSolicitudPqr());
                        GrupoVO grupoVO = new GrupoVO();
                        grupoVO.setCodigo(Integer.parseInt(pqr.getIdGrupo().getIdGrupo()));
                        grupoVO.setGrupo(pqr.getIdGrupo().getNombreGrupo());
                        pqrPqrVO.setIdGrupo(grupoVO);
                        if (null != pqr.getIdSolicitante()) {
                            SolicitanteVO solicitanteVO = new SolicitanteVO();
                            solicitanteVO.setApellido(pqr.getIdSolicitante().getApellidosSolicitante());
                            solicitanteVO.setCedula(pqr.getIdSolicitante().getCedula());
                            solicitanteVO.setIdentificacion("" + pqr.getIdSolicitante().getCedula());
                            solicitanteVO.setCelular(pqr.getIdSolicitante().getCelularSolictante());
                            solicitanteVO.setDireccion(pqr.getIdSolicitante().getDireccionSolicitante());
                            solicitanteVO.setIdSolicitante(pqr.getIdSolicitante().getIdSolicitante());
                            solicitanteVO.setNombre(pqr.getIdSolicitante().getNombresSolicitante());
                            solicitanteVO.setNombreCompleto(pqr.getIdSolicitante().getNombresSolicitante());
                            solicitanteVO.setTelefono(pqr.getIdSolicitante().getTelefonoSolicitante());
                            pqrPqrVO.setIdSolicitante(solicitanteVO);
                        }
                        SubGrupoVo subGrupoVo = new SubGrupoVo();
                        subGrupoVo.setCodigo(Integer.parseInt(pqr.getIdSubgrupo().getIdSubgrupo()));
                        subGrupoVo.setSubgrupo(pqr.getIdSubgrupo().getNombreSubgrupo());
                        pqrPqrVO.setIdSubgrupo(subGrupoVo);
                        TipoPqrVO tipoPqrVO = new TipoPqrVO();
                        tipoPqrVO.setIdTipo(pqr.getIdTipo().getIdTipo());
                        tipoPqrVO.setNombre(pqr.getIdTipo().getNombreTipo());
                        pqrPqrVO.setIdTipo(tipoPqrVO);
                        pqrPqrVO.setIdproceso(ponerCerosANumCuenta(pqr.getIdproceso()));
                        if (pqr.getPqrVersionPqrList() != null && !pqr.getPqrVersionPqrList().isEmpty()) {
                            List<VersionPqrVO> versionPqrVOs = new ArrayList<VersionPqrVO>();
                            for (PqrVersionPqr pvp : pqr.getPqrVersionPqrList()) {
                                VersionPqrVO versionPqrVO = new VersionPqrVO();
                                versionPqrVO.setFechaFinalVerpqr(pvp.getFechaFinalVerpqr());
                                versionPqrVO.setFechaRegistroVerpqr(pvp.getFechaRegistroVerpqr());
                                versionPqrVO.setIdPasos(pvp.getIdPasos() != null ? pvp.getIdPasos() : 0);
                                versionPqrVO.setIdVersionPqr(pvp.getPqrVersionPqrPK().getIdVersionPqr());
                                versionPqrVO.setIdproceso(pvp.getPqrVersionPqrPK().getIdproceso());
                                versionPqrVO.setObservacionesVerpqr(pvp.getObservacionesVerpqr());
                                versionPqrVO.setTipoSoporteVerpqr(pvp.getTipoSoporteVerpqr());
                                PqrSolicitudesTecnico solicitudesTecnico = pqrSolicitudesTecnicoDAO.findByIdProceso(pvp);
                                if (solicitudesTecnico != null) {
                                    PqrDatosadicionalesUsuarios datosadicionalesUsuarios = pqrDatosadicionalesUsuariosDao.find(solicitudesTecnico.getTecnicoUsuario());
                                    if (datosadicionalesUsuarios != null) {
                                        versionPqrVO.setCodigoTecnico(datosadicionalesUsuarios.getCodigoDetausu());
                                        versionPqrVO.setNombreTecnico(datosadicionalesUsuarios.getUsuarios().getNombre());
                                    }
                                }
                                versionPqrVOs.add(versionPqrVO);

                                if (pvp.getEstado() == 'A') {
                                    //La versión con el estado Activo es la última
                                    ultimaVersion = versionPqrVO;
                                }

                            }
                            pqrPqrVO.setPqrVersionPqrList(versionPqrVOs);
                        } else {
                            pqrPqrVO.setPqrVersionPqrList(null);
                        }
                        pqrPqrVO.setPretensionPqr(pqr.getPretensionPqr());
                        pqrPqrVO.setNombreCanal(pqr.getTipoCanal().getNombreCanal());
                        CanalAtencionVO canalAtencion = new CanalAtencionVO();
                        canalAtencion.setCodigoCanal(pqr.getTipoCanal().getIdCanalAtencion());
                        canalAtencion.setNombreCanal(pqr.getTipoCanal().getNombreCanal());
                        canalAtencion.setTipoSolicitud(pqr.getTipoCanal().getTipoSolicitud());
                        pqrPqrVO.setCanalAtencion(canalAtencion);

                        datosSolicitud.setSolicitud(pqrPqrVO);
                        datosSolicitud.setUltimaVersion(ultimaVersion);

                        listaSolicitudesBD.add(datosSolicitud);
                    }
                }
            }
        } catch (Exception e) {
            log.error("Se produjo un error al intentar obtener las solicitudes ", e);
        } finally {
            return listaSolicitudesBD;
        }
    }

    /**
     * Obtiene las opciones del menu apartir del canal asociado al usuario que
     * ingresa en la solución.
     *
     * @param codigoCanal: Código del Canal a buscar
     * @return Listado de MenusVO.
     */
    @Override
    public List<MenusVO> obtenerMenusCanal(Integer codigoCanal) {
        List<MenusVO> menusVOs = null;
        try {
            PqrCanalAtencion atencion = pqrCanalAtencionDAO.findByCanal(codigoCanal);
            if (atencion != null) {
                if (atencion.getPqrMenusList() != null && !atencion.getPqrMenusList().isEmpty()) {
                    menusVOs = new ArrayList<MenusVO>();
                    for (PqrMenus pm : atencion.getPqrMenusList()) {
                        MenusVO mvo = new MenusVO();
                        mvo.setAccionMenu(pm.getAccionMenu());
                        mvo.setDescripcionMenu(pm.getDescripcionMenu());
                        mvo.setOpcionMenu(pm.getOpcionMenu());
                        mvo.setPermitidoMenu(pm.getPermitidoMenu().toString());
                        mvo.setUrlMenu(pm.getUrlMenu());
                        mvo.setMostrar((pm.getMostrar().equals("1")) ? true : false);
                        menusVOs.add(mvo);
                    }
                }
            }
        } catch (Exception e) {
            log.error("Error al Obtener Menus por canal", e);
        } finally {
            return menusVOs;
        }
    }

    /**
     * Guarda el registro de actividades de la solución para usuarios y errores
     *
     * @param auditoriaVO: Datos desde la cap de presentación.
     * @return True: Guardo el REgistro; FALSE: no fue posible guardar el
     * registro.
     */
    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public boolean registrarAuditoria(AuditoriaVO auditoriaVO) {
        boolean operacion = false;
        try {
            PqrAuditoria pqrAuditoria = new PqrAuditoria();
            pqrAuditoria.setDireccion(auditoriaVO.getDireccionIP());
            pqrAuditoria.setFechaHoraEvento(auditoriaVO.getFechaHoraEvento());
            pqrAuditoria.setIdAuditoria((double) pqrAuditoriaDAO.count() + 1);
            pqrAuditoria.setMensaje(auditoriaVO.getMensaje());
            pqrAuditoria.setNombrePc(auditoriaVO.getNombrePc());
            pqrAuditoria.setUsuario(auditoriaVO.getUsuario());
            pqrAuditoriaDAO.create(pqrAuditoria);
            operacion = true;
        } catch (Exception e) {
            log.error("Error al registrar auditoria: ", e);
            operacion = false;
        } finally {
            return operacion;
        }
    }

    /**
     * Recupera la lista de los registros de auditoria.
     *
     * @return Listado de los registro de auditoria.
     */
    @Override
    public List<AuditoriaVO> obtenerTodaAuditoria() {
        List<AuditoriaVO> auditoriaVOs = null;
        try {
            List<PqrAuditoria> pqrAuditorias = pqrAuditoriaDAO.findAll();
            if (pqrAuditorias != null && !pqrAuditorias.isEmpty()) {
                auditoriaVOs = new ArrayList<AuditoriaVO>();
                for (PqrAuditoria pa : pqrAuditorias) {
                    AuditoriaVO auditoriaVO = new AuditoriaVO();
                    auditoriaVO.setDireccionIP(pa.getDireccion());
                    auditoriaVO.setFechaHoraEvento(pa.getFechaHoraEvento());
                    auditoriaVO.setIdAuditoria(pa.getIdAuditoria().toString());
                    auditoriaVO.setMensaje(pa.getMensaje());
                    auditoriaVO.setNombrePc(pa.getNombrePc());
                    auditoriaVO.setUsuario(pa.getUsuario());
                    auditoriaVOs.add(auditoriaVO);
                }
            }
        } catch (Exception e) {
            log.error("Error al obtener auditorias: ", e);
        } finally {
            return auditoriaVOs;
        }
    }

    /**
     * Obtinee un registro de tallado de una Auditoria
     *
     * @param idAuditoria: id de auditoria
     * @return Objeto que contiene la auditoria.
     */
    @Override
    public AuditoriaVO obtenerUnaAuditoria(String idAuditoria) {
        AuditoriaVO auditoriaVO = null;
        try {
            PqrAuditoria pqrAuditoria = pqrAuditoriaDAO.find(Double.parseDouble(idAuditoria));
            if (pqrAuditoria != null) {
                auditoriaVO = new AuditoriaVO();
                auditoriaVO.setDireccionIP(pqrAuditoria.getDireccion());
                auditoriaVO.setFechaHoraEvento(pqrAuditoria.getFechaHoraEvento());
                auditoriaVO.setIdAuditoria(pqrAuditoria.getIdAuditoria().toString());
                auditoriaVO.setMensaje(pqrAuditoria.getMensaje());
                auditoriaVO.setNombrePc(pqrAuditoria.getNombrePc());
                auditoriaVO.setUsuario(pqrAuditoria.getUsuario());
            }
        } catch (Exception e) {
            log.error("Error al Obtener Registro de auditoria: ", e);
        } finally {
            return auditoriaVO;
        }
    }

    /**
     * Método que obtiene en canal por su código
     *
     * @param codigoCanal El código del canal a obtener
     * @return El canal obtenido
     */
    @Override
    public CanalAtencionVO obtenerCanalAtencionPorCodigo(String codigoCanal) {
        CanalAtencionVO canalAtencionObtenido = null;
        try {
            PqrCanalAtencion canalAtencionBD = pqrCanalAtencionDAO.find(Integer.parseInt(codigoCanal));
            if (canalAtencionBD != null) {
                canalAtencionObtenido = new CanalAtencionVO();
                canalAtencionObtenido.setCodigoCanal(canalAtencionBD.getIdCanalAtencion());
                canalAtencionObtenido.setNombreCanal(canalAtencionBD.getNombreCanal());
                canalAtencionObtenido.setTipoSolicitud(canalAtencionBD.getTipoSolicitud());
            }
        } catch (Exception e) {
            log.error("No se pudo obtener el canal con código " + codigoCanal);
        } finally {
            return canalAtencionObtenido;
        }
    }

    /**
     * PErmite guardar la minuta asociada a una clase y a un tipo de minuta
     *
     * @param minutaVO: Contiene la información d ela Minuta capturada desde la
     * página.
     * @return EstadoOperacionVO contiene los valores de respuesta de estado
     * operacion
     */
    @Override
    public EstadoOperacionVO guardarPqrMinuta(MinutaVO minutaVO) {
        EstadoOperacionVO estadoOperacionVO = null;
        try {
            if (minutaVO != null) {
                PqrMinutas pqrMinuta = new PqrMinutas();
                pqrMinuta.setCuerpoMinuta(minutaVO.getCuerpoMinuta());
                pqrMinuta.setIdMinuta(minutaVO.getIdMinuta());
                PqrClasificacion clasificacion = pqrClasificacionDAO.find("" + minutaVO.getClaseVO().getCodigo());
                pqrMinuta.setIdPqrClasificacion(clasificacion);
                PqrTipoMinutas pqrTipoMinutas = pqrTipoMinutasDAO.find(minutaVO.getTipoMinutaVO().getIdTipoMinuta());
                pqrMinuta.setIdMinuta(pqrMinutasDAO.count() + 1);
                pqrMinuta.setIdTipoMinuta(pqrTipoMinutas);
                pqrMinuta.setObservacionMinuta(minutaVO.getObservacionMinuta());
                pqrMinutasDAO.create(pqrMinuta);
                estadoOperacionVO = new EstadoOperacionVO();
                estadoOperacionVO.setCodigoResultado(1);
                estadoOperacionVO.setMensaje("Registro Exitoso");
                estadoOperacionVO.setMotivo("");
            } else {
                estadoOperacionVO = new EstadoOperacionVO();
                estadoOperacionVO.setCodigoResultado(0);
                estadoOperacionVO.setMensaje("Error al Registrar la Minuta");
                estadoOperacionVO.setMotivo("No contiene datos de entrada");
            }
        } catch (Exception e) {
            log.error("Error al guardar Minuta", e);
            estadoOperacionVO = new EstadoOperacionVO();
            estadoOperacionVO.setCodigoResultado(0);
            estadoOperacionVO.setMensaje("Error al Registrar la Minuta");
            estadoOperacionVO.setMotivo(e.toString());
        } finally {
            return estadoOperacionVO;
        }
    }

    /**
     * Permite realizar las actualizaciones d ela minuta seleccionada.
     *
     * @param minutaVO: Datos ingresados en la página
     * @return EstadoOperacionVO, retorna los valores del resutlado de la
     * operación.
     */
    @Override
    public EstadoOperacionVO actualizarPqrMinuta(MinutaVO minutaVO) {
        EstadoOperacionVO estadoOperacionVO = null;
        try {
            if (minutaVO != null) {
                PqrMinutas pqrMinuta = new PqrMinutas();
                pqrMinuta.setCuerpoMinuta(minutaVO.getCuerpoMinuta());
                pqrMinuta.setIdMinuta(minutaVO.getIdMinuta());
                PqrClasificacion clasificacion = pqrClasificacionDAO.find(minutaVO.getClaseVO().getCodigo());
                pqrMinuta.setIdPqrClasificacion(clasificacion);
                PqrTipoMinutas pqrTipoMinutas = pqrTipoMinutasDAO.find(minutaVO.getTipoMinutaVO().getIdTipoMinuta());
                pqrMinuta.setIdTipoMinuta(pqrTipoMinutas);
                pqrMinuta.setObservacionMinuta(minutaVO.getObservacionMinuta());
                pqrMinutasDAO.edit(pqrMinuta);
                estadoOperacionVO = new EstadoOperacionVO();
                estadoOperacionVO.setCodigoResultado(1);
                estadoOperacionVO.setMensaje("Actualización Exitosa");
                estadoOperacionVO.setMotivo("");
            } else {
                estadoOperacionVO = new EstadoOperacionVO();
                estadoOperacionVO.setCodigoResultado(0);
                estadoOperacionVO.setMensaje("Error al Actualizar la Minuta");
                estadoOperacionVO.setMotivo("No contiene datos de entrada");
            }
        } catch (Exception e) {
            log.error("Error al guardar Minuta", e);
            estadoOperacionVO = new EstadoOperacionVO();
            estadoOperacionVO.setCodigoResultado(0);
            estadoOperacionVO.setMensaje("Error al Actualizar la Minuta");
            estadoOperacionVO.setMotivo(e.toString());
        } finally {
            return estadoOperacionVO;
        }
    }

    /**
     * Realiza la eliminación de la minuta selecionada.
     *
     * @param minutaVO: Minuta seleccionada en la pantalla para su eliminación.
     * @return retorna el estado de la operación d ela eliminación.
     */
    @Override
    public EstadoOperacionVO elminarPqrMinuta(MinutaVO minutaVO) {
        EstadoOperacionVO estadoOperacionVO = null;
        try {
            if (minutaVO != null) {
                PqrMinutas pqrMinuta = new PqrMinutas();
                pqrMinuta.setCuerpoMinuta(minutaVO.getCuerpoMinuta());
                pqrMinuta.setIdMinuta(minutaVO.getIdMinuta());
                PqrClasificacion clasificacion = pqrClasificacionDAO.find(minutaVO.getClaseVO().getCodigo());
                pqrMinuta.setIdPqrClasificacion(clasificacion);
                PqrTipoMinutas pqrTipoMinutas = pqrTipoMinutasDAO.find(minutaVO.getTipoMinutaVO().getIdTipoMinuta());
                pqrMinuta.setIdTipoMinuta(pqrTipoMinutas);
                pqrMinuta.setObservacionMinuta(minutaVO.getObservacionMinuta());
                pqrMinutasDAO.remove(pqrMinuta);
                estadoOperacionVO = new EstadoOperacionVO();
                estadoOperacionVO.setCodigoResultado(1);
                estadoOperacionVO.setMensaje("eliminación Exitosa");
                estadoOperacionVO.setMotivo("");
            } else {
                estadoOperacionVO = new EstadoOperacionVO();
                estadoOperacionVO.setCodigoResultado(0);
                estadoOperacionVO.setMensaje("Error al Eliminar la Minuta");
                estadoOperacionVO.setMotivo("No contiene datos de entrada");
            }
        } catch (Exception e) {
            log.error("Error al eliminar Minuta", e);
            estadoOperacionVO = new EstadoOperacionVO();
            estadoOperacionVO.setCodigoResultado(0);
            estadoOperacionVO.setMensaje("Error al Registrar la Minuta");
            estadoOperacionVO.setMotivo(e.toString());
        } finally {
            return estadoOperacionVO;
        }
    }

    /**
     * Obtiene la listas de tipo de minuta.
     *
     * @return
     */
    @Override
    public List<TipoMinutaVO> obtenerListaTipoMinuta() {
        List<TipoMinutaVO> minutaVOs = null;
        try {
            List<PqrTipoMinutas> pqrTipoMinutases = pqrTipoMinutasDAO.findAll();
            if (pqrTipoMinutases != null && !pqrTipoMinutases.isEmpty()) {
                minutaVOs = new ArrayList<TipoMinutaVO>();
                for (PqrTipoMinutas ptm : pqrTipoMinutases) {
                    TipoMinutaVO minutas = new TipoMinutaVO();
                    minutas.setIdTipoMinuta(ptm.getIdTipoMinuta());
                    minutas.setNombreTipoMinuta(ptm.getNombreTipoMinuta());
                    minutaVOs.add(minutas);
                }
            }
        } catch (Exception e) {
            log.error("Error al Obtene Tipo de Minuta", e);
        } finally {
            return minutaVOs;
        }
    }

    /**
     * Obtiene la lista de Minutas por la clase
     *
     * @param clase: Código del tipo de clase a buscar en las minutas
     * @return Listado de Minutas a revisar por clase.
     */
    @Override
    public List<MinutaVO> obtenerListaMinutaPorClase(Integer clase) {
        List<MinutaVO> minutaVOs = null;
        try {
            PqrClasificacion clasificacion = pqrClasificacionDAO.find("" + clase);
            if (clasificacion != null) {
                List<PqrMinutas> minutases = pqrMinutasDAO.findbyClase(clasificacion);
                if (minutases != null && !minutases.isEmpty()) {
                    minutaVOs = new ArrayList<MinutaVO>();
                    for (PqrMinutas pm : minutases) {
                        MinutaVO mvo = new MinutaVO();
                        if (pm.getIdPqrClasificacion() != null) {
                            ClaseVO claseVO = new ClaseVO();
                            claseVO.setClase(pm.getIdPqrClasificacion().getNombreClase());
                            claseVO.setCodigo(Integer.parseInt(pm.getIdPqrClasificacion().getIdClase()));
                            claseVO.setAccionOperacion(pm.getIdPqrClasificacion().getAccionOperacion());
                            claseVO.setTipoServicio(pm.getIdPqrClasificacion().getTipoServicio());
                            mvo.setClaseVO(claseVO);
                        } else {
                            mvo.setClaseVO(null);
                        }
                        mvo.setCuerpoMinuta(pm.getCuerpoMinuta());
                        mvo.setIdMinuta(pm.getIdMinuta());
                        mvo.setObservacionMinuta(pm.getObservacionMinuta());
                        if (pm.getIdTipoMinuta() != null) {
                            TipoMinutaVO tmvo = new TipoMinutaVO();
                            tmvo.setIdTipoMinuta(pm.getIdTipoMinuta().getIdTipoMinuta());
                            tmvo.setNombreTipoMinuta(pm.getIdTipoMinuta().getNombreTipoMinuta());
                            mvo.setTipoMinutaVO(tmvo);
                        } else {
                            mvo.setTipoMinutaVO(null);
                        }
                        minutaVOs.add(mvo);
                    }
                }
            }
        } catch (Exception e) {
            log.error("Error al obtener lista de minutas por Clase", e);
        } finally {
            return minutaVOs;
        }
    }

    /**
     * Retorna el lista de las solcitudes asociadas a un grupo técnico guardando
     * en un objeto SolicitudGrupoTecnicoVO la información de la última versión,
     * su alerta y el técnico asociado a ésta.
     *
     * @param grupoTecnico
     * @return
     */
    @Override
    public List<SolicitudGrupoTecnicoVO> obtenerSolicitudesGrupoTecnicoUltimaVersion(Integer grupoTecnico) {
        List<SolicitudGrupoTecnicoVO> listaSolicitudes = null;
        try {
            //1. Se consultan las últimas versiones de las solicitudes asociadas al código
            //del grupo técnico recibido
            List<PqrVersionPqr> versionPqrs = pqrVersionPqrDAO.findLastVersionByGrupoTecnico(grupoTecnico);
            if (versionPqrs != null && !versionPqrs.isEmpty()) {
                //2. Se crea la lista de solicitudes
                listaSolicitudes = new ArrayList<SolicitudGrupoTecnicoVO>();

                //3. Se recorre la lista de versiones y se adhiere cada una a la
                //lista de solicitudes creada junto con su alerta y los datos
                //del técnico asociado
                for (PqrVersionPqr pvp : versionPqrs) {
                    SolicitudGrupoTecnicoVO solicitudGT = new SolicitudGrupoTecnicoVO();

                    //3.1 Se obtienen los datos de la alerta
                    VersionPqrVO versionPqrVO = new VersionPqrVO();
                    versionPqrVO.setFechaFinalVerpqr(pvp.getFechaFinalVerpqr());
                    versionPqrVO.setFechaRegistroVerpqr(pvp.getFechaRegistroVerpqr());
                    versionPqrVO.setIdPasos(pvp.getIdPasos() != null ? pvp.getIdPasos() : 0);
                    versionPqrVO.setIdVersionPqr(pvp.getPqrVersionPqrPK().getIdVersionPqr());
                    versionPqrVO.setIdproceso(pvp.getPqrVersionPqrPK().getIdproceso());
                    versionPqrVO.setObservacionesVerpqr(pvp.getObservacionesVerpqr());
                    versionPqrVO.setTipoSoporteVerpqr(pvp.getTipoSoporteVerpqr());

                    solicitudGT.setVersionSolicitud(versionPqrVO);

                    //3.2 Se obtienen los datos de la alerta
                    if (pvp.getPqrPqr() != null
                            && pvp.getPqrPqr().getPqrAlertaPqr() != null
                            && pvp.getPqrPqr().getPqrAlertaPqr().getNivelAlerta() != null) {
                        AlertasVO alerta = new AlertasVO();
                        alerta.setIdProceso(pvp.getPqrPqr().getPqrAlertaPqr().getIdproceso());
                        alerta.setDiasFaltantes(pvp.getPqrPqr().getPqrAlertaPqr().getDiasFaltantes());
                        alerta.setNivel("" + pvp.getPqrPqr().getPqrAlertaPqr().getNivelAlerta().getIdAlerta());

                        solicitudGT.setAlertaSolicitud(alerta);
                    }

                    //3.3 Se obtienen los datos del técnico asociado
                    PqrSolicitudesTecnico solicitudesTecnico = pqrSolicitudesTecnicoDAO.findByIdProceso(pvp);
                    if (solicitudesTecnico != null) {
                        PqrDatosadicionalesUsuarios datosadicionalesUsuarios = pqrDatosadicionalesUsuariosDao.find(solicitudesTecnico.getTecnicoUsuario());
                        if (datosadicionalesUsuarios != null) {
                            versionPqrVO.setCodigoTecnico(datosadicionalesUsuarios.getCodigoDetausu());
                            versionPqrVO.setNombreTecnico(datosadicionalesUsuarios.getUsuarios().getNombre());

                            UsuarioVO datosTecnico = new UsuarioVO();
                            datosTecnico.setCodigoUsuario(datosadicionalesUsuarios.getCodigoDetausu());
                            datosTecnico.setNombreUsuario(datosadicionalesUsuarios.getUsuarios().getNombre());
                            datosTecnico.setIncapacitado(datosadicionalesUsuarios.getIncapacidadDetausu() == 0 ? false : true);
                            datosTecnico.setVacaciones(datosadicionalesUsuarios.getVacacionesDetausu() == 0 ? false : true);
                            datosTecnico.setActivo(datosadicionalesUsuarios.getEstadoDetausu() == 0 ? false : true);
                            datosTecnico.setNombreGrupoTecnico(datosadicionalesUsuarios.getGrupoTecnico().getNombreGrupoTecnico());
                            datosTecnico.setNombreRol(datosadicionalesUsuarios.getRolDetausu().getNombreRol());

                            solicitudGT.setDatosTecnicoSolicitud(datosTecnico);
                        }
                    }

                    //3.4 Se adhiere el SolicitudGrupoTecnicoVO creado a la lista
                    listaSolicitudes.add(solicitudGT);
                }
            }
        } catch (Exception e) {
            log.error("Error al obtener ultimas versiones solicitudes", e);
        } finally {
            return listaSolicitudes;
        }
    }

    /**
     * metodo que obtiene todas las versiones de una solicitud a partir dell id
     * de proceso
     *
     * @param idProceso
     * @return
     */
    public List<VersionPqrVO> obtenerVersionesPQR(String idProceso) {
        List<PqrVersionPqr> listaPqrVersionEntity = new ArrayList<PqrVersionPqr>();
        List<VersionPqrVO> listaVersionPqrVO = new ArrayList<VersionPqrVO>();
        try {
            listaPqrVersionEntity = pqrVersionPqrDAO.findByIdProceso(idProceso);
        } catch (Exception ex) {
            log.equals("Error al obtener lista de versiones de una solicitud");
        }

        for (PqrVersionPqr pqrVersionPqr : listaPqrVersionEntity) {
            VersionPqrVO versionPqrVO = new VersionPqrVO();
            PqrSolicitudesTecnico solTec = pqrSolicitudesTecnicoDAO.findByIdProceso(pqrVersionPqr);
            versionPqrVO.setCodigoTecnico(solTec.getTecnicoUsuario());
            versionPqrVO.setIdVersionPqr(pqrVersionPqr.getPqrVersionPqrPK().getIdVersionPqr());
            versionPqrVO.setFechaRegistroVerpqr(pqrVersionPqr.getFechaRegistroVerpqr());
            versionPqrVO.setFechaFinalVerpqr(pqrVersionPqr.getFechaFinalVerpqr());
            versionPqrVO.setObservacionesVerpqr(pqrVersionPqr.getObservacionesVerpqr());
            listaVersionPqrVO.add(versionPqrVO);
        }

        return null;
    }

    /**
     * consulta una minuta por codigo
     *
     * @param codigoMinuta
     * @return el objetoVO de la minuta correspondiente
     */
    @Override
    public MinutaVO obtenerMinutaPorIdMinuta(Integer codigoMinuta) {
        MinutaVO mvo = new MinutaVO();
        PqrMinutas minutaEntity = pqrMinutasDAO.find(codigoMinuta);
        if (minutaEntity.getIdPqrClasificacion() != null) {
            ClaseVO claseVO = new ClaseVO();
            claseVO.setClase(minutaEntity.getIdPqrClasificacion().getNombreClase());
            claseVO.setCodigo(Integer.parseInt(minutaEntity.getIdPqrClasificacion().getIdClase()));
            claseVO.setAccionOperacion(minutaEntity.getIdPqrClasificacion().getAccionOperacion());
            claseVO.setTipoServicio(minutaEntity.getIdPqrClasificacion().getTipoServicio());
            mvo.setClaseVO(claseVO);
        } else {
            mvo.setClaseVO(null);
        }
        mvo.setCuerpoMinuta(minutaEntity.getCuerpoMinuta());
        mvo.setIdMinuta(minutaEntity.getIdMinuta());
        mvo.setObservacionMinuta(minutaEntity.getObservacionMinuta());
        if (minutaEntity.getIdTipoMinuta() != null) {
            TipoMinutaVO tmvo = new TipoMinutaVO();
            tmvo.setIdTipoMinuta(minutaEntity.getIdTipoMinuta().getIdTipoMinuta());
            tmvo.setNombreTipoMinuta(minutaEntity.getIdTipoMinuta().getNombreTipoMinuta());
            mvo.setTipoMinutaVO(tmvo);
        } else {
            mvo.setTipoMinutaVO(null);
        }
        return mvo;
    }

    /**
     * metodo que permite registrar el paso siguiente de una pqr en cualquier
     * momento. el paso siguiente es calculado de acuerdo al metodo obtenerPaso
     *
     * @param idProceso
     */
    @Override
    public EstadoOperacionVO registrarPasoSiguiente(String idProceso) {
        EstadoOperacionVO estadoOperacion = new EstadoOperacionVO();
        try {
            PqrPasos pqrPasos = new PqrPasos();
            pqrPasos.setIdPasos(pqrPasosDAO.count() + 1);
            pqrPasos.setIdTipo(pqrTipoDAO.find(1));
            pqrPasos.setIdEstado("A");
            PqrVersionPqr pqrVersion = pqrVersionPqrDAO.findLastVersion(idProceso);
            PqrPqr pqrEntidad = pqrPqrDAO.find(idProceso);
            pqrPasos.setPqrVersionPqr(pqrVersion);

            //se busca si la solicitud ya tiene un tecnico asignado
            PqrSolicitudesTecnico pqrSolicitudesTecnico = pqrSolicitudesTecnicoDAO.findByIdProceso(pqrVersion);
            boolean tecAsignado = false;
            if (pqrSolicitudesTecnico != null && pqrSolicitudesTecnico.getTecnicoUsuario() != null && !pqrSolicitudesTecnico.getTecnicoUsuario().equals("")) {
                tecAsignado = true;
            }
            //se consulta el paso en el que esta la Pqr que sera el paso anterior
            PqrPasos pasoAnterior = pqrPasosDAO.obtenerUltimoPaso(idProceso);
            // se consulta si requiere pruebas
            boolean requierePruebas = false;
            requierePruebas = pqrVersion.getRequierePruebasVerpqr().equals("S") ? true : false;
            PqrSecuenciaPasos pasos = pqrSecuenciaPasosDAO.find(obtenerPaso(pqrEntidad.getIdGrupo().getIdGrupo(), pasoAnterior.getActualPasos().getIdPaso(), tecAsignado, requierePruebas));
            pqrPasos.setActualPasos(pasos);
            if (pasos.getPasoSiguiente() != null) {
                pqrPasos.setSiguientePasos(pasos.getPasoSiguiente().getIdPaso() != null ? pasos.getPasoSiguiente().getIdPaso() : -1);
            } else {
                pqrPasos.setSiguientePasos(-1);
            }
            pqrPasosDAO.create(pqrPasos);
            estadoOperacion.setCodigoResultado(1);
            estadoOperacion.setMensaje("Paso Registrado " + pasos.getDescripcion());
            log.info("======== Se registro el paso correspondiente al pqr =========" + pasos.getDescripcion() + " - IdProceso " + idProceso);
        } catch (Exception e) {
            estadoOperacion.setCodigoResultado(0);
            estadoOperacion.setMensaje("Paso No  Registrado ");
            estadoOperacion.setMotivo(e.getMessage());
            log.error("Error al crear pasos para pqr", e);
        } finally {
            return estadoOperacion;
        }


    }

    /**
     * metodo que obtiene el paso en el que se encuentra una solicitud.
     *
     * @param idProceso
     * @return
     */
    public PasoActualVO obtenerPasoActualPQRPorIdProceso(String idProceso) {

        PasoActualVO pasoActualVO = null;
        try {
            PqrPasos pasosEntity = pqrPasosDAO.obtenerUltimoPaso(idProceso);
            if (pasosEntity != null) {
                pasoActualVO = new PasoActualVO();
                pasoActualVO.setIdProceso(idProceso);
                pasoActualVO.setIdPasoActual(pasosEntity.getActualPasos().getIdPaso().toString());
                pasoActualVO.setIdPasoSiguiente(pasosEntity.getActualPasos().getPasoSiguiente().getIdPaso().toString());
                pasoActualVO.setNombrePasoActual(pasosEntity.getActualPasos().getDescripcion());
                pasoActualVO.setNombrePasoSiguiente(pasosEntity.getActualPasos().getPasoSiguiente().getDescripcion());
            }
        } catch (Exception ex) {
            log.error("no se pudo obtener el paso actual " + idProceso);
        } finally {
            return pasoActualVO;
        }
    }

    /**
     * Permite crear la orden de trabajo en el modulo de comercial de acuerdo a
     * la información sministrada en tiempo de registro de la PQR
     *
     * @param pqrVerbalVO: informacion proveniente de la pantalla
     * @param clase: Objeto que contiene la clasificion de acuerdo al tipo de
     * solicitud realizada
     * @param versionPqr: Objeto con la información requerida para asocia la
     * orden de trabajo con la solicitud
     * @return 1: exitoso; -1: no fue posible amacenar los datos; 0: no realizo
     * ninguna acción
     */
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    private int guardarOrdenDetrabajo(PQRVerbalVO pqrVerbalVO, PqrClasificacion clase, PqrVersionPqr versionPqr) {
        int resultado = 0;
        try {
            log.info("Guardar Orden de Trabajo");
            if (pqrVerbalVO != null) {
                Soli soli = new Soli();
                soli.setCodigo(pqrVerbalVO.getIdCuenta());
                soli.setTiposer(clase.getTipoServicio());
                PqrCanalAtencion atencion = pqrCanalAtencionDAO.find(Integer.parseInt(pqrVerbalVO.getTipoCanal()));
                if (atencion != null) {
                    soli.setTiposoli(atencion.getTipoSolicitud());
                } else {
                    resultado = -1;
                }
                soli.setQueja(null);
                soli.setObservacion(pqrVerbalVO.getObservaciones());
                soli.setSolicitante(pqrVerbalVO.getSolicitante().getNombre() + " " + pqrVerbalVO.getSolicitante().getApellido());
                soli.setFunciona(pqrVerbalVO.getCodigoUsuario());
                soli.setEstado("S");
                soli.setObservaf(null);
                Maestro cuenta = maestroDAO.obtenerUsuarioPorCodigoCuenta(pqrVerbalVO.getIdCuenta());
                if (cuenta != null) {
                    soli.setCiclo(cuenta.getCiclo());
                    soli.setBarrio(cuenta.getBarrio());
                    Barrios b = barriosDAO.find(cuenta.getBarrio());
                    soli.setNombarrio(b.getNombre());
                } else {
                    resultado = -1;
                }
                soli.setPeriodo(null);
                soli.setFechaf(null);
                soli.setValor(0D);
                soli.setVerifClectura(null);
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date fechaA = new Date();
                soli.setRegFecha(sdf.parse(sdf.format(fechaA)));
                soli.setRegUsuario(pqrVerbalVO.getCodigoUsuario());
                soli.setRepFecha(null);
                soli.setRepUsuario(null);
                soli.setRazoncliente(Short.valueOf("0"));
                soli.setCedula(pqrVerbalVO.getSolicitante().getIdentificacion());
                soli.setNombre(pqrVerbalVO.getSolicitante().getNombre() + " " + pqrVerbalVO.getSolicitante().getApellido());
                soli.setDir(pqrVerbalVO.getSolicitante().getDireccion());
                soli.setTel(pqrVerbalVO.getSolicitante().getTelefono());
                soli.setEmail(pqrVerbalVO.getSolicitante().getCorreoElectronico());
                //Obtener el nombre del equipo
                soli.setEquipo("GUACASOFT");
                soli.setAcueducto('I');
                soli.setAlcantarillado('I');
                soli.setProcesoRc(0);
                soli.setAccion(null);
                soli.setGrupo(0);
                soli.setFechaProgramada(null);
                soli.setNotas(null);
                soli.setUserPrograma(null);
                soli.setEquipoPrograma(null);
                soli.setIdproceso(versionPqr.getPqrVersionPqrPK().getIdproceso());
                soli.setIdVersionPqr(versionPqr.getPqrVersionPqrPK().getIdVersionPqr());
                soliDAO.create(soli);
                resultado = 1;
            } else {
                resultado = -1;
            }
        } catch (Exception e) {
            log.error("Error al guardar orden de trabajo", e);
        } finally {
            return resultado;
        }
    }

    /**
     * Actuaiza el funcionario asociado a la orden de trabajo
     *
     * @param idProceso: Númeor de proceso PQR
     * @param usuario: Codigo de usuario asociado a la petición.
     * @return 1: Exitoso; -1: No exitoso; 0: Error Técnico
     */
    private int actualizarFuncionarioOrdendeTrabajo(String idProceso, String usuario) {
        int resultado = 0;
        try {
            Soli soli = soliDAO.findByIdPRoceso(idProceso);
            if (soli != null) {
                soli.setFunciona(usuario);
                soliDAO.edit(soli);
                resultado = 1;
            } else {
                resultado = -1;
            }
        } catch (Exception e) {
            log.error("Error al actualizar funcionario: ", e);
        } finally {
            return resultado;
        }
    }

    /**
     * Permite obtener factura para implimir duplicado
     *
     * @param cuenta: numero de cuenta para imprimir la factura
     * @return Factura (ancabezado, detalle, abonos)
     */
    @Override
    public FacturasDuplicadoVO generarDuplicadoFactura(String cuenta, int duplicado) {
        FacturasDuplicadoVO duplicadoVO = null;
        try {
            EncabezadoFactura encabezadoFactura = encabezadoFacturaDAO.findByCuenta(cuenta);
            if (encabezadoFactura != null) {
                duplicadoVO = new FacturasDuplicadoVO();
                //crea el objeto para el ecabezado de la factura
                EncabezadoFVO efvo = new EncabezadoFVO();
                efvo.setAtrasos(encabezadoFactura.getAtrasos());
                efvo.setCalculo(encabezadoFactura.getCalculo());
                efvo.setCedula(encabezadoFactura.getCedula());
                efvo.setCiclo(encabezadoFactura.getCiclo());
                efvo.setCon1(encabezadoFactura.getCon1());
                efvo.setCon2(encabezadoFactura.getCon2());
                efvo.setCon3(encabezadoFactura.getCon3());
                efvo.setCon4(encabezadoFactura.getCon4());
                efvo.setCon5(encabezadoFactura.getCon5());
                efvo.setCon6(encabezadoFactura.getCon6());
                efvo.setConsumo(encabezadoFactura.getConsumo());
                efvo.setDir(encabezadoFactura.getDir());
                efvo.setEstrato(encabezadoFactura.getEstrato());
                efvo.setEstado(encabezadoFactura.getEstado());
                efvo.setFechacorte(encabezadoFactura.getFechacorte());
                efvo.setFechaemision(encabezadoFactura.getFechaemision());
                efvo.setFechavence(encabezadoFactura.getFechavence());
                efvo.setFecpago(encabezadoFactura.getFecpago());
                efvo.setImpresa(encabezadoFactura.getImpresa());
                efvo.setLactual(encabezadoFactura.getLactual());
                efvo.setLanterior(encabezadoFactura.getLanterior());
                efvo.setMasiva(encabezadoFactura.getMasiva());
                efvo.setNenv(encabezadoFactura.getNenv());
                efvo.setNest(encabezadoFactura.getNest());
                efvo.setNolec(encabezadoFactura.getNolec());
                efvo.setNombre(encabezadoFactura.getNombre());
                efvo.setNomedidor(encabezadoFactura.getNomedidor());
                efvo.setNumero(encabezadoFactura.getNumero());
                efvo.setNuso(encabezadoFactura.getNuso());
                efvo.setPeriodo(encabezadoFactura.getPeriodo());
                efvo.setPeriodof(encabezadoFactura.getPeriodof());
                efvo.setPeriodoi(encabezadoFactura.getPeriodoi());
                efvo.setPromedio(encabezadoFactura.getPromedio());
                efvo.setRuta(encabezadoFactura.getRuta());
                efvo.setTipo(encabezadoFactura.getTipo());
                efvo.setTotalapagar(encabezadoFactura.getTotalapagar());
                if (encabezadoFactura.getUso() != null && !encabezadoFactura.getUso().equals("")) {
                    Claser c = claserDAO.find(encabezadoFactura.getUso());
                    if (c != null) {
                        efvo.setUso(c.getNombre());
                    } else {
                        efvo.setUso(encabezadoFactura.getUso());
                    }
                }
                efvo.setUsuario(encabezadoFactura.getUsuario());
                efvo.setVlrpagado(encabezadoFactura.getVlrpagado());
                duplicadoVO.setEncabezado(efvo);
                //generar imagen de codigo de barras
                String codigoBarra = "415" + PropertiesReader.getFacturaProperty("codigo.EAN") + "8020";
                Formatter f = new Formatter();
                f.format("%014d", encabezadoFactura.getNumero().intValue());
                codigoBarra += f.toString() + "*3900";
                f = new Formatter();
                f.format("%014d", encabezadoFactura.getTotalapagar().intValue());
                codigoBarra += f.toString() + "*96";
                SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
                codigoBarra += sdf.format(encabezadoFactura.getFechavence());
                String barCode64 = Base64.encodeBase64String(BarCodeEAN128.generarByteEAN128(codigoBarra));
                duplicadoVO.setCodigoBarras(barCode64);
                //Consulta detalle
                log.info("Consultar detalles de facturas");
                List<DetalleFactura> detalleFacturas = detalleFacturaDAO.findByFactura(encabezadoFactura.getNumero().intValue());
                if (detalleFacturas != null && !detalleFacturas.isEmpty()) {
                    List<DetallesFVO> fVOs = new ArrayList<DetallesFVO>();
                    for (DetalleFactura df : detalleFacturas) {
                        DetallesFVO dfvo = new DetallesFVO();
                        dfvo.setFinanciacion(df.getFinanciacion());
                        dfvo.setId(df.getId());
                        dfvo.setMes(df.getMes());
                        dfvo.setRefacturado(df.getRefacturado());
                        dfvo.setSaldosfc(df.getSaldosfc());
                        dfvo.setSobreprecio(df.getSobreprecio());
                        dfvo.setSubsidio(df.getSubsidio());
                        dfvo.setTotal(df.getTotal());
                        dfvo.setXcodigo(df.getXcodigo());
                        dfvo.setXnombre(df.getXnombre());
                        fVOs.add(dfvo);
                    }
                    duplicadoVO.setDetalles(fVOs);
                }
                log.info("Cargo Fijo alcantarillado concepto:21");
                TarifasPK tarifasPK = new TarifasPK();
                tarifasPK.setEmpresa("01");
                String periodo = encabezadoFactura.getPeriodo();
                String mes = periodo.substring(0, 2);
                periodo = periodo.substring(2, periodo.length());
                tarifasPK.setConcepto("21");
                tarifasPK.setEstrato(encabezadoFactura.getEstrato());
                tarifasPK.setMes(mes);
                tarifasPK.setPeriodo(Integer.parseInt(periodo));
                tarifasPK.setUso(encabezadoFactura.getUso());
                Tarifas tarifas = tarifasDAO.find(tarifasPK);
                if (tarifas != null) {
                    duplicadoVO.setCargoFijoAlcantarillado(tarifas.getValor());
                }
                //Consumo Alcantarillado
                log.info("Consumo Alcantarillado concepto: 20");
                tarifasPK.setConcepto("20");
                tarifas = tarifasDAO.find(tarifasPK);
                if (tarifas != null) {
                    duplicadoVO.setConsumoAlcantarillado(tarifas.getRango1());
                }
                //Cargo fijo Acueducto
                log.info("Cargo fijo acueducto concepto: 01");
                tarifasPK.setConcepto("01");
                tarifas = tarifasDAO.find(tarifasPK);
                if (tarifas != null) {
                    duplicadoVO.setCargoFijoAcueducto(tarifas.getValor());
                }
                //Consumo Acueducto
                log.info("Consumo acueducto concepto: 02");
                tarifasPK.setConcepto("02");
                tarifas = tarifasDAO.find(tarifasPK);
                if (tarifas != null) {
                    duplicadoVO.setConsumoAcueducto(tarifas.getRango1());
                }
                //Finaciacion cuenta
                log.info("Buscar Financiacion");
                List<FinanciacionFactura> facturas = financiacionFacturaDAO.findByCuenta(cuenta);
                if (facturas != null && !facturas.isEmpty()) {
                    List<FinanciacionFVO> ffvos = new ArrayList<FinanciacionFVO>();
                    for (FinanciacionFactura ff : facturas) {
                        FinanciacionFVO fVO = new FinanciacionFVO();
                        fVO.setCuotasatrasadas(ff.getCuotasatrasadas());
                        fVO.setFecha(ff.getFecha());
                        fVO.setId(ff.getId());
                        fVO.setNocuotas(ff.getNocuotas());
                        fVO.setPendientes(ff.getPendientes());
                        fVO.setSaldo(ff.getSaldo());
                        fVO.setValorcuota(ff.getValorcuota());
                        fVO.setVlrinicial(ff.getVlrinicial());
                        fVO.setRfCuota(ff.getRfCuota());
                        ffvos.add(fVO);
                    }
                    duplicadoVO.setFinanciacion(ffvos);
                }
                // Es duplicado
                duplicadoVO.setEsDuplicado(duplicado);
            }
        } catch (Exception e) {
            log.error("Error al genera duplicado factura", e);
        } finally {
            return duplicadoVO;
        }
    }

    /**
     * Ajustar compromiso en comercial para cuando el usuario solicite un
     * compromiso de pago
     *
     * @param pagoVO: Objeto con cuenta de usuario y fecha de compromiso de pago
     * @return: Objeto con cuenta de usuario, fecha de compromiso de pago y
     * mensaje de resultado de la operacion.
     */
    @Override
    public CompromisoPagoVO ajustarCompromisoPago(CompromisoPagoVO pagoVO) {
        CompromisoPagoVO compromisoPagoVO = null;
        try {
            log.info("Entrando a generar compromiso de pago");
            if (pagoVO != null) {
                CompromisoPago cp = compromisoPagoDAO.actualizarCompromisoPago(pagoVO.getCodigoUsuario(), pagoVO.getFechaCompromiso());
                if (cp != null) {
                    log.info("ajuste aplicado o no");
                    compromisoPagoVO = new CompromisoPagoVO();
                    compromisoPagoVO.setCodigoUsuario(pagoVO.getCodigoUsuario());
                    compromisoPagoVO.setFechaCompromiso(pagoVO.getFechaCompromiso());
                    compromisoPagoVO.setMensaje(cp.getMensaje());
                } else {
                    compromisoPagoVO = new CompromisoPagoVO();
                    compromisoPagoVO.setCodigoUsuario(pagoVO.getCodigoUsuario());
                    compromisoPagoVO.setFechaCompromiso(pagoVO.getFechaCompromiso());
                    compromisoPagoVO.setMensaje("No es posible aplica el compromiso");
                }
            } else {
                compromisoPagoVO = new CompromisoPagoVO();
                compromisoPagoVO.setCodigoUsuario("000000");
                compromisoPagoVO.setFechaCompromiso(new Date());
                compromisoPagoVO.setMensaje("No se tiene datos de entrada");
            }
        } catch (Exception e) {
            log.error("Error al ajustar compromiso de pago: ", e);
        } finally {
            return compromisoPagoVO;
        }
    }

    @Override
    public EstadoOperacionVO buscarUsuarioPorCorreoElectronico(String email) {
        EstadoOperacionVO estadoOperacionVO = null;
        try {
            log.error("Reponer contraseña");
            PqrDatosadicionalesUsuarios usuarios = pqrDatosadicionalesUsuariosDao.findByEmail(email);
            if (usuarios != null) {
                log.info("Usuario encontrado");
                String clave = PropertiesReader.getDefaultProperty("usuario.clave");
                usuarios.getUsuarios().setClave(ValidacionContrasena.dosEncripta(clave, usuarios.getCodigoDetausu()));
                Usuarios u = usuarios.getUsuarios();
                usuariosDAO.edit(u);
                String msg = "Hola " + usuarios.getUsuarios().getNombre() + ",\n";
                msg += "Neptuno PQR, le informa el cambio de contraseña,\n <b>Usuario:</b> " + usuarios.getCodigoDetausu();
                msg += "\n <b>Contraseña:</b> " + clave + "\n Cordialmente,\n" + PropertiesReader.getDefaultProperty("usuario.administrador");
                boolean envio = EnviarEmail.enviar(usuarios.getEmailDetausu(), clave);
                if (envio) {
                    log.info("Correo enviado");
                    estadoOperacionVO = new EstadoOperacionVO();
                    estadoOperacionVO.setCodigoResultado(0);
                    estadoOperacionVO.setMensaje("Cambio de Contraseña enviado a su correo");
                    estadoOperacionVO.setMotivo("");
                } else {
                    log.info("Correo no enviado");
                    estadoOperacionVO = new EstadoOperacionVO();
                    estadoOperacionVO.setCodigoResultado(1);
                    estadoOperacionVO.setMensaje("Contraseña actualizada pero correo no enviado");
                    estadoOperacionVO.setMotivo("Error envio de correo");
                }
            } else {
                log.info("Email no encontrado");
                estadoOperacionVO = new EstadoOperacionVO();
                estadoOperacionVO.setCodigoResultado(1);
                estadoOperacionVO.setMensaje("Usuario no encontrado");
                estadoOperacionVO.setMotivo("Usuario no encontrado");
            }
        } catch (Exception e) {
            log.error("Error al buscar usuario por correo electronico", e);
            estadoOperacionVO = new EstadoOperacionVO();
            estadoOperacionVO.setCodigoResultado(1);
            estadoOperacionVO.setMensaje("Usuario no encontrado - Error Técnico");
            estadoOperacionVO.setMotivo(e.toString());
        } finally {
            return estadoOperacionVO;
        }
    }

    /**
     * Obtiene la lista de sericio prestado, acueducto, alcantarillado y aseo
     *
     * @return Lista con los datos de servicios prestados
     */
    @Override
    public List<ServicioPrestadoVO> obtenerServicioPrestado() {
        List<ServicioPrestadoVO> servicioPrestadoVO = null;
        try {
            List<PqrServicioPrestado> prestados = pqrServicioPrestadoDAO.findAll();
            if (prestados != null && !prestados.isEmpty()) {
                servicioPrestadoVO = new ArrayList<>();
                for (PqrServicioPrestado psp : prestados) {
                    ServicioPrestadoVO spvo = new ServicioPrestadoVO();
                    spvo.setIdServicioPrestado(psp.getIdServicioPrestado());
                    spvo.setNombreServicioPrestado(psp.getNombreServicioPrestado());
                    servicioPrestadoVO.add(spvo);
                }
            }
        } catch (Exception e) {
            log.error("Error al obtener tipo de servicio prestado", e);
        } finally {
            return servicioPrestadoVO;
        }
    }

    /**
     * Obtiene el tipo de trámite en ejecución Reclamación, Recurso de
     * reposición, recurso con apelación, peticion
     *
     * @return Lista los tipo de tramite en curso a realizar la acociación con
     * la pqr.
     */
    @Override
    public List<TipoTramiteVO> obtenerTipoTramite() {
        List<TipoTramiteVO> tramiteVOs = null;
        try {
            List<PqrTipoTramite> tipoTramites = pqrTipoTramiteDAO.findAll();
            if (tipoTramites != null && !tipoTramites.isEmpty()) {
                tramiteVOs = new ArrayList<>();
                for (PqrTipoTramite ptt : tipoTramites) {
                    TipoTramiteVO ttvo = new TipoTramiteVO();
                    ttvo.setIdTipoTramite(ptt.getIdTipoTramite());
                    ttvo.setNombreTipoTramite(ptt.getNombreTipoTramite());
                    tramiteVOs.add(ttvo);
                }
            }
        } catch (Exception e) {
            log.error("Error al Obtener Tipo de Trámite: ", e);
        } finally {
            return tramiteVOs;
        }
    }

    /**
     * Obtiene los tipo de respuesta dada por la entidad al usuario
     *
     * @return Lsita de los tios de respuesta de la entidad.
     */
    @Override
    public List<TipoRespuestaVO> obtenerTipoRespuesta() {
        List<TipoRespuestaVO> respuestaVOs = null;
        try {
            List<PqrTipoRespuesta> respuestas = pqrTipoRespuestaDAO.findAll();
            if (respuestas != null && !respuestas.isEmpty()) {
                respuestaVOs = new ArrayList<>();
                for (PqrTipoRespuesta ptr : respuestas) {
                    TipoRespuestaVO trvo = new TipoRespuestaVO();
                    trvo.setIdTipoRespuesta(ptr.getIdTipoRespuesta());
                    trvo.setNombreTipoRespue(ptr.getNombreTipoRespue());
                    respuestaVOs.add(trvo);
                }
            }
        } catch (Exception e) {
            log.error("Error al obtener tipo de respuesta", e);
        } finally {
            return respuestaVOs;
        }
    }

    /**
     * Obtiene el tipo de notificación que aplica a una ppetición o reclamación
     *
     * @return Lista de los tipos de notificación.
     */
    @Override
    public List<TipoNotificacionVO> obtenerTipoNotificacion() {
        List<TipoNotificacionVO> notificacionVOs = null;
        try {
            List<PqrTipoNotificacion> tipoNotificacions = pqrTipoNotificacionDAO.findAll();
            if (tipoNotificacions != null && !tipoNotificacions.isEmpty()) {
                notificacionVOs = new ArrayList<>();
                for (PqrTipoNotificacion ptn : tipoNotificacions) {
                    TipoNotificacionVO tnvo = new TipoNotificacionVO();
                    tnvo.setIdTipoNotificacion(ptn.getIdTipoNotificacion());
                    tnvo.setNombreTipoNotificacion(ptn.getNombreTipoNotificacion());
                    notificacionVOs.add(tnvo);
                }
            }
        } catch (Exception e) {
            log.error("Error al obtener tipo notificación: ", e);
        } finally {
            return notificacionVOs;
        }
    }
}
