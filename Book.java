class Book {
    private String id, title;
    private double price;

    // Constructor không tham số
    public Book() {
        this.price = 0;
    }

    // Constructor đầy đủ tham số
    public Book(String id, String title, double price) {
        this.id = id;
        this.title = title;
        this.price = price;
    }

    public void display() {
        System.out.println("Book [ID=" + id + ", Title=" + title + ", Price=" + price + "]");
    }
}

public class Bai3 {
    public static void main(String[] args) {
        Book b1 = new Book(); // Sử dụng constructor mặc định
        Book b2 = new Book("B01", "Lap trinh Java", 150000); // Constructor đầy đủ
        
        b1.display();
        b2.display();
    }
}