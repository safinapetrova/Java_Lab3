package ru.petrova.geometry;

import java.util.ArrayList;
import java.util.List;

public class PolygonalChain {
    protected final List<Point> points = new ArrayList<>();

    public PolygonalChain() {
    }

    public void add(Point p) {
        if (p == null) throw new IllegalArgumentException("Точка не может быть null");
        points.add(p);
    }

    public List<Point> getPoints() {
        return new ArrayList<>(points);
    }

    public int size() {
        return points.size();
    }

    protected static double dist(Point a, Point b) {
        double dx = b.getX() - a.getX();
        double dy = b.getY() - a.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    public double getLength() {
        double len = 0;
        for (int i = 1; i < points.size(); i++) {
            len += dist(points.get(i - 1), points.get(i));
        }
        return len;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Ломаная: ");
        for (int i = 0; i < points.size(); i++) {
            if (i > 0) sb.append(" -> ");
            sb.append(points.get(i));
        }
        sb.append(", длина = ").append(String.format("%.2f", getLength()));
        return sb.toString();
    }
}
