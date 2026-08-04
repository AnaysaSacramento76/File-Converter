package com.anaysa.converter.document;
import com.anaysa.converter.core.Paragraph;
import com.anaysa.converter.core.GeneralDocument;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TXTconverter extends DocumentConverter{
	/*
	 * -> will get the general document from core to convert it to txt
	 * -> will save the converted txt document
	 */
	
	// TXT -> GeneralDocument
    public static GeneralDocument fromTxt(File file) {
        StringBuilder plainText = new StringBuilder();
        List<Paragraph> paragraphs = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                plainText.append(line).append("\n");
                paragraphs.add(new Paragraph(line, false, false, 12));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new GeneralDocument(plainText.toString(), paragraphs);
    }
    
	public static void toTxt(GeneralDocument doc, File outputFile) {
		 
		        try (FileWriter writer = new FileWriter(outputFile)) {
		            for (Paragraph p : doc.getParagraphs()) {
		                writer.write(p.getText() + System.lineSeparator());
		            }
		        } catch (IOException e) {
		            e.printStackTrace();
		        }
		    }
}
