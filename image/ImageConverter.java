package com.anaysa.converter.image;


import java.io.*;
import java.util.Arrays;
import java.util.List;

import javax.swing.filechooser.FileNameExtensionFilter;

import com.anaysa.converter.FileConverter;
import com.anaysa.converter.core.GeneralImage;

public class ImageConverter implements FileConverter<GeneralImage>{
	/*
	 * -> will convert the users spreadsheet into the general format of images (bit maps)
	 * -> saves this general file temporarily in General image
	 */
	
	
	//implementation of interface methods
	 @Override
	   public GeneralImage fromFile(File file) {
	        String name = file.getName().toLowerCase();
	        if (name.endsWith(".png")) return PNGconverter.fromPng(file);
	        if (name.endsWith(".jpeg") || name.endsWith(".jpg")) return JPEGconverter.fromJpeg(file);
	        if (name.endsWith(".webp")) return WEBPconverter.fromWebp(file);
	        throw new IllegalArgumentException("Unsupported image type");
	    }

	 @Override
	   public void toFormat(GeneralImage img, File outputFile, String format) {
	       switch (format.toLowerCase()) {
	           case "png": PNGconverter.toPng(img, outputFile); break;
	           case "jpeg": JPEGconverter.toJpeg(img, outputFile); break;
	           case "webp": WEBPconverter.toWebp(img, outputFile); break;
	           default: throw new IllegalArgumentException("Unsupported format");
	        }
	    }

	    @Override
	    public String toPlainText(GeneralImage img) {
	        return "Image: " + img.getWidth() + "x" + img.getHeight() + " pixels, format=" + img.getFormat();
	    }

	    @Override
	    public List<String> getSupportedFormats() {
	        return Arrays.asList("png", "jpeg", "webp");
	    }

	    @Override
	    public List<FileNameExtensionFilter> getFileFilters() {
	        return Arrays.asList(
	            new FileNameExtensionFilter("PNG Images", "png"),
	            new FileNameExtensionFilter("JPEG Images", "jpeg", "jpg"),
	            new FileNameExtensionFilter("WebP Images", "webp")
	        );
	    }
	    	 
}
