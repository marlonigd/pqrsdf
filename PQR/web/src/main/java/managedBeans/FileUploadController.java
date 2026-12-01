/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import co.com.microshif.negocio.PQRBO;
import co.com.microshif.VO.DocumentoPQRVO;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.context.FacesContext;
import org.primefaces.event.FileUploadEvent;

/**
 *
 * @author Administrador
 */
@ManagedBean
@RequestScoped
public class FileUploadController extends BaseBean  {

  
    public void handleFileUpload(FileUploadEvent event) {  
        PQRBO pqrBO = new PQRBO();
        DocumentoPQRVO documento = new DocumentoPQRVO();
        documento.setArchivo(event.getFile().getContents());
        documento.setNombreDocumento(event.getFile().getFileName());
        pqrBO.crearDocumentos(documento);
        FacesMessage msg = new FacesMessage("Succesful", event.getFile().getFileName() + " is uploaded.");  
        FacesContext.getCurrentInstance().addMessage(null, msg);  
    }  

    @Override
    public void limpiarFormulario() {
    }
     
}
