/*
 *                ---------- Ticket Price Calculator ----------
 * 
 */
import java.util.*;

public class Ticket_Price_Calculator {
    public static void main(String[] args) {
        // take age
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your age :");
        int age = scanner.nextInt();

        // corner case
        if (age < 0) {
            System.out.println("Please provide a valid age");
            scanner.close();
            return;
        }

        // conditions
        if (age <= 12)
            System.out.println("Ticket price : $5");
        else if (age > 12 && age <= 17)
            System.out.println("Ticket price : $8");
        else
            System.out.println("Ticket price : $10");
        scanner.close();
    }
}
