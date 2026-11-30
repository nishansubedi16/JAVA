import java.util.Scanner;
public class Currency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Currency Exchange Calculator");
        System.out.println("Choose currency (USD, INR, EUR, GBP,CHF,SAR,QAR):");
        String choice = sc.next();
        System.out.println("Enter amount in NPR:");
        double npr = sc.nextDouble();
        switch (choice) 
        {
        case "USD":
                System.out.println("Converted amount in USD: " + (npr / 148.59));
                break;
        case "INR":
            System.out.println("Converted amount in INR: " + (npr / 1.61));
            break;
        case "EUR":
            System.out.println("Converted amount in EUR: " + (npr / 162.37));
            break;
        case "GBP":
            System.out.println("Converted amount in GBP: " + (npr / 189.45));
            break;
        case "CHF":
            System.out.println("Converted amount in CHF: " + (npr / 177.47));
            break;
        case "SAR":
            System.out.println("Converted amount in SAR: " + (npr / 39.58));
            break;
            default:

            System.out.println("Invalid currency choice.");
    break;
        }
        }
}
