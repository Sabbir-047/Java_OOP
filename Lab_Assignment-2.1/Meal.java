/*
 *                ---------- Meal ----------
 * 
 */
import java.util.*;

public class Meal {
    public static void main(String[] args) {
        // taking inputs
        Scanner scanner = new Scanner(System.in);
        System.out.println("Meal cost =");
        double meal_cost = scanner.nextDouble();

        // calculations
        double tax_rate = (meal_cost * 8 / 100);
        double tip_rate = (meal_cost * 15 / 100);
        double final_meal = meal_cost + tax_rate + tip_rate;
        System.out.println("Total cost is = " + final_meal);
        scanner.close();
    }
}
