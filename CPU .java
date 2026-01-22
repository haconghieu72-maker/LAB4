class CPU {
    String brand;
    double speed;
    public CPU(String brand, double speed) {
        this.brand = brand; this.speed = speed;
    }
}

class Computer {
    String model;
    CPU cpu;

    public Computer(String model, CPU cpu) {
        this.model = model;
        this.cpu = cpu;
    }

    public void displayInfo() {
        System.out.println("May tinh: " + model + " | CPU: " + cpu.brand + " (" + cpu.speed + " GHz)");
    }
}

public class Bai9 {
    public static void main(String[] args) {
        CPU myCpu = new CPU("Intel i9", 3.6);
        Computer myPc = new Computer("Dell XPS", myCpu);
        myPc.displayInfo();
    }
}