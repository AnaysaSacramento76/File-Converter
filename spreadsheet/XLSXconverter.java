package com.anaysa.converter.spreadsheet;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.anaysa.converter.core.GeneralSpreadsheet;

public class XLSXconverter extends SpreadsheetConverter{
	/*
	 * -> will get the general spreadsheet from core to convert it to xlsx
	 * -> will save the converted xlsx document
	 */
	
	//--------------Converter helpers----------------------------------
	public static GeneralSpreadsheet fromXlsx(File file) {
	    List<List<String>> rows = new ArrayList<>();
	    try (FileInputStream fis = new FileInputStream(file);
	         Workbook workbook = WorkbookFactory.create(fis)) {
	        Sheet sheet = workbook.getSheetAt(0);
	        for (Row row : sheet) {
	            List<String> cellValues = new ArrayList<>();
	            for (Cell cell : row) {
	                cellValues.add(cell.toString());
	            }
	            rows.add(cellValues);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return new GeneralSpreadsheet(rows);
	}
	
	
	public static void toXlsx(GeneralSpreadsheet sheet, File outputFile) {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet excelSheet = workbook.createSheet("Sheet1");
            int rowIndex = 0;
            for (List<String> rowData : sheet.getRows()) {
                Row row = excelSheet.createRow(rowIndex++);
                int colIndex = 0;
                for (String value : rowData) {
                    Cell cell = row.createCell(colIndex++);
                    cell.setCellValue(value);
                }
            }
            try (FileOutputStream fos = new FileOutputStream(outputFile)) {
                workbook.write(fos);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
