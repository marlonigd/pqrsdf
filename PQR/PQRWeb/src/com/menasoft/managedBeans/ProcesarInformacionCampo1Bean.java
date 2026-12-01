/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

//import co.com.microshift.VO.ProcesarInformacionCampo1VO;
import co.com.microshif.VO.ProcesarInformacionCampo1VO;
import java.io.Serializable;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

/**
 *
 * @author HOME
 */
@ManagedBean
@SessionScoped
public class ProcesarInformacionCampo1Bean implements Serializable {

    /**
     * Creates a new instance of ProcesarInformacionCampo1Bean
     */
    private ProcesarInformacionCampo1VO procesarInformacionCampo1VO;

    public ProcesarInformacionCampo1Bean() {
        //procesarInformacionCampo1VO = new ProcesarInformacionCampo1VO();
    }

    public ProcesarInformacionCampo1VO getProcesarInformacionCampo1VO() {
        return procesarInformacionCampo1VO;
    }

    public void setProcesarInformacionCampo1VO(ProcesarInformacionCampo1VO procesarInformacionCampo1VO) {
        this.procesarInformacionCampo1VO = procesarInformacionCampo1VO;
    }
}
