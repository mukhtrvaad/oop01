package geometry;

public class TriangleTest {
    public static void main(String[] args) {
        Triangle t1 = new Triangle();
        Triangle t2 = new Triangle(new Point(0,0), new Point(1,0), new Point(0,1));

        System.out.println("t1 perimeter: " + t1.getPerimeter());
        System.out.println("t1 area: " + t1.getArea());

        Point p = new Point(1,1);
        System.out.println("t1 contains point (1,1): " + t1.contains(p));
        System.out.println("t1 contains t2: " + t1.contains(t2));
        System.out.println("t1 overlaps t2: " + t1.overlaps(t2));
    }
}
