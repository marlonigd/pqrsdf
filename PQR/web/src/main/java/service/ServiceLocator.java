/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package co.com.microshif.service;



import co.com.microshif.negocio.PQRBeanRemote;
import co.com.microshif.util.PropertiesReader;
import java.io.Serializable;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

/**
 *
 * @author Diana Silva
 */
public class ServiceLocator implements Serializable{

    private Context contexto;
    private Properties props = new Properties();

    public ServiceLocator(){
        PropertiesReader pr = new PropertiesReader("co.com.microshif.util.recursos");
        String maquina = pr.getProperty("maquina");
        props.put(Context.INITIAL_CONTEXT_FACTORY,"org.jnp.interfaces.NamingContextFactory");
        props.put(Context.PROVIDER_URL, maquina);
        try {
            contexto = new InitialContext(props);

        } catch (NamingException ex) {
            Logger.getLogger(ServiceLocator.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public PQRBeanRemote getEjbPQRBeanRemote(){
        PQRBeanRemote remoto =null;
        PropertiesReader pr = new PropertiesReader("co.com.microshif.util.recursos");
        String PQRBean = pr.getProperty("PQRBean");
        try {
            remoto = (PQRBeanRemote) contexto.lookup(PQRBean);
        } catch (NamingException ex) {
            Logger.getLogger(ServiceLocator.class.getName()).log(Level.SEVERE, null, ex);
        }
        return remoto;
    }
    
   /* public RegistroVademecumBeanRemote getEjbRegistroVademacumRemoto(){
        RegistroVademecumBeanRemote remoto =null;
        PropertiesReader pr = new PropertiesReader("co.gov.invima.util.recursos");
        String ConsultasBeanEJB = pr.getProperty("RegistroVademecumBeanEJB");
        try {
            remoto = (RegistroVademecumBeanRemote) contexto.lookup(ConsultasBeanEJB);
        } catch (NamingException ex) {
            Logger.getLogger(ServiceLocator.class.getName()).log(Level.SEVERE, null, ex);
        }
        return remoto;
    }*/
}
