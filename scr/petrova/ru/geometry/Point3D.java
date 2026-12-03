package ru.petrova.geometry;

// Задание 3.5: трехмерная точка
public class Point3D extends Point {
    private double z;

    // Конструктор без параметров (требуется преподавателем)
    public Point3D() {
        this(0, 0, 0);
    }

    public Point3D(double x, double y, double z) {
        super(x, y);
        this.z = z;
    }

    public double getZ() { return z; }
    public void setZ(double z) { this.z = z; }

    @Override
    public String toString() {
        return "{" + formatNumber(getX()) + ";" + formatNumber(getY()) + ";" + formatNumber(z) + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Point3D point3D = (Point3D) o;
        return Double.compare(point3D.z, z) == 0;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + Double.hashCode(z);
    }

    // Задание 8.4: клонирование через конструктор — надёжнее, чем super.clone()
    @Override
    public Point3D clone() {
        return new Point3D(getX(), getY(), z);
    }
}
