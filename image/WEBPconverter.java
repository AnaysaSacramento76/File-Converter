package com.anaysa.converter.image;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import javax.imageio.ImageIO;

import org.apache.commons.io.output.ByteArrayOutputStream;

import com.anaysa.converter.core.GeneralImage;

public class WEBPconverter extends ImageConverter {

	// WebP -> GeneralImage
    public static GeneralImage fromWebp(File file) {
        try {
            // Requires WebP ImageIO plugin 
            BufferedImage buffered = ImageIO.read(file);
            
            if (buffered == null) {
                throw new IllegalArgumentException("Could not read WebP image: " + file.getName());
            }
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(buffered, "webp", baos);
            return new GeneralImage(buffered.getWidth(), buffered.getHeight(), "webp", baos.toByteArray());
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    // GeneralImage -> WebP
    public static void toWebp(GeneralImage img, File outputFile) {
        try (FileOutputStream fos = new FileOutputStream(outputFile)) {
            fos.write(img.getData());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
