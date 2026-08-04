package com.anaysa.converter.core;

public class Paragraph {
	 	private String text;
	    private boolean bold;
	    private boolean italic;
	    private double fontSize;

	    public Paragraph(String text, boolean bold, boolean italic, double fontSize) {
	        this.text = text;
	        this.bold = bold;
	        this.italic = italic;
	        this.fontSize = fontSize;
	    }

	    public String getText() { return text; }
	    public boolean isBold() { return bold; }
	    public boolean isItalic() { return italic; }
	    public double getFontSize() { return fontSize; }
}
