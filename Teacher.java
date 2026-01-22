class Teacher {
    private String name, specialization;

    public Teacher(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
    }
    public String getName() { return name; }
}

class ClassRoom {
    private String className;
    private Teacher teacher;

    public ClassRoom(String className) {
        this.className = className;
    }

    public ClassRoom(String className, Teacher teacher) {
        this.className = className;
        this.teacher = teacher;
    }

    public void display() {
        String tName = (teacher != null) ? teacher.getName() : "Chua co giao vien";
        System.out.println("Lớp: " + className + " | Giao vien: " + tName);
    }
}

public class Bai10 {
    public static void main(String[] args) {
        Teacher tc = new Teacher("Thay Dung", "OOP");
        ClassRoom cr1 = new ClassRoom("IT01", tc);
        ClassRoom cr2 = new ClassRoom("IT02"); // Không có giáo viên
        
        cr1.display();
        cr2.display();
    }
}