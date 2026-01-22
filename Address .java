class Address {
    String street, city;
    public Address(String street, String city) {
        this.street = street;
        this.city = city;
    }
}

class Student {
    String id, name;
    Address address;

    public Student(String id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public void display() {
        System.out.println("SV: " + name + " | Địa chỉ: " + address.street + ", " + address.city);
    }
}

public class Bai7 {
    public static void main(String[] args) {
        Address addr = new Address("123 Duong ABC", "Hanoi");
        Student st = new Student("S01", "Hoang Van E", addr);
        st.display();
    }
}