package com.anaysa.converter.document;

import com.anaysa.converter.core.GeneralDocument;
import com.anaysa.converter.core.Paragraph;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;

public class DOCXconverter extends DocumentConverter {
	/*
	 * -> will get the general document from core to convert it to docx
	 * -> will save the converted docx document
	 */
	
	public static GeneralDocument fromDocx(File file) {
        StringBuilder plainText = new StringBuilder();
        List<Paragraph> paragraphs = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(file);
             XWPFDocument doc = new XWPFDocument(fis)) {
            for (XWPFParagraph p : doc.getParagraphs()) {
                String text = p.getText();
                plainText.append(text).append("\n");

                boolean bold = p.getRuns().stream().anyMatch(run -> run.isBold());
                boolean italic = p.getRuns().stream().anyMatch(run -> run.isItalic());
                double fontSize = p.getRuns().isEmpty() ? 12 : p.getRuns().get(0).getFontSizeAsDouble();

                paragraphs.add(new Paragraph(text, bold, italic, fontSize));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new GeneralDocument(plainText.toString(), paragraphs);
    }

	
	 public static void toDocx(GeneralDocument doc, File outputFile) {
		        try (XWPFDocument document = new XWPFDocument()) {
		            for (Paragraph p : doc.getParagraphs()) {
		                XWPFParagraph paragraph = document.createParagraph();
		                XWPFRun run = paragraph.createRun();
		                run.setText(p.getText());
		                run.setBold(p.isBold());
		                run.setItalic(p.isItalic());
		                if (p.getFontSize() > 0) {
		                    run.setFontSize(p.getFontSize());
		                }
		            }
		            try (FileOutputStream out = new FileOutputStream(outputFile)) {
		                document.write(out);
		            }
		        } catch (IOException e) {
		            e.printStackTrace();
		        }
		    }
}
