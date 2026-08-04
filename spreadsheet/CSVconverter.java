package com.anaysa.converter.spreadsheet;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.anaysa.converter.core.GeneralSpreadsheet;

public class CSVconverter extends SpreadsheetConverter{
	/*
	 * -> will get the general spreadsheet from core to convert it to csv
	 * -> will save the converted csv document
	 */
	
	
	public static GeneralSpreadsheet fromCsv(File file) {
	    List<List<String>> rows = new ArrayList<>();
	    try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
	        String line;
	        while ((line = reader.readLine()) != null) {
	            String[] values = line.split(","); // simple split, can be improved with CSV parser
	            rows.add(Arrays.asList(values));
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return new GeneralSpreadsheet(rows);
	}
	
	
	public static void toCsv(GeneralSpreadsheet sheet, File outputFile) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile))) {
            for (List<String> row : sheet.getRows()) {
                writer.println(String.join(",", row));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
