package geometry;

public class RectangleTest {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(0, 0, 4, 2);
        Rectangle r2 = new Rectangle(1, 0, 2, 1);
        Rectangle r3 = new Rectangle(5, 0, 2, 2);

        System.out.println("r1 area: " + r1.getArea());
        System.out.println("r1 perimeter: " + r1.getPerimeter());

        System.out.println("r1 contains point (1,0): " + r1.contains(1, 0));
        System.out.println("r1 contains point (3,0): " + r1.contains(3, 0));

        System.out.println("r1 contains r2: " + r1.contains(r2));
        System.out.println("r1 contains r3: " + r1.contains(r3));

        System.out.println("r1 overlaps r2: " + r1.overlaps(r2));
        System.out.println("r1 overlaps r3: " + r1.overlaps(r3));
    }
}
