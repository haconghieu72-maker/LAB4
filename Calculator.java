class Calculator {
    public int add(int a, int b) { return a + b; }
    
    public double add(double a, double b) { return a + b; }
    
    public int add(int a, int b, int c) { return a + b + c; }
}

public class Bai5 {
    public static void main(String[] args) {
        Calculator cal = new Calculator();
        System.out.println("Tong 2 so nguyen: " + cal.add(10, 20));
        System.out.println("Tong 2 so thuc: " + cal.add(10.5, 20.5));
        System.out.println("Tong 3 so nguyen: " + cal.add(5, 10, 15));
    }
}