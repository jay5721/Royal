class Bank {
    int accountno;
    String holdername;
    double balance;

    // Constructor
    Bank(int accountno, String holdername, double balance) {
        this.accountno = accountno;
        this.holdername = holdername;
        this.balance = balance;
    }

    // Deposit method
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    // Withdraw method
    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    // Display method
    void display() {
        System.out.println("Account No: " + accountno);
        System.out.println("Holder Name: " + holdername);
        System.out.println("Balance: " + balance);
    }

    // Main method
    public static void main(String[] args) {
        Bank b = new Bank(1, "Megh", 100000);

        b.deposit(100000);
        b.withdraw(50000);
        b.display();
    }
}
