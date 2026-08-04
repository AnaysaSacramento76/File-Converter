package com.anaysa.converter.core;

public class GeneralImage {
	private int width;
    private int height;
    private String format;
    private byte[] data; // raw image bytes

    public GeneralImage(int width, int height, String format, byte[] data) {
        this.width = width;
        this.height = height;
        this.format = format;
        this.data = data;
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public String getFormat() { return format; }
    public byte[] getData() { return data; }
}

