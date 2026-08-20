package com.example.figure;

public class Rectangle implements Figure {
    private double lenght;
    private double width;
    private String fillColor;
    private String borderColor;

    public Rectangle(double lenght, double width, String fillColor, String borderColor) {
        this.lenght = lenght;
        this.width = width;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }
    @Override
    public double getPerimeter() {
        return 2 * (lenght + width);
    }
    @Override
    public double getArea() {
        return lenght * width;
    }
    @Override
    public String getFillColor() {
        return fillColor;
    }
    @Override
    public String getBorderColor() {
        return borderColor;
    }
}
