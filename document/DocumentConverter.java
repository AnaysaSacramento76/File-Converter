package com.anaysa.converter.document;

import com.anaysa.converter.FileConverter;
import com.anaysa.converter.core.GeneralDocument;



import java.util.Arrays;
import java.util.List;
import java.io.*;
import javax.swing.filechooser.FileNameExtensionFilter;


public class DocumentConverter implements FileConverter<GeneralDocument> {
	/*
	 * -> will convert the users document into the general format of documents (text & metadata)
	 */

    //___Interface methods___

    @Override
    public GeneralDocument fromFile(File file) {
        String name = file.getName().toLowerCase();
        if (name.endsWith(".pdf")) return PDFconverter.fromPdf(file);
        if (name.endsWith(".docx")) return DOCXconverter.fromDocx(file);
        if (name.endsWith(".txt")) return TXTconverter.fromTxt(file);
        throw new IllegalArgumentException("Unsupported document type");
    }

    @Override
    public void toFormat(GeneralDocument doc, File outputFile, String format) {
        switch (format.toLowerCase()) {
            case "pdf": PDFconverter.toPdf(doc, outputFile); break;
            case "docx": DOCXconverter.toDocx(doc, outputFile); break;
            case "txt": TXTconverter.toTxt(doc, outputFile); break;
            default: throw new IllegalArgumentException("Unsupported format");
        }
    }

    @Override
    public String toPlainText(GeneralDocument doc) {
        return doc.getPlainText();
    }

    @Override
    public List<String> getSupportedFormats() {
        return Arrays.asList("pdf", "docx", "txt");
    }

    @Override
    public List<FileNameExtensionFilter> getFileFilters() {
        return Arrays.asList(
            new FileNameExtensionFilter("PDF Documents", "pdf"),
            new FileNameExtensionFilter("Word Documents", "docx"),
            new FileNameExtensionFilter("Text Files", "txt")
        );
    }

    
}	

	

