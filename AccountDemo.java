
class Account {
    String name;
    int accNo, balance;

    Account(String n, int a, int b) {
        name = n;
        accNo = a;
        balance = b;
    }

    void deposit(int amt) {
        balance += amt;
    }

    void withdraw(int amt) {
        if (amt <= balance)
            balance -= amt;
        else
            System.out.println("Insufficient Balance");
    }

    void viewBalance() {
        System.out.println("Balance: " + balance);
    }

    void displayInfo() {
        System.out.println(name + " " + accNo);
        viewBalance();
    }
}

public class AccountDemo {
    public static void main(String[] args) {
        Account a1 = new Account("Ram", 101, 10000);
        Account a2 = new Account("Shyam", 102, 15000);
        Account a3 = new Account("Hari", 103, 20000);

        Account[] accounts = {a1, a2, a3};

        for (Account a : accounts) {
            a.deposit(1000);
            a.deposit(2000);
            a.deposit(500);
            a.withdraw(1000);
            a.withdraw(500);
            a.displayInfo();
        }
    }
}
