package com.anaysa.converter;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.File;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

import com.anaysa.converter.document.DocumentConverter;
import com.anaysa.converter.image.ImageConverter;
import com.anaysa.converter.spreadsheet.SpreadsheetConverter;

public class ConverterGUIgeneral {
	
	 public static <T> void launch(FileConverter<T> converter) {
	        JFileChooser fileChooser = new JFileChooser();
	        fileChooser.setDialogTitle("Select a File");
	        fileChooser.setAcceptAllFileFilterUsed(false);
	        for (FileNameExtensionFilter filter : converter.getFileFilters()) {
	            fileChooser.addChoosableFileFilter(filter);
	        }

	        int result = fileChooser.showOpenDialog(null);
	        if (result == JFileChooser.APPROVE_OPTION) {
	            File selectedFile = fileChooser.getSelectedFile();
	            T generalFile = converter.fromFile(selectedFile);

	            JFrame frame = new JFrame("File Converter");
	            frame.setBackground(Color.decode("#DBEBFF"));
	            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

	            //___Conversion buttons___
	            JPanel buttonPanel = new JPanel(new GridBagLayout()); 
	            GridBagConstraints gbc = new GridBagConstraints();
	            gbc.insets = new Insets(10, 10, 10, 10);
	            gbc.gridx = 0; gbc.gridy = 0;

	            for (String format : converter.getSupportedFormats()) {
	                JButton btn = createStyledButton(format, selectedFile, converter, generalFile);
	                buttonPanel.add(btn, gbc);
	                gbc.gridy++;
	            }

	            // ___Only add preview if NOT an image___
	            String name = selectedFile.getName().toLowerCase();
	            if (!(name.endsWith(".png") || name.endsWith(".jpg") || name.endsWith(".jpeg") || name.endsWith(".webp"))) {
	                JTextArea textArea = new JTextArea(converter.toPlainText(generalFile));
	                textArea.setLineWrap(true);
	                textArea.setWrapStyleWord(true);
	                JScrollPane scrollPane = new JScrollPane(textArea);
	                frame.add(scrollPane, BorderLayout.CENTER);
	                frame.add(buttonPanel, BorderLayout.SOUTH);
	                frame.setSize(700, 500); 
	            } else {
	                buttonPanel.setBackground(Color.decode("#DBEBFF")); 
	                buttonPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

	                buttonPanel.removeAll();
	                buttonPanel.setLayout(new GridBagLayout());

	                GridBagConstraints gbc1 = new GridBagConstraints();
	                gbc1.insets = new Insets(10, 10, 10, 10);
	                gbc1.gridx = 0; gbc1.gridy = 0;

	                for (String format : converter.getSupportedFormats()) {
	                    JButton btn = createStyledButton(format, selectedFile, converter, generalFile);
	                    buttonPanel.add(btn, gbc1);
	                    gbc1.gridy++;
	                }

	                frame.getContentPane().removeAll();
	                frame.add(buttonPanel, BorderLayout.CENTER);

	                frame.pack();
	                frame.setMinimumSize(new Dimension(350, 250));
	            }

	            frame.setLocationRelativeTo(null);
	            frame.setVisible(true);
	        }
	    }

	    // Helper method to style buttons consistently
	    private static <T> JButton createStyledButton(
	            String format,
	            File selectedFile,
	            FileConverter<T> converter,
	            T generalFile) {

	        JButton btn = new JButton("Convert to " + format.toUpperCase());
	        btn.setPreferredSize(new Dimension(200, 40));

	        // Color scheme by converter type
	        if (converter instanceof DocumentConverter) {
	            btn.setBackground(Color.decode("#E6F7FF")); // light blue
	            btn.setForeground(Color.BLACK);
	        } else if (converter instanceof SpreadsheetConverter) {
	            btn.setBackground(Color.decode("#E8FBE8")); // light green
	            btn.setForeground(Color.BLACK);
	        } else if (converter instanceof ImageConverter) {
	            btn.setBackground(Color.decode("#FFF0F4")); // pastel pink
	            btn.setForeground(Color.BLACK);
	        }

	        // Ensure custom colors are visible
	        btn.setFocusPainted(false);
	        btn.setOpaque(true);
	        btn.setContentAreaFilled(true);

	        btn.addActionListener(e -> {
	            int dotIndex = selectedFile.getName().lastIndexOf(".");
	            String baseName = (dotIndex > 0)
	                    ? selectedFile.getName().substring(0, dotIndex)
	                    : selectedFile.getName();
	            File outputFile = new File(selectedFile.getParent(), baseName + "." + format);

	            converter.toFormat(generalFile, outputFile, format);

	            JOptionPane.showMessageDialog(null, "Saved as " + outputFile.getName());
	        });

	        return btn;
	    }
		       
	
}
