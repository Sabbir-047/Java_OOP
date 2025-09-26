/*
 * 
 *          ---------- Bank Account ----------
 * 
 */
import java.util.*;

public class Bank_Account {
    public static void main(String[] args) {
        // taking inputs
        Scanner scanner = new Scanner(System.in);
        System.out.println("Initial Deposit : ");
        double deposit = scanner.nextDouble();
        System.out.println("Labh rate : ");
        double labh = scanner.nextDouble();
        System.out.println("Years : ");
        double years = scanner.nextDouble();

        // conditions
        for (double i = 1; i <= years; i++) {
            deposit = deposit * (1 + labh / 100);
            System.out.println("Year-" + i + ": " + deposit);
        }
        scanner.close();
    }
}