import java.util.Scanner;
public class CafeSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double total = 0;
        int choice, quantity;
        String next;
        do {
            System.out.println("\n--- Cafe Menu ---");
            System.out.println("1. Coffee   - $2");
            System.out.println("2. Sandwich - $4");
            System.out.println("3. Momo     - $3.75");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            System.out.print("Enter quantity: ");
            quantity = sc.nextInt();
            switch (choice) {
                case 1:
                    total += 2 * quantity;
                    System.out.println("Coffee ordered.");
                    break;
                case 2:
                    total += 4 * quantity;
                    System.out.println("Sandwich ordered.");
                    break;
                case 3:
                    total += 3.75 * quantity;
                    System.out.println("Momo ordered.");
                    break;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
            System.out.print("Do you want to order next (yes/no)? ");
            next = sc.next();
        } while (next.equalsIgnoreCase("yes"));
        System.out.println("\n--- Final Bill ---");
        System.out.println("Total amount: $" + total);
        sc.close();
    }
}

