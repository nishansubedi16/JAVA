import java.util.Scanner;
public class AccountManager {
    public class Account {
        public StringBuilder accountNumber;
        public String name;
        public double balance;
        public float deposit ;
        public  float withdraw;


        public void deposit(float amount) {
            balance += amount;
        }

        public void withdraw (float amount){
            balance -= amount;
        }

        public void viewBalance() {
            System.out.println("Current Balance: $" + balance);
        }


        public void displayAccountDetails() {
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Name: " + name);
            System.out.println("Balance: $" + balance);

        } 

    }
    public static void main(String[] args) {
        accountManager manager = new accountManager();
        accountManager.Account account = manager.new Account();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter account number: ");
        account.accountNumber = sc.nextLine();
        System.out.print("Enter name: ");
        account.name = sc.nextLine();
        System.out.print("Enter initial balance: ");
        account.balance = sc.nextDouble();
        System.out.println("\n--- Account Details ---");
        account.displayAccountDetails();
        System.out.print("\nEnter amount to deposit: ");
        account.deposit = sc.nextFloat();
        account.deposit(account.deposit);
        System.out.print("Enter amount to withdraw: ");
        account.withdraw = sc.nextFloat();
        account.withdraw(account.withdraw);
        System.out.println("\n--- Updated Account Details ---");
        account.displayAccountDetails();
    sc.close();
    }
    }

