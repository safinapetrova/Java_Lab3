package ru.petrova.geometry;

public class Circle extends Shape {
    private Point center;
    private double radius;

    public Circle(Point center, double radius) {
        super("Круг");
        setCenter(center);
        setRadius(radius);
    }

    public Point getCenter() { return center; }
    public double getRadius() { return radius; }

    public void setCenter(Point center) {
        if (center == null) throw new IllegalArgumentException("Центр не может быть null");
        this.center = center;
    }

    public void setRadius(double radius) {
        if (radius <= 0) throw new IllegalArgumentException("Радиус должен быть положительным");
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return super.toString() + ", центр " + center + ", радиус " + radius;
    }
}
