/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.reportes;

import co.com.microshif.negocio.PQRBO;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.faces.context.FacesContext;
import javax.servlet.ServletContext;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import org.apache.log4j.Logger;
import org.apache.xmlgraphics.util.io.Base64EncodeStream;

/**
 *
 * @author diegof
 */
public class GeneraReportes {

    static Logger log = Logger.getLogger(PQRBO.class);
    private static String imagenLogo = "//WEB-INF//logo_edited.jpg";

    /**
     * metodo que genera un objeto ByteArrayInputStream del reporte en
     * formatoPdf, sin datasource, unicamente con parametros y a partir del
     * nombre del reporte en formato jasper
     *
     * @param nombreReporte
     * @param parametros
     * @return
     */
    public InputStream generarReportePdfconParametros(String nombreReporte, Map<String, Object> parametros) {

        JRBeanCollectionDataSource datasource = null;
        List listaDatos = new ArrayList<Object>();
        datasource = new JRBeanCollectionDataSource(listaDatos);

        InputStream logo = ((ServletContext) FacesContext.getCurrentInstance().getExternalContext().getContext()).getResourceAsStream(imagenLogo);
        InputStream repIs = ((ServletContext) FacesContext.getCurrentInstance().getExternalContext().getContext()).getResourceAsStream(nombreReporte);

        parametros.put("IMAGEN_LOGO", logo);

        JasperPrint jasperPrint = null;
        try {
            jasperPrint = JasperFillManager.fillReport(repIs, parametros, datasource);
            log.info("Generó objeto JasperPrint");
        } catch (JRException ex) {
            log.error(ex.getMessage(), ex);
        }

        InputStream s = null;
        try {
            s = new ByteArrayInputStream(JasperExportManager.exportReportToPdf(jasperPrint));
            log.info("Generó objeto ByteArrayInputStream");
        } catch (JRException ex) {
            log.error(ex.getMessage(), ex);
        }
        log.info("A retornar objeto ByteArrayInputStream");
        return s;

    }

    /**
     * Método que genera el reporte recibido como parámetro y devuelve el código
     * HTML de éste
     *
     * @param nombreReporte Nombre del reporte a generar
     * @param parametros Parámetros con los que se llenará el reporte
     * @return Versión HTML del reporte obtenido
     */
    public String generarReporteHtmlConParametros(String nombreReporte, Map<String, Object> parametros) {
        String respuestaHTML = null;
        try {
            JRBeanCollectionDataSource datasource = null;
            List listaDatos = new ArrayList<Object>();
            datasource = new JRBeanCollectionDataSource(listaDatos);

            InputStream logo = ((ServletContext) FacesContext.getCurrentInstance().getExternalContext().getContext()).getResourceAsStream(imagenLogo);
            InputStream repIs = ((ServletContext) FacesContext.getCurrentInstance().getExternalContext().getContext()).getResourceAsStream(nombreReporte);
            JasperPrint jasperPrint =null;
            parametros.put("IMAGEN_LOGO", logo);
            try{
            jasperPrint = JasperFillManager.fillReport(repIs, parametros, datasource);
            } catch (JRException ex) {
                log.error("Error en reporte " +ex.getMessage());

            }
            if(null == jasperPrint){
                log.error("No se pudo generar el reporte " + nombreReporte);
                return null;
            }
            
            //Se configura el objeto para generar el reporte HTML
            JRHtmlExporter reporteHTML = new JRHtmlExporter();
            //Se crea el arreglo de bytes en el que se guardará el reporte HTML
            ByteArrayOutputStream arregloByteHtml= new ByteArrayOutputStream();
            //Se establecen los parámetros de generación:
            //1. Se asigna el reporte generado
            reporteHTML.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
            //2. Se asigna el arreglo de bytes donde se guardará el reporte en
            //código HTML
            reporteHTML.setParameter(JRExporterParameter.OUTPUT_STREAM, arregloByteHtml);
            
            //Se genera el reporte HTML
            reporteHTML.exportReport();
            
            if(arregloByteHtml.size() > 0){
                //Se obtiene el código HTML con el reporte
                respuestaHTML = crearStringImagen(arregloByteHtml.toByteArray());
            }

        } catch (Exception e) {
            log.error("No se pudo generar el reporte " + nombreReporte, e);
        } finally {
            return respuestaHTML;
        }
    }
    
    
    private String crearStringImagen(byte[] imagen) {
        String respuesta = "";
        try {
            ByteArrayOutputStream x = new ByteArrayOutputStream();
            x.write(imagen);
            
            ByteArrayOutputStream baout = new ByteArrayOutputStream(x.size() * 2);
            Base64EncodeStream base64 = new Base64EncodeStream(baout,true);
            try {
                        base64.write(x.toByteArray());
                        base64.close();
                } catch (IOException e) {
                        log.error("Error GenerarReportes.crearImagen",e);
                }
            
            //respuesta = String.format("<img src=\"data:image/png;base64,%s\" />", new String(baout.toByteArray()));
            respuesta = String.format("%s", new String(baout.toByteArray()));
            
        } catch (IOException ex) {
            
        }finally {
            //return forHTML(respuesta);
            return respuesta;
        }
    }
    
    
}
