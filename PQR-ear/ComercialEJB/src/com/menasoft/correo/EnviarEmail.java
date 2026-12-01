/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.correo;

/**
 *
 * @author Administrador
 */
import com.menasoft.utils.PropertiesReader;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;
import javax.activation.FileTypeMap;
import org.apache.log4j.Logger;

public class EnviarEmail {

    public static String host = PropertiesReader.getEmailProperty("mail.host");//Suponiendo que el servidor SMTPsea la propia máquina
    public static String from = PropertiesReader.getEmailProperty("mail.fromAddressUsuarios");

    /**
     * Acción que valida el envio del correo con archivo adjunto
     *
     * @param para
     * @param mensaje
     * @param adjunto
     * @return
     */
    public static boolean enviar(String para, String mensaje, byte[] adjunto) {
        if (host != null && !"".equals(host.trim())) {
            Properties prop = new Properties();
            prop.put("mail.smtp.host", host);
            /*Esta línea es la que indica al API que debe autenticarse*/
            prop.put("mail.smtp.auth", PropertiesReader.getEmailProperty("mail.smtp.auth"));

            try {

                SMTPAuthentication auth = new SMTPAuthentication();
                Session session = Session.getInstance(prop, auth);
                Message msg = getMessage(session, from, para, mensaje, adjunto);
                System.out.println("Enviando ...");
                Transport.send(msg);

                System.out.println("Mensaje enviado!");
                return true;
            } catch (Exception e) {

                ExceptionManager.ManageException(e);
                return false;

            }
        }
        return true;
    }

    /**
     * Acción que valida el envio del correo sin archivo adjunto
     *
     * @param para
     * @param mensaje
     * @return
     */
    public static boolean enviar(String para, String mensaje) {
        if (host != null && !"".equals(host.trim())) {
            Properties prop = new Properties();
            prop.put("mail.smtp.host", host);
            prop.put("mail.smtp.port" , "25");
            /*Esta línea es la que indica al API que debe autenticarse*/
            prop.put("mail.smtp.auth", PropertiesReader.getEmailProperty("mail.smtp.auth"));

            try {

                SMTPAuthentication auth = new SMTPAuthentication();
                Session session = Session.getInstance(prop, auth);
                Message msg = getMessage(session, from, para, mensaje, null);
                System.out.println("Enviando ...");
                Transport.send(msg);

                System.out.println("Mensaje enviado!");
                return true;
            } catch (Exception e) {

                ExceptionManager.ManageException(e);
                return false;

            }
        }
        return true;
    }

    /**
     * Acción que envia correo con Subject
     *
     * @param para
     * @param subject
     * @param mensaje
     * @return
     */
    public static boolean enviarConSubject(String desde, String para, String subject, String mensaje) {
        if (host != null && !"".equals(host.trim())) {
            Properties prop = new Properties();
            prop.put("mail.smtp.host", host);
            /*Esta línea es la que indica al API que debe autenticarse*/
            prop.put("mail.smtp.auth", PropertiesReader.getEmailProperty("mail.smtp.auth"));
            try {

                SMTPAuthentication auth = new SMTPAuthentication();
                Session session = Session.getInstance(prop, auth);
                Message msg = getMessage(session, desde, para, subject, mensaje, null, null);
                System.out.println("Enviando ...");
                Transport.send(msg);

                System.out.println("Mensaje enviado!");
                return true;
            } catch (Exception e) {

                ExceptionManager.ManageException(e);
                return false;

            }
        }
        return true;
    }

    /**
     * Acción que envia correo con Subject y adjunto
     *
     * @param para
     * @param subject
     * @param mensaje
     * @return
     */
    public static boolean enviarConSubject(String desde, String para, String subject, String mensaje, byte[] adjunto, String nombreAdjunto) {
        if (host != null && !"".equals(host.trim())) {
            Properties prop = new Properties();
            prop.put("mail.smtp.host", host);
            /*Esta línea es la que indica al API que debe autenticarse*/
            prop.put("mail.smtp.auth", PropertiesReader.getEmailProperty("mail.smtp.auth"));
            try {

                SMTPAuthentication auth = new SMTPAuthentication();
                Session session = Session.getInstance(prop, auth);
                Message msg = getMessage(session, desde, para, subject, mensaje, adjunto, nombreAdjunto);
                System.out.println("Enviando ...");
                Transport.send(msg);

                System.out.println("Mensaje enviado!");
                return true;
            } catch (Exception e) {

                ExceptionManager.ManageException(e);
                return false;

            }
        }
        return true;
    }

    public static File byteArrayToFile(byte[] contenido, String nombre) throws FileNotFoundException, IOException {

        BufferedOutputStream bos = null;
        File theFile = new File(nombre);

        try {
            FileOutputStream fos = new FileOutputStream(theFile);
            bos = new BufferedOutputStream(fos);
            bos.write(contenido);
        } finally {
            if (bos != null) {
                try {
                    //flush and close the BufferedOutputStream
                    bos.flush();
                    bos.close();
                } catch (Exception e) {
                }
            }
        }
        return theFile;
    }

    /**
     * Captura el mensaje del correo
     *
     * @param session
     * @param from
     * @param to
     * @param mensaje
     * @return
     */
    private static MimeMessage getMessage(Session session, String from, String to, String mensaje, byte[] adjunto) throws Exception {
        try {

            MimeMessage msg = new MimeMessage(session);
            //msg.
            msg.addRecipient(Message.RecipientType.TO, new InternetAddress(to));
            msg.setFrom(new InternetAddress(from, PropertiesReader.getEmailProperty("mail.personal.sender")));
            msg.setSubject(PropertiesReader.getEmailProperty("mail.subject"));
            MimeBodyPart cuerpoCorreo = new MimeBodyPart();
            cuerpoCorreo.setText(mensaje, PropertiesReader.getEmailProperty("mail.charset"), PropertiesReader.getEmailProperty("mail.typeMessage"));
            MimeMultipart multipart = new MimeMultipart();
            if (adjunto != null) {
                MimeBodyPart adjuntoCorreo = new MimeBodyPart();
                File f = new File("Tmp.pdf");
                //f.write(adjunto);
                adjuntoCorreo.attachFile(f);

                multipart.addBodyPart(adjuntoCorreo);
            }

            multipart.addBodyPart(cuerpoCorreo);
            msg.setContent(multipart);
            msg.saveChanges();
            return msg;

        } catch (java.io.UnsupportedEncodingException ex) {
            ExceptionManager.ManageException(ex);
            return null;

        } catch (MessagingException ex) {

            ExceptionManager.ManageException(ex);
            return null;

        }

    }

    /**
     * Captura el mensaje con el subject
     *
     * @param session
     * @param from
     * @param to
     * @param subject
     * @param mensaje
     * @param adjunto
     * @return
     * @throws Exception
     */
    private static MimeMessage getMessage(Session session, String from, String to, String subject, String mensaje, byte[] adjunto, String nombreArchivo) throws Exception {
        try {

            MimeMessage msg = new MimeMessage(session);
            //msg.
            msg.addRecipient(Message.RecipientType.TO, new InternetAddress(to));
            msg.setFrom(new InternetAddress(from, PropertiesReader.getEmailProperty("mail.personal.sender")));
            msg.setSubject(subject);
            //msg.setText(mensaje, PropertiesReader.getValueProperty("mail.charset"),  PropertiesReader.getValueProperty("mail.typeMessage"));
            MimeBodyPart cuerpoCorreo = new MimeBodyPart();
            cuerpoCorreo.setText(mensaje, PropertiesReader.getEmailProperty("mail.charset"), PropertiesReader.getEmailProperty("mail.typeMessage"));
            MimeMultipart multipart = new MimeMultipart();
            if (adjunto != null) {
                MimeBodyPart adjuntoCorreo = new MimeBodyPart();
                File fichero = byteArrayToFile(adjunto, nombreArchivo);
                adjuntoCorreo.attachFile(fichero);
                multipart.addBodyPart(adjuntoCorreo);
            }

            multipart.addBodyPart(cuerpoCorreo);
            msg.setContent(multipart);
            msg.saveChanges();
            return msg;

        } catch (java.io.UnsupportedEncodingException ex) {
            ExceptionManager.ManageException(ex);
            return null;

        } catch (MessagingException ex) {

            ExceptionManager.ManageException(ex);
            return null;

        }

    }
}

/**
 * Clase que autentica el password
 * <b> Autor: U.T. Interfactory </b>
 */
class SMTPAuthentication extends javax.mail.Authenticator {

    static Logger log = Logger.getLogger(SMTPAuthentication.class);

    /**
     * Captura el usuario el password y autentica
     *
     * @return
     */
    public PasswordAuthentication getPasswordAuthentication() {
        String username = PropertiesReader.getEmailProperty("mail.server.user");
        String password = PropertiesReader.getEmailProperty("mail.server.password");
        return new PasswordAuthentication(username, password);
    }
}

/**
 * Clase que genera la excepcion
 * <b> Autor: U.T. Interfactory </b>
 */
class ExceptionManager {

    /**
     * Manage Exception
     *
     * @param e
     */
    public static void ManageException(Exception e) {
        System.out.println("Se ha producido una exception");
        System.out.println(e.getMessage());
        e.printStackTrace(System.out);
    }
}
