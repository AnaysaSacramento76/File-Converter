package com.anaysa.converter.spreadsheet;


import java.io.File;
import java.util.Arrays;
import java.util.List;
import javax.swing.filechooser.FileNameExtensionFilter;


import com.anaysa.converter.FileConverter;
import com.anaysa.converter.core.GeneralSpreadsheet;

public class SpreadsheetConverter implements FileConverter<GeneralSpreadsheet>{
	/*
	 * -> will convert the users spreadsheet into the general format of spreadsheets (table)
	 * -> saves this general file temporarily in General spreadsheet
	 */
	//private static GeneralSpreadsheet generalSheet;
	
	//interface methods implementation
	@Override
    public GeneralSpreadsheet fromFile(File file) {
        String name = file.getName().toLowerCase();
        if (name.endsWith(".csv")) return CSVconverter.fromCsv(file);
        if (name.endsWith(".xlsx")) return XLSXconverter.fromXlsx(file);
        throw new IllegalArgumentException("Unsupported spreadsheet type");
    }

    @Override
    public void toFormat(GeneralSpreadsheet sheet, File outputFile, String format) {
        switch (format.toLowerCase()) {
            case "csv": CSVconverter.toCsv(sheet, outputFile); break;
            case "xlsx": XLSXconverter.toXlsx(sheet, outputFile); break;
            default: throw new IllegalArgumentException("Unsupported format");
        }
    }

    @Override
    public String toPlainText(GeneralSpreadsheet sheet) {
        return sheet.toPlainText();
    }

    @Override
    public List<String> getSupportedFormats() {
        return Arrays.asList("csv", "xlsx");
    }

    @Override
    public List<FileNameExtensionFilter> getFileFilters() {
        return Arrays.asList(
            new FileNameExtensionFilter("CSV Files", "csv"),
            new FileNameExtensionFilter("Excel Files", "xlsx")
        );
    }
	

}
