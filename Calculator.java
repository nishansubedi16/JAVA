import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the operation you want (Addition, Subtraction, Multiplication, Division):");
        String choice = sc.next();

        switch (choice) {

            case "Addition":
                System.out.println("Enter two numbers:");
                int a = sc.nextInt();
                int b = sc.nextInt();
                System.out.println("The sum is: " + (a + b));
                break;

            case "Subtraction":
                System.out.println("Enter two numbers:");
                a = sc.nextInt();
                b = sc.nextInt();
                System.out.println("The difference is: " + (a - b));
                break;

            case "Multiplication":
                System.out.println("Enter two numbers:");
                a = sc.nextInt();
                b = sc.nextInt();
                System.out.println("The product is: " + (a * b));
                break;

            case "Division":
                System.out.println("Enter two numbers:");
                a = sc.nextInt();
                b = sc.nextInt();

                if (b != 0) {
                    System.out.println("The quotient is: " + (a / b));
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;

            default:
                System.out.println("Invalid operation.");
                break;
        }

        sc.close();
    }
}