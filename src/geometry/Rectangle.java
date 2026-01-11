package geometry;

public class Rectangle {
    private double x;      // центр X
    private double y;      // центр Y
    private double width;
    private double height;

    public Rectangle() {
        this.x = 0;
        this.y = 0;
        this.width = 1;
        this.height = 1;
    }

    public Rectangle(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getArea() {
        return width * height;
    }

    public double getPerimeter() {
        return 2 * (width + height);
    }

    public boolean contains(double px, double py) {
        double left = x - width / 2;
        double right = x + width / 2;
        double bottom = y - height / 2;
        double top = y + height / 2;
        return px >= left && px <= right && py >= bottom && py <= top;
    }

    public boolean contains(Rectangle r) {
        double left = x - width / 2;
        double right = x + width / 2;
        double bottom = y - height / 2;
        double top = y + height / 2;

        double rLeft = r.getX() - r.getWidth() / 2;
        double rRight = r.getX() + r.getWidth() / 2;
        double rBottom = r.getY() - r.getHeight() / 2;
        double rTop = r.getY() + r.getHeight() / 2;

        return rLeft >= left && rRight <= right && rBottom >= bottom && rTop <= top;
    }

    public boolean overlaps(Rectangle r) {
        double left = x - width / 2;
        double right = x + width / 2;
        double bottom = y - height / 2;
        double top = y + height / 2;

        double rLeft = r.getX() - r.getWidth() / 2;
        double rRight = r.getX() + r.getWidth() / 2;
        double rBottom = r.getY() - r.getHeight() / 2;
        double rTop = r.getY() + r.getHeight() / 2;

        if (right < rLeft || left > rRight || top < rBottom || bottom > rTop) {
            return false;
        }
        return true;
    }
}
