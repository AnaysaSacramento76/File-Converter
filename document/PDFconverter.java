package com.anaysa.converter.document;


import com.anaysa.converter.core.GeneralDocument;
import com.anaysa.converter.core.Paragraph;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.text.PDFTextStripper;

public class PDFconverter extends DocumentConverter {
	/*
	 * -> will get the general document from core to convert it to pdf
	 * -> will save the converted pdf document
	 */
	public static GeneralDocument fromPdf(File file) {
        StringBuilder plainText = new StringBuilder();
        List<Paragraph> paragraphs = new ArrayList<>();

        try (PDDocument document = PDDocument.load(file)) {
            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(document);
            plainText.append(text);

            for (String line : text.split("\n")) {
                paragraphs.add(new Paragraph(line, false, false, 12));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new GeneralDocument(plainText.toString(), paragraphs);
    }
	
	public static void toPdf(GeneralDocument doc, File outputFile) {
	
	        try (PDDocument pdfDoc = new PDDocument()) {
	            PDPage page = new PDPage();
	            pdfDoc.addPage(page);

	            PDPageContentStream contentStream = new PDPageContentStream(pdfDoc, page);
	            contentStream.beginText();
	            contentStream.setLeading(14.5f);
	            contentStream.newLineAtOffset(50, 700);

	            for (Paragraph p : doc.getParagraphs()) {
	                // Apply basic formatting
	                if (p.isBold()) {
	                    contentStream.setFont(PDType1Font.HELVETICA_BOLD, (float) (p.getFontSize() > 0 ? p.getFontSize() : 12));
	                } else if (p.isItalic()) {
	                    contentStream.setFont(PDType1Font.HELVETICA_OBLIQUE, (float) (p.getFontSize() > 0 ? p.getFontSize() : 12));
	                } else {
	                    contentStream.setFont(PDType1Font.HELVETICA, (float) (p.getFontSize() > 0 ? p.getFontSize() : 12));
	                }
	                contentStream.showText(p.getText());
	                contentStream.newLine();
	            }

	            contentStream.endText();
	            contentStream.close();
	            pdfDoc.save(outputFile);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
    
   
}
