package geometry;

public class Circle {

    private double x;
    private double y;
    private double radius;

    public Circle() {
        this.x = 0;
        this.y = 0;
        this.radius = 1;
    }

    public Circle(double x, double y, double radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getRadius() { return radius; }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    public boolean contains(double px, double py) {
        double dx = px - x;
        double dy = py - y;
        return dx * dx + dy * dy <= radius * radius;
    }

    public boolean contains(Circle c) {
        double distance = Math.sqrt((c.x - x)*(c.x - x) + (c.y - y)*(c.y - y));
        return distance + c.radius <= radius;
    }

    public boolean overlaps(Circle c) {
        double distance = Math.sqrt((c.x - x)*(c.x - x) + (c.y - y)*(c.y - y));
        return distance < radius + c.radius && distance > Math.abs(radius - c.radius);
    }
}
