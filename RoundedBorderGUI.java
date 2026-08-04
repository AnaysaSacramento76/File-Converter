package com.anaysa.converter;

import javax.swing.border.Border;
import java.awt.*;

public class RoundedBorderGUI implements Border{
	 private int radius;
	    RoundedBorderGUI(int radius) {
	        this.radius = radius;
	    }
	    public Insets getBorderInsets(Component c) {
	        return new Insets(radius, radius, radius, radius);
	    }
	    public boolean isBorderOpaque() {
	        return false;
	    }
	    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
	        g.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
	    }
}
