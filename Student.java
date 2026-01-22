class Student {
    private String id;
    private String name;
    private double score;

    // Getter và Setter
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }

    // Kiểm tra đạt/trượt
    public boolean isPass() {
        return this.score >= 5;
    }

    // Hiển thị thông tin
    public void display() {
        System.out.println("ID: " + id + " | Ten: " + name + " | Điem: " + score);
        System.out.println("Ket qua: " + (isPass() ? "Dat" : "Khong dat"));
    }
}

public class Bai1 {
    public static void main(String[] args) {
        Student st = new Student();
        st.setId("SV01");
        st.setName("Nguyen Van A");
        st.setScore(7.5);

        st.display();
    }
}