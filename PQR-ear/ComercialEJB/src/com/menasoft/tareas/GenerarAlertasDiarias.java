/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.tareas;

import com.menasoft.negocio.PQRBeanRemote;
import com.menasoft.VO.CalcularAlertasVO;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ejb.Timeout;
import javax.ejb.Timer;
import javax.ejb.TimerService;
import org.apache.log4j.Logger;
import org.jboss.ejb3.annotation.RemoteBinding;

/**
 *
 * @author USUARIO
 */
@Stateless
@RemoteBinding(jndiBinding = "GenerarAlertasDiarias/remote")
public class GenerarAlertasDiarias implements GenerarAlertasDiariasLocal, GenerarAlertasDiariasRemote {

    static Logger log = Logger.getLogger(GenerarAlertasDiarias.class);
    
    @Resource
    TimerService timerService;
    
     /** Hora de ejecución: 23 horas */  
    private static final int START_HOUR = 00;  
  
    /** Minutos de ejecución: 0 minutos */  
    private static final int START_MINUTES = 10;  
      
    /** Segundos de ejecución: 00  */  
    private static final int START_SECONDS = 0;  
      
    /** Intervalo de la ejecución: 1440 = 24 horas */  
    private static final int INTERVAL_IN_MINUTES = 1440;  
    @EJB
    private PQRBeanRemote beanRemote;
    /** 
     * Levanta el servicio  
     */  
    @Override
    public void startUpTimer() {  
  
        log.info("startUpTimer - alarm scheduler service is active.");  
          
        shutDownTimer();  
          
        Calendar initialExpiration = Calendar.getInstance();  
        initialExpiration.set(Calendar.HOUR_OF_DAY, START_HOUR );  
        initialExpiration.set(Calendar.MINUTE, START_MINUTES);  
        initialExpiration.set(Calendar.SECOND, START_SECONDS);  
          
        long intervalDuration = new Integer(INTERVAL_IN_MINUTES).longValue()*60*1000;  
          
        log.info("startUpTimer - create new timer service at \""+initialExpiration.getTime()+"\", with \""+intervalDuration+"\" interval in milis.");  
        timerService.createTimer(initialExpiration.getTime(),intervalDuration,null);  
          
    }  
      
    /** 
     * Para el servicio  
     */  
    @Override
    public void shutDownTimer() {  
        Collection<Timer> timers = timerService.getTimers();  
        log.info("shutDownTimer - existing timers? " + timers);  
        if (timers != null)  
        {  
            for (Iterator iterator = timers.iterator(); iterator.hasNext();) {  
                Timer t = (Timer) iterator.next();  
                t.cancel();  
                log.info("shutDownTimer - timer \""+t+"\" canceled.");  
            }  
        }  
    }  
      
    /** 
     *  método callback que se invocará al terminar el intervalo definido 
     */  
    @Timeout  
    public void execute(Timer timer)  
    {  
        log.info("executing - " + timer.getInfo());  
        List<CalcularAlertasVO> calcularAlertasVOs = beanRemote.actualizarAlertas();
        if(calcularAlertasVOs!=null && !calcularAlertasVOs.isEmpty()){
            for(CalcularAlertasVO cavo : calcularAlertasVOs){
                log.info(cavo.getProceso()+" - "+cavo.getRespuesta()+" - "+cavo.getDiasFaltantes());
            }
        }
                
        // TODO: implementar la lógica del proceso de alarmas.  
    }  

}
