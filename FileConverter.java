package com.anaysa.converter;

import java.io.File;
import java.util.List;

import javax.swing.filechooser.FileNameExtensionFilter;

public interface FileConverter<T> {
	// Load a file into a general representation
    T fromFile(File file);

    // Save the general representation back into a specific format
    void toFormat(T generalFile, File outputFile, String format);

    // Return a plain text preview (for GUI display)
    String toPlainText(T generalFile);

    // Provide supported formats (for buttons to choose the conversion)
    List<String> getSupportedFormats();

    // Provide file filters (for JFileChooser)
    List<FileNameExtensionFilter> getFileFilters();
}
