class Employee {
    String id, name;
    public Employee(String id, String name) {
        this.id = id; this.name = name;
    }
}

class Department {
    String deptName;
    Employee employee;

    public Department(String deptName, Employee employee) {
        this.deptName = deptName;
        this.employee = employee;
    }

    public void display() {
        System.out.println("Phòng: " + deptName + " | Nhân viên: " + employee.name);
    }
}

public class Bai8 {
    public static void main(String[] args) {
        Employee emp = new Employee("E01", "Nguyen Van F");
        Department dept = new Department("IT", emp);
        dept.display();
    }
}