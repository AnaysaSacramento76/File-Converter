package com.anaysa.converter.image;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import javax.imageio.ImageIO;

import com.anaysa.converter.core.GeneralImage;

public class JPEGconverter extends ImageConverter {
	/*
	 * -> will get the general spreadsheet from core to convert it to jpeg
	 * -> will save the converted jpeg document
	 */
	
	// JPEG -> GeneralImage
    public static GeneralImage fromJpeg(File file) {
        try {
            BufferedImage buffered = ImageIO.read(file);
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(buffered, "jpeg", baos);
            return new GeneralImage(buffered.getWidth(), buffered.getHeight(), "jpeg", baos.toByteArray());
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    // GeneralImage -> JPEG
    public static void toJpeg(GeneralImage img, File outputFile) {
        try (FileOutputStream fos = new FileOutputStream(outputFile)) {
            fos.write(img.getData());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
