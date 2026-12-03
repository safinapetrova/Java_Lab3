package ru.petrova.geometry;

public class Rectangle extends Shape {
    private Point topLeft;
    private double width;
    private double height;

    public Rectangle(Point topLeft, double width, double height) {
        super("Прямоугольник");
        setTopLeft(topLeft);
        setWidth(width);
        setHeight(height);
    }

    public Point getTopLeft() { return topLeft; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }

    public void setTopLeft(Point topLeft) {
        if (topLeft == null) throw new IllegalArgumentException("Точка не может быть null");
        this.topLeft = topLeft;
    }

    public void setWidth(double width) {
        if (width <= 0) throw new IllegalArgumentException("Ширина должна быть положительной");
        this.width = width;
    }

    public void setHeight(double height) {
        if (height <= 0) throw new IllegalArgumentException("Высота должна быть положительной");
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public String toString() {
        return super.toString() + ", точка " + topLeft + ", размеры " + width + "x" + height;
    }
}
