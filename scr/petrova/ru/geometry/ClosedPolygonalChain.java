package ru.petrova.geometry;

public class ClosedPolygonalChain extends PolygonalChain {

    public ClosedPolygonalChain() {
        super();
    }

    @Override
    public double getLength() {
        double len = super.getLength();
        if (points.size() >= 2) {
            len += dist(points.get(points.size() - 1), points.get(0));
        }
        return len;
    }

    @Override
    public String toString() {
        return "Замкнутая " + super.toString();
    }
}
