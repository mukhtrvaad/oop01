package geometry;

public class CircleTest {
    public static void main(String[] args) {
        Circle c1 = new Circle();
        Circle c2 = new Circle(1, 1, 2);

        System.out.println("c1 area: " + c1.getArea());
        System.out.println("c2 perimeter: " + c2.getPerimeter());

        System.out.println("c1 contains point (0.5,0.5): " + c1.contains(0.5, 0.5));
        System.out.println("c1 contains c2: " + c1.contains(c2));
        System.out.println("c1 overlaps c2: " + c1.overlaps(c2));
    }
}
