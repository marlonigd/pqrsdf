/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.microshif.managedBeans;

import java.io.ByteArrayInputStream;
import org.apache.tomcat.util.codec.binary.Base64;
import org.primefaces.context.RequestContext;
import org.primefaces.model.DefaultStreamedContent;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Salvador Limones
 */
public class EscanerBean extends BaseBean {

    private String datosImagen;
    private DefaultStreamedContent archivoPdfImagen;
    private List<String> partesArchivo;

    //-------------------------------------------------------O
    //Método constructor
    //-------------------------------------------------------O
    public EscanerBean() {
        datosImagen = null;
        archivoPdfImagen = null;
    }

    //-------------------------------------------------------O
    //Métodos privados
    //-------------------------------------------------------O
    /**
     * Método que re-arma el PDF en un byte[].
     * 
     * Se arma un byte[] con los datos del PDF a partir del List<String>
     * que contiene las partes de éste.
     * 
     * @return Indicador de éxito o error en las operaciones del flujo
     */
    private DefaultStreamedContent armarPDF() {
        //Se inicia en nulo el objeto a retornar
        DefaultStreamedContent archivoPdf = null;
        try {
            if (!partesArchivo.isEmpty()) {
                //1. Si hay partes, se crea el List con los Byte que conformarán
                //todo el archivo PDF
                List<Byte> listaBytes = new ArrayList<Byte>();
                for (String string : partesArchivo) {
                    //1.1 Cada String en el List<String> se decodifica con Base64
                    //para obtener un byte[]
                    byte[] bloqueDatos = Base64.decodeBase64(string);
                    for (int i = 0; i < bloqueDatos.length; i++) {
                        //1.1.1 El byte[] obtenido se recorre para poner cada
                        //uno de sus elementos en el List<Byte> que contendrá
                        //la información del PDF re-armado
                        byte b = bloqueDatos[i];
                        listaBytes.add(new Byte(b));
                    }
                }

                //2. Se crea y llena el byte[] que contendrá toda la información del PDF
                byte[] datosArchivo = new byte[listaBytes.size()];
                int contador = 0;
                for (Byte b : listaBytes) {
                    datosArchivo[contador] = b.byteValue();
                    contador++;
                }

                //3. Se limpia la lista de imágenes para que no se acumulen en caso
                //de que el usuario vuelva a abrir el appler de escanéo.
                partesArchivo.clear();
                partesArchivo = new ArrayList<String>();

                //4. Se crea el objeto que permitirá al usuario descargar el PDF creado
                archivoPdf = new DefaultStreamedContent(new ByteArrayInputStream(datosArchivo), "application/pdf", "Escaniao.pdf");
            }
        } catch (Exception e) {
        } finally {
            //5. Se retorna el objeto para que el usuario pueda descargar el PDF
            return archivoPdf;
        }
    }

    //-------------------------------------------------------O
    //Métodos públicos
    //-------------------------------------------------------O
    /**
     * Método que toma lo datos de la parte y los almacena para luego re-armar
     * el PDF y enviarlo a la base de datos como un byte[].
     * 
     * Si el List donde se guardarán las partes no ha sido creado, se crea. Luego,
     * se va adhiriendo cada String recibido.
     * 
     */
    public void guardarParte() {
        if (partesArchivo == null) {
            partesArchivo = new ArrayList<String>();
        }
        //Se adhieren los datos de la parte al arreglo de partes
        partesArchivo.add(datosImagen);        
        //Se indica en una variable del contexto que la parte ya se
        //ha guardado, y que por lo tanto se puede solicitar la siguiente
        //al applet o que ya se llamar al método terminaEscaneo() para que
        //re-arme el PDF
        RequestContext context = RequestContext.getCurrentInstance();
        context.addCallbackParam("parteGuardada", "true");
    }

    /**
     * Método que llama al método que armará al PDF e indicará a la pantalla
     * si se puede descargar el archivo creado.
     */
    public void terminaEscaneo() {
        //Si hay partes en el List<String>
        if (null != partesArchivo && !partesArchivo.isEmpty()) {
            //Se llama al método que armará el PDF y creará el DefaultStreamedContent
            //para que este pueda ser descargado
            archivoPdfImagen = armarPDF();
            //Si se pudo crear el DefaultStreamedContent, entonces se indica a la
            //página que puede ejecutar el clic para que sea descargado
            if (null != archivoPdfImagen) {
                RequestContext context = RequestContext.getCurrentInstance();
                context.addCallbackParam("archivoEscanerGenerado", true);
            }
        }
    }

    //-------------------------------------------------------O
    //Métodos GET y SET para los atributos de la clase
    //-------------------------------------------------------O
    public String getDatosImagen() {
        return datosImagen;
    }

    public void setDatosImagen(String datosImagen) {
        this.datosImagen = datosImagen;
    }

    public DefaultStreamedContent getArchivoPdfImagen() {
        return archivoPdfImagen;
    }

    public void setArchivoPdfImagen(DefaultStreamedContent archivoPdfImagen) {
        this.archivoPdfImagen = archivoPdfImagen;
    }
}
