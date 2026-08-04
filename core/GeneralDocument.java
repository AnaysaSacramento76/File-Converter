package com.anaysa.converter.core;
import java.util.List;



public class GeneralDocument {
	private  String plainText;           // universal raw text
    private  List<Paragraph> paragraphs; // formatting-aware units

    public GeneralDocument(String plainText, List<Paragraph> paragraphs) {
        this.plainText = plainText;
        this.paragraphs = paragraphs;
    }

    // Always available raw text
    public String getPlainText() {
        return plainText;
    }

    // Formatting-aware content
    public List<Paragraph> getParagraphs() {
        return paragraphs;
    }

    // Convenience: rebuild plain text from paragraphs if needed
    public String rebuildPlainText() {
        StringBuilder sb = new StringBuilder();
        for (Paragraph p : paragraphs) {
            sb.append(p.getText()).append(System.lineSeparator());      
}
        return sb.toString();
}}
