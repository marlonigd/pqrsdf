/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import co.com.microshif.negocio.PQRBO;
import co.com.microshif.VO.ClaseVO;
import co.com.microshif.VO.EstadoOperacionVO;
import co.com.microshif.VO.MinutaVO;
import co.com.microshif.VO.TipoMinutaVO;
import co.com.microshif.VO.TipoPqrVO;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;


/**
 *
 * @author diegof
 */
@ManagedBean
@javax.faces.bean.SessionScoped
public class EditarMinutaBean extends BaseBean implements Serializable {

    private String cadenaMinuta;
    private PQRBO pqrBO;
    private MinutaVO minutaVO;
    private List<MinutaVO> listaMinutaVO;
    private List<TipoMinutaVO> listaTipoMinuta;
    private List<SelectItem> selectMinutas;
    private List<ClaseVO> listaClases;
    private List<SelectItem> selectClases;
    private List<SelectItem> selectTipoMinuta;
    private Integer codigoClaseSel;
    private boolean mostrarNuevaMinuta;
    private Integer codigoMinuta;
    private Integer codigoTipoMinuta;
    private String observaciones;
    private boolean mostrarPanelOpcionMinutas;
    private boolean hayMinutasParaMostrar;
    private EstadoOperacionVO estadoOperacionVO;

    /**
     * Creates a new instance of EditarMinutaBean
     */
    public EditarMinutaBean() {

        pqrBO = new PQRBO();
        listaClases = new ArrayList<ClaseVO>();
        listaTipoMinuta = new ArrayList<TipoMinutaVO>();
        listaMinutaVO = new ArrayList<MinutaVO>();
        selectClases = new ArrayList<SelectItem>();
        selectMinutas = new ArrayList<SelectItem>();
        selectTipoMinuta = new ArrayList<SelectItem>();
        //Se obtienen la lista de clases
        listaClases = pqrBO.obtenerClases();
        listaTipoMinuta = pqrBO.obtenerListaTipoMinuta();
        for (ClaseVO claseVO : listaClases) {
            selectClases.add(new SelectItem(claseVO.getCodigo(), claseVO.getClase()));
        }

        for (TipoMinutaVO tipoMinutaVO : listaTipoMinuta) {
            selectTipoMinuta.add(new SelectItem(tipoMinutaVO.getIdTipoMinuta(), tipoMinutaVO.getNombreTipoMinuta()));
        }

        registrarBean("editarMinutaBean");
    }

    /**
     * captura el evento del cambio del combo de clase
     *
     * @param e
     */
    public void cambioClase(ValueChangeEvent e) {
        if (e != null && e.getNewValue() != null && !"".equals(e.getNewValue().toString())) {
            this.codigoClaseSel = Integer.parseInt(e.getNewValue().toString());
        }
    }

    private void llenarComboMinutas() {
        listaMinutaVO = pqrBO.obtenerListaMinutasPorClase(codigoClaseSel);
    }

    public void cambioMinuta(ValueChangeEvent e) {
        if (e != null && e.getNewValue() != null && !"".equals(e.getNewValue().toString())) {
            this.codigoMinuta = Integer.parseInt(e.getNewValue().toString());
                this.cargarMinuta();
           }
    }

    private void cargarMinuta() {
        if (this.codigoMinuta.equals("-1")) {
        } else {
            minutaVO = pqrBO.obtenerMinutaPorCodigo(codigoMinuta);
        }

    }

    public void accionNuevaMinuta() {
        this.mostrarPanelOpcionMinutas = !mostrarPanelOpcionMinutas;
    }

  

    public void guardar() {
        String mensaje = "";
        minutaVO = new MinutaVO();
        minutaVO.setCuerpoMinuta(cadenaMinuta);
        minutaVO.setObservacionMinuta(observaciones);
        ClaseVO claseVO = new ClaseVO();
        TipoMinutaVO tipoMinutaVO = new TipoMinutaVO();
        claseVO.setCodigo(codigoClaseSel);
        tipoMinutaVO.setIdTipoMinuta(codigoTipoMinuta);
        minutaVO.setTipoMinutaVO(tipoMinutaVO);
        minutaVO.setClaseVO(claseVO);

        estadoOperacionVO = pqrBO.guardarMinuta(minutaVO);

        if (estadoOperacionVO != null && estadoOperacionVO.getCodigoResultado() == 1) {
            mensaje = estadoOperacionVO.getMensaje();
            FacesContext.getCurrentInstance().addMessage("mensajeGeneral", new FacesMessage(FacesMessage.SEVERITY_INFO, mensaje, null));
        } else {
            mensaje = estadoOperacionVO.getMensaje();
            FacesContext.getCurrentInstance().addMessage("mensajeGeneral", new FacesMessage(FacesMessage.SEVERITY_ERROR, mensaje, null));
        }
        this.limpiar();
    }

    private void limpiar() {
        this.cadenaMinuta=new String();
        this.codigoClaseSel=-1;
        this.codigoTipoMinuta=-1;
        this.observaciones=new String();
        this.mostrarNuevaMinuta=false;
        this.mostrarPanelOpcionMinutas=false;
    }

    public void cancelar() {
        limpiar();
    }
    
    public void buscarMinutas(){
        listaMinutaVO = pqrBO.obtenerListaMinutasPorClase(codigoClaseSel);
        System.out.println("minutas"+listaMinutaVO.size());
        if(listaMinutaVO!=null && listaMinutaVO.size()>0){
            this.hayMinutasParaMostrar=true;
            for (MinutaVO minutaVO1 : listaMinutaVO) {
                selectMinutas.add(new SelectItem(minutaVO1.getIdMinuta(),""+minutaVO1.getIdMinuta()));
            }
        }
    }

    public String getCadenaMinuta() {
        return cadenaMinuta;
    }

    public void setCadenaMinuta(String cadenaMinuta) {
        this.cadenaMinuta = cadenaMinuta;
    }

    public MinutaVO getMinutaVO() {
        return minutaVO;
    }

    public void setMinutaVO(MinutaVO minutaVO) {
        this.minutaVO = minutaVO;
    }

    public List<MinutaVO> getListaMinutaVO() {
        return listaMinutaVO;
    }

    public void setListaMinutaVO(List<MinutaVO> listaMinutaVO) {
        this.listaMinutaVO = listaMinutaVO;
    }

    public List<SelectItem> getSelectMinutas() {
        return selectMinutas;
    }

    public void setSelectMinutas(List<SelectItem> selectMinutas) {
        this.selectMinutas = selectMinutas;
    }

    public List<SelectItem> getSelectClases() {
        return selectClases;
    }

    public void setSelectClases(List<SelectItem> selectClases) {
        this.selectClases = selectClases;
    }

    public Integer getCodigoClaseSel() {
        return codigoClaseSel;
    }

    public void setCodigoClaseSel(Integer codigoClaseSel) {
        this.codigoClaseSel = codigoClaseSel;
    }

    public Integer getCodigoMinuta() {
        return codigoMinuta;
    }

    public void setCodigoMinuta(Integer codigoMinuta) {
        this.codigoMinuta = codigoMinuta;
    }

    public boolean isMostrarNuevaMinuta() {
        return mostrarNuevaMinuta;
    }

    public void setMostrarNuevaMinuta(boolean mostrarNuevaMinuta) {
        this.mostrarNuevaMinuta = mostrarNuevaMinuta;
    }

    public Integer getCodigoTipoMinuta() {
        return codigoTipoMinuta;
    }

    public void setCodigoTipoMinuta(Integer codigoTipoMinuta) {
        this.codigoTipoMinuta = codigoTipoMinuta;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public boolean isMostrarPanelOpcionMinutas() {
        return mostrarPanelOpcionMinutas;
    }

    public void setMostrarPanelOpcionMinutas(boolean mostrarPanelOpcionMinutas) {
        this.mostrarPanelOpcionMinutas = mostrarPanelOpcionMinutas;
    }

    public boolean isHayMinutasParaMostrar() {
        return hayMinutasParaMostrar;
    }

    public void setHayMinutasParaMostrar(boolean hayMinutasParaMostrar) {
        this.hayMinutasParaMostrar = hayMinutasParaMostrar;
    }

    public List<SelectItem> getSelectTipoMinuta() {
        return selectTipoMinuta;
    }

    public void setSelectTipoMinuta(List<SelectItem> selectTipoMinuta) {
        this.selectTipoMinuta = selectTipoMinuta;
    }
}
