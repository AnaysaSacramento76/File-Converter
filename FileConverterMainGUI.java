package com.anaysa.converter;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.*;
import javax.swing.border.Border;

import com.anaysa.converter.document.DocumentConverter;
import com.anaysa.converter.spreadsheet.SpreadsheetConverter;
import com.anaysa.converter.image.ImageConverter;

public class FileConverterMainGUI {
	
	 public static void main(String[] args) {
		 SwingUtilities.invokeLater(() -> {
			 JFrame frame = new JFrame("File Converter Hub");
		     frame.setSize(500, 400);
		     frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		     frame.setLocationRelativeTo(null); // center on screen
		     frame.setLayout(new BorderLayout());

		     //____Text panel (top)____
		     JPanel tPanel = new JPanel(new FlowLayout());
		     tPanel.setBackground(Color.decode("#DBEBFF")); // light blue
		     JLabel descriptionLabel = new JLabel("<html><h1>Welcome to the file converter app</h1>"
		                 + "<p>Choose below what type of document you would like to convert:</p>"
	                        +"</html>"
		             );
		     tPanel.add(descriptionLabel);

		     //____Buttons____
		     JButton docBtn = new JButton("<html><h4>Documents</h4></html>");
		     JButton sheetBtn = new JButton("Spreadsheets");
		     JButton imgBtn = new JButton("Images");

		     //____Round button corner___
		     Border rounded = new RoundedBorderGUI(15);
		     docBtn.setBorder(rounded);
		     sheetBtn.setBorder(rounded);
		     imgBtn.setBorder(rounded);
		     
		     //___Force same width___
		     int buttonWidth = 150;   
		     int buttonHeight = 40;   
		     Dimension buttonSize = new Dimension(buttonWidth, buttonHeight);
		     
		     //___Set button colors___
		     docBtn.setBackground(Color.decode("#E7D0B7")); //light orange
		     docBtn.setForeground(Color.BLACK);

		     sheetBtn.setBackground(Color.decode("#CBF9D9")); //light green
		     sheetBtn.setForeground(Color.BLACK);

		     imgBtn.setBackground(Color.decode("#FFF0F4")); //light pink
		     imgBtn.setForeground(Color.BLACK);

		     //___Make the outline clean___
		     docBtn.setFocusPainted(false);
		     sheetBtn.setFocusPainted(false);
		     imgBtn.setFocusPainted(false);

		     docBtn.setPreferredSize(buttonSize);
		     sheetBtn.setPreferredSize(buttonSize);
		     imgBtn.setPreferredSize(buttonSize);

		     //___Button panel (center)___
		     JPanel bPanel = new JPanel(new GridBagLayout());
		     bPanel.setBackground(Color.decode("#DBEBFF"));

		     GridBagConstraints gbc = new GridBagConstraints();
		     gbc.insets = new Insets(10, 10, 10, 10);
		     gbc.gridx = 0; gbc.gridy = 0;
		     bPanel.add(docBtn, gbc);
		     gbc.gridy = 1;
		     bPanel.add(sheetBtn, gbc);
		     gbc.gridy = 2;
		     bPanel.add(imgBtn, gbc);

		     //___Add panels to frame___
		     frame.add(tPanel, BorderLayout.NORTH);
		     frame.add(bPanel, BorderLayout.CENTER);

		     frame.setVisible(true);

	         docBtn.addActionListener(e -> ConverterGUIgeneral.launch(new DocumentConverter()));
	         sheetBtn.addActionListener(e -> ConverterGUIgeneral.launch(new SpreadsheetConverter()));
	         imgBtn.addActionListener(e -> ConverterGUIgeneral.launch(new ImageConverter()));
	        });
	    }
	 	 
}

