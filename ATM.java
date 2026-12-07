
class ATM {
    private int accNo;
    private int pin;
    private double balance;

    ATM(int accNo, int pin, double balance) {
        this.accNo = accNo;
        this.pin = pin;
        this.balance = balance;
    }

    boolean verifyPin(int p) {
        return pin == p;
    }

    void withdraw(int p, double amount) {
        if (verifyPin(p)) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawal successful");
            } else {
                System.out.println("Invalid amount or insufficient balance");
            }
        } else {
            System.out.println("Wrong PIN");
        }
    }

    void checkBalance(int p) {
        if (verifyPin(p)) {
            System.out.println("Balance: " + balance);
        } else {
            System.out.println("Wrong PIN");
        }
    }
}

class Main {
    public static void main(String[] args) {
        ATM a = new ATM(101, 1234, 10000);

        a.withdraw(1234, 2000);
        a.checkBalance(1234);
        a.withdraw(1111, 1000);
    }
}
