package ru.petrova.geometry;

public class Square extends Shape {
    private Point topLeft;
    private double side;

    public Square(Point topLeft, double side) {
        super("Квадрат");
        setTopLeft(topLeft);
        setSide(side);
    }

    public Point getTopLeft() { return topLeft; }
    public double getSide() { return side; }

    public void setTopLeft(Point topLeft) {
        if (topLeft == null) throw new IllegalArgumentException("Точка не может быть null");
        this.topLeft = topLeft;
    }

    public void setSide(double side) {
        if (side <= 0) throw new IllegalArgumentException("Сторона должна быть положительной");
        this.side = side;
    }

    @Override
    public double getArea() {
        return side * side;
    }

    public PolygonalChain getPolygonalChain() {
        ClosedPolygonalChain chain = new ClosedPolygonalChain();
        double x = topLeft.getX();
        double y = topLeft.getY();
        chain.add(new Point(x, y));
        chain.add(new Point(x + side, y));
        chain.add(new Point(x + side, y - side));
        chain.add(new Point(x, y - side));
        return chain;
    }

    @Override
    public String toString() {
        return super.toString() + ", точка " + topLeft + ", сторона " + side;
    }
}
