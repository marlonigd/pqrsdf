/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import co.com.microshif.VO.ProcesarInformacionCampoAnexosVO;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

/**
 *
 * @author HOME
 */
@ManagedBean
@SessionScoped
public class ProcesarInformacionCampoAnexosBean implements Serializable {

    /**
     * Creates a new instance of ProcesarInformacionCampoAnexos
     */
    private List<ProcesarInformacionCampoAnexosVO> listaProcesarInformacionCampoAnexosVO;

    public ProcesarInformacionCampoAnexosBean() {
        this.listaProcesarInformacionCampoAnexosVO = new ArrayList<ProcesarInformacionCampoAnexosVO>();
        this.listarArchivosAnexos();
    }

    private void listarArchivosAnexos() {
        ProcesarInformacionCampoAnexosVO vo = null;
        for (int i = 0; i < 3; i++) {
            vo = new ProcesarInformacionCampoAnexosVO();
            vo.setFechaArchivo(new Date());
            vo.setNombreArchivo("Archivo" + i + ".algo");
            this.listaProcesarInformacionCampoAnexosVO.add(vo);
        }
    }

    public List<ProcesarInformacionCampoAnexosVO> getListaProcesarInformacionCampoAnexosVO() {
        return listaProcesarInformacionCampoAnexosVO;
    }

    public void setListaProcesarInformacionCampoAnexosVO(List<ProcesarInformacionCampoAnexosVO> listaProcesarInformacionCampoAnexosVO) {
        this.listaProcesarInformacionCampoAnexosVO = listaProcesarInformacionCampoAnexosVO;
    }
}
