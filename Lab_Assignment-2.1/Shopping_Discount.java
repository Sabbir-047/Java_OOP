/*
 *                ---------- Shopping Discount ----------
 * 
 */
import java.util.*;

public class Shopping_Discount {
    public static void main(String[] args) {
        // taking inputs
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter purchase amount : ");
        double amount = scanner.nextDouble();

        // calculations
        // conditions
        if (amount >= 100 && amount < 200) {
            double discount_amount = amount - (amount * 10 / 100);
            System.out.println("Total cost with discount = $" + discount_amount);
        } else if (amount >= 200 && amount < 300) {
            double discount_amount = amount - (amount * 20 / 100);
            System.out.println("Total cost with discount = $" + discount_amount);
        } else {
            double discount_amount = amount - (amount * 30 / 100);
            System.out.println("Total cost with discount = $" + discount_amount);
        }
        scanner.close();
    }
}
