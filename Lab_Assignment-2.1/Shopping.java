/*
 *                ---------- Shopping ----------
 * 
 */
import java.util.*;

public class Shopping {
    public static void main(String[] args) {
        // taking input
        Scanner scanner = new Scanner(System.in);
        System.out.println("Product weight :");
        int weight = scanner.nextInt();
        System.out.println("Product cost per kg :");
        int cost = scanner.nextInt();

        // corner case
        if (weight < 0 || cost < 0) {
            System.out.println("Please provide a valid number");
            scanner.close();
            return;
        }

        // calculations
        int total_cost = weight * cost;
        int final_cost;

        // conditions
        if (weight <= 5) {
            System.out.println("Total cost $" + total_cost);
            final_cost = total_cost + 10;
            System.out.println("With shipping the total cost is = $" + final_cost);
        } else if (weight > 5 && weight <= 10) {
            System.out.println("Total cost $" + total_cost);
            final_cost = total_cost + 15;
            System.out.println("With shipping the total cost is = $" + final_cost);
        } else {
            System.out.println("Total cost $" + total_cost);
            final_cost = total_cost + 20;
            System.out.println("With shipping the total cost is = $" + final_cost);
        }
        scanner.close();
    }
}
