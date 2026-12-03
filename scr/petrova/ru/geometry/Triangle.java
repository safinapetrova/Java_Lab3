package ru.petrova.geometry;

public class Triangle extends Shape {
    private Point a, b, c;

    public Triangle(Point a, Point b, Point c) {
        super("Треугольник");
        setA(a);
        setB(b);
        setC(c);
    }

    public Point getA() { return a; }
    public Point getB() { return b; }
    public Point getC() { return c; }

    public void setA(Point a) {
        if (a == null) throw new IllegalArgumentException("Точка A не может быть null");
        this.a = a;
    }

    public void setB(Point b) {
        if (b == null) throw new IllegalArgumentException("Точка B не может быть null");
        this.b = b;
    }

    public void setC(Point c) {
        if (c == null) throw new IllegalArgumentException("Точка C не может быть null");
        this.c = c;
    }

    @Override
    public double getArea() {
        return Math.abs(
                a.getX() * (b.getY() - c.getY()) +
                        b.getX() * (c.getY() - a.getY()) +
                        c.getX() * (a.getY() - b.getY())
        ) / 2.0;
    }

    @Override
    public String toString() {
        return super.toString() + ", вершины A=" + a + ", B=" + b + ", C=" + c;
    }
}
