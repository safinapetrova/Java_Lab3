package ru.petrova.geometry;

public abstract class Shape {
    protected String name;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    public abstract double getArea();

    @Override
    public String toString() {
        return name + ", площадь " + String.format("%.2f", getArea());
    }
}
