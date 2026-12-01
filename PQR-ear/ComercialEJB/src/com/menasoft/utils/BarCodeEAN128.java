/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.menasoft.utils;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;
import org.apache.avalon.framework.configuration.Configuration;
import org.apache.avalon.framework.configuration.ConfigurationException;
import org.apache.avalon.framework.configuration.DefaultConfigurationBuilder;
import org.apache.log4j.Logger;
import org.krysalis.barcode4j.BarcodeException;
import org.krysalis.barcode4j.BarcodeGenerator;
import org.krysalis.barcode4j.BarcodeUtil;
import org.krysalis.barcode4j.output.bitmap.BitmapCanvasProvider;
import org.xml.sax.SAXException;

/**
 * Genera la Imagen del Codigo de Barras Requerido para los pagos de 
 * servicios de Colombia.
 * @author Guacasoft 1
 */
public class BarCodeEAN128 {

    static Logger log = Logger.getLogger(BarCodeEAN128.class);
    /**
     * Contiene el XML de configuracion para barcode4j para EAN 128
     */
    private static String configura = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"
            + "<barcode>\n"
            + "    <ean-128>\n"
            + "        <height>15mm</height>\n"
            + "        <module-width>0.21mm</module-width>\n"
            + "        <check-digit-marker>_</check-digit-marker>\n"
            + "        <group-separator>*</group-separator>\n"
            + "        <template>(415)n12+cd(8020)n-14(3900)n-14(96)n8</template>\n"
            + "        <quiet-zone enabled=\"true\">10mw</quiet-zone>\n"
            + "        <human-readable>\n"
            + "            <placement>bottom</placement>\n"
            + "            <font-name>Helvetica</font-name>\n"
            + "            <font-size>6pt</font-size>\n"
            + "            <omit-brackets>false</omit-brackets>\n"
            + "        </human-readable>\n"
            + "    </ean-128>\n"
            + "</barcode>";

    /**
     * Genera e Código de barras para el reporte EAN
     *
     * @param msg: Contiene la información del Código de barras
     * @return Imagen del codigo de barras de acuerdo al msg
     */
    public static Image generarEAN128(String msg) {
        Image img = null;
        try {
            BarcodeUtil util = BarcodeUtil.getInstance();
            DefaultConfigurationBuilder builder = new DefaultConfigurationBuilder();
            InputStream is = new ByteArrayInputStream(configura.getBytes());
            Configuration cfg = builder.build(is); 
            BarcodeGenerator ean128 = util.createBarcodeGenerator(cfg);
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            BitmapCanvasProvider provider = new BitmapCanvasProvider(
                    out, "image/x-png", 300, BufferedImage.TYPE_BYTE_GRAY, true, 0);
            ean128.generateBarcode(provider, msg);
            provider.finish();
            byte[] outByte = out.toByteArray();
            InputStream bais = new ByteArrayInputStream(outByte);
            img = ImageIO.read(bais);
        } catch (SAXException | IOException | ConfigurationException | BarcodeException e) {
            log.error("Error al generar codigo de barras", e);
        } finally {
            return img;
        }
    }

    public static byte[] generarByteEAN128(String msg) {
        byte[] img = null;
        try {
            BarcodeUtil util = BarcodeUtil.getInstance();
            DefaultConfigurationBuilder builder = new DefaultConfigurationBuilder();
            InputStream is = new ByteArrayInputStream(configura.getBytes());
            Configuration cfg = builder.build(is);
            BarcodeGenerator ean128 = util.createBarcodeGenerator(cfg);
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            BitmapCanvasProvider provider = new BitmapCanvasProvider(
                    out, "image/x-png", 300, BufferedImage.TYPE_BYTE_GRAY, true, 0);
            ean128.generateBarcode(provider, msg);
            provider.finish();
            byte[] outByte = out.toByteArray();
            img = outByte;
        } catch (SAXException | IOException | ConfigurationException | BarcodeException e) {
            log.error("Error al generar codigo de barras", e);
        } finally {
            return img;
        }
    }
}
