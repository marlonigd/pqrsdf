/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.utils;

/**
 *
 * @author Administrador
 */
import java.net.URL;
import java.util.Properties;

/**
 * Clase del PropertyUtils
 * <b> Autor: U.T. Interfactory </b>
 */
public class PropertiesReader {

    public static String getFacturaProperty(String key) {
        Properties properties = new Properties();
        try {

            ClassLoader cl = Thread.currentThread().getContextClassLoader();
            URL url = cl.getResource("factura.properties");
            properties.load(url.openStream());
            return properties.getProperty(key);
        } catch (Exception e) {
            return "";
        }
    }

    public static String getEmailProperty(String key) {
        Properties properties = new Properties();
        try {

            ClassLoader cl = Thread.currentThread().getContextClassLoader();
            URL url = cl.getResource("mail.properties");
            properties.load(url.openStream());
            return properties.getProperty(key);
        } catch (Exception e) {
            return "";
        }
    }

    public static String getValueProjectProperty(String key) {
        Properties properties = new Properties();
        try {

            ClassLoader cl = Thread.currentThread().getContextClassLoader();
            URL url = cl.getResource("project.properties");
            properties.load(url.openStream());
            return properties.getProperty(key);
        } catch (Exception e) {
            return "";
        }
    }

    public static String getValueAACProperty(String key) {
        Properties properties = new Properties();
        try {

            ClassLoader cl = Thread.currentThread().getContextClassLoader();
            URL url = cl.getResource("aac.properties");
            properties.load(url.openStream());
            return properties.getProperty(key);
        } catch (Exception e) {
            return "";
        }
    }

    public static String getDefaultProperty(String key) {
        Properties properties = new Properties();
        try {

            ClassLoader cl = Thread.currentThread().getContextClassLoader();
            URL url = cl.getResource("default.properties");
            properties.load(url.openStream());
            return properties.getProperty(key);
        } catch (Exception e) {
            return "";
        }
    }
}
