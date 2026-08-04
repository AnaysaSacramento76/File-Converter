package com.anaysa.converter.core;

import java.util.List;

public class GeneralSpreadsheet {
	private List<List<String>> rows;

    public GeneralSpreadsheet(List<List<String>> rows) {
        this.rows = rows;
    }

    public List<List<String>> getRows() {
        return rows;
    }

    public String toPlainText() {
        StringBuilder sb = new StringBuilder();
        for (List<String> row : rows) {
            sb.append(String.join(",", row)).append("\n");
        }
        return sb.toString();
    }
}
