package com.anaysa.converter.image;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import javax.imageio.ImageIO;

import org.apache.commons.io.output.ByteArrayOutputStream;

import com.anaysa.converter.core.GeneralImage;

public class PNGconverter {
	/*
	 * -> will get the general spreadsheet from core to convert it to png
	 * -> will save the converted png document
	 */
	
	// PNG -> GeneralImage
    public static GeneralImage fromPng(File file) {
        try {
            BufferedImage buffered = ImageIO.read(file);
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(buffered, "png", baos);
            return new GeneralImage(buffered.getWidth(), buffered.getHeight(), "png", baos.toByteArray());
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    // GeneralImage -> PNG
    public static void toPng(GeneralImage img, File outputFile) {
        try (FileOutputStream fos = new FileOutputStream(outputFile)) {
            fos.write(img.getData());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
