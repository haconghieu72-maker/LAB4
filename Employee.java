class Employee {
    private String id, name;
    private double salary;

    public Employee(String name) {
        this.name = name;
    }

    public Employee(String id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = (salary < 0) ? 0 : salary; // Gán 0 nếu lương âm
    }

    public void display() {
        System.out.println("ID: " + id + " | Ten: " + name + " | Luong: " + salary);
    }
}

public class Bai4 {
    public static void main(String[] args) {
        Employee e1 = new Employee("Nguyen Van C");
        Employee e2 = new Employee("NV02", "Tran Thi D", -500.0); // Lương âm
        
        e1.display();
        e2.display();
    }
}