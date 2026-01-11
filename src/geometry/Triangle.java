package geometry;

public class Triangle {

    private Point p1;
    private Point p2;
    private Point p3;

    public Triangle() {
        this.p1 = new Point(0, 0);
        this.p2 = new Point(1, 1);
        this.p3 = new Point(2, 5);
    }

    public Triangle(Point p1, Point p2, Point p3) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }

    public Point getP1() { return p1; }
    public Point getP2() { return p2; }
    public Point getP3() { return p3; }

    public void setP1(Point p1) { this.p1 = p1; }
    public void setP2(Point p2) { this.p2 = p2; }
    public void setP3(Point p3) { this.p3 = p3; }

    private double distance(Point a, Point b) {
        return a.distance(b);
    }

    public double getPerimeter() {
        return distance(p1, p2) + distance(p2, p3) + distance(p3, p1);
    }

    public double getArea() {
        double x1 = p1.getX(), y1 = p1.getY();
        double x2 = p2.getX(), y2 = p2.getY();
        double x3 = p3.getX(), y3 = p3.getY();
        return Math.abs((x1*(y2-y3) + x2*(y3-y1) + x3*(y1-y2)) / 2.0);
    }

    public boolean contains(Point p) {
        double A = getArea();
        Triangle t1 = new Triangle(p, p2, p3);
        Triangle t2 = new Triangle(p1, p, p3);
        Triangle t3 = new Triangle(p1, p2, p);
        double sum = t1.getArea() + t2.getArea() + t3.getArea();
        return Math.abs(sum - A) < 1e-6; // tolerance
    }

    public boolean contains(Triangle t) {
        return contains(t.getP1()) && contains(t.getP2()) && contains(t.getP3());
    }

    public boolean overlaps(Triangle t) {
        return contains(t.getP1()) || contains(t.getP2()) || contains(t.getP3()) ||
                t.contains(this.p1) || t.contains(this.p2) || t.contains(this.p3);
    }
}