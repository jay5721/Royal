class BankAccount {
    String accountHolderName;
    long AccountNumber;
    double balance;

    BankAccount(String ahn, long an, double ba) {
        accountHolderName = ahn;
        AccountNumber = an;
        balance = ba;
    }

    void withdraw(double amount) {
        if (amount < balance) {
            balance -= amount;
            System.out.println("Amount Withdrawn Successfully..");
        } else {
            System.out.println("Amount cannot be withdrawn");
        }
    }
}

class UserThread extends Thread {
    BankAccount SBI;
    int amount;

    UserThread(BankAccount b, String name, int amount) {
        super(name);
        SBI = b;
        this.amount = amount;
    }

    public void run() {
        try {
            System.out.println("User : " + getName());
            SBI.withdraw(amount);
            Thread.sleep(1000); // corrected syntax
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class Thread4 {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount("SBI Branch Memnagar", 45678946, 28000);
        UserThread t1 = new UserThread(b1, "Harsh", 15000);
        UserThread t2 = new UserThread(b1, "Vasu", 14000);
        t1.start();
        t2.start();
    }
}
