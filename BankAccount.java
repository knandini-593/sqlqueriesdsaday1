
class BankAccount {
    int accNo;
    String name;
    double balance;

    BankAccount(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid amount");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Insufficient balance or invalid amount");
        }
    }

    void displayBalance() {
        System.out.println(name + " Balance: " + balance);
    }
}

class Main {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(101, "Nandini", 5000);
        BankAccount b2 = new BankAccount(102, "Priya", 8000);

        b1.deposit(2000);
        b1.withdraw(1000);
        b1.displayBalance();
        b2.displayBalance();
    }
}
