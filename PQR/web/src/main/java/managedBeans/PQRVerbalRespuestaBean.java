/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import co.com.microshif.VO.PQRRespuestaVO;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;

/**
 *
 * @author USUARIO
 */
@ManagedBean
@RequestScoped
public class PQRVerbalRespuestaBean extends BaseBean {

    /**
     * Creates a new instance of PQRVerbalRespuestaBean
     */
    private PQRRespuestaVO pQRRespuestaVO;
    
    @Override
    public void limpiarFormulario() {
    }

    public void setpQRRespuestaVO(PQRRespuestaVO pQRRespuestaVO) {
        this.pQRRespuestaVO = pQRRespuestaVO;
    }
    
    public PQRVerbalRespuestaBean() {
        this.pQRRespuestaVO = new PQRRespuestaVO();
    }

    public PQRRespuestaVO getpQRRespuestaVO() {
        return pQRRespuestaVO;
    }
}
