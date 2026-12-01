import java.util.Scanner;
public class Subjects {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m1, m2, m3, m4, m5;
        double avg;
        System.out.print("Enter marks of 5 subjects: ");
        m1 = sc.nextInt();
        m2 = sc.nextInt();
        m3 = sc.nextInt();
        m4 = sc.nextInt();
        m5 = sc.nextInt();
        avg = (m1 + m2 + m3 + m4 + m5) / 5.0;
        System.out.println("Average = " + avg);
        if (avg >= 90)
            System.out.println("Grade: A+");
        else if (avg >= 80)
            System.out.println("Grade: A");
        else if (avg >= 70)
            System.out.println("Grade: B");
        else if (avg >= 60)
            System.out.println("Grade: C");
        else if (avg >= 50)
            System.out.println("Grade: D");
        else
            System.out.println("Grade: F");
        sc.close();
    }
}

