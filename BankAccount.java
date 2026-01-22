class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;

    public BankAccount(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Nap tien thanh cong: +" + amount);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Rut tien thanh cong: -" + amount);
        } else {
            System.out.println("So du khong du hoac so tien khong hop le!");
        }
    }

    public void displayInfo() {
        System.out.println("STK: " + accountNumber + " | Chu the: " + ownerName + " | So du: " + balance);
    }
}

public class Bai2 {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("123456", "Le Van B", 1000.0);
        acc.displayInfo();
        
        acc.deposit(500);
        acc.displayInfo();
        
        acc.withdraw(2000); // Thử rút quá số dư
        acc.withdraw(300);
        acc.displayInfo();
    }
}