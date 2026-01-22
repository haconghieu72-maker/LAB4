class Rectangle {
    private double width, height;

    public Rectangle() {
        this.width = 1; this.height = 1;
    }

    public Rectangle(double side) {
        this.width = side; this.height = side;
    }

    public Rectangle(double width, double height) {
        this.width = width; this.height = height;
    }

    public double getArea() {
        return width * height;
    }
}

public class Bai6 {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(5);
        Rectangle r3 = new Rectangle(4, 6);
        
        System.out.println("Dien tich hcn 1 (1x1): " + r1.getArea());
        System.out.println("Dien tich hinh vuong (5x5): " + r2.getArea());
        System.out.println("Dien tich hcn 3 (4x6): " + r3.getArea());
    }
}