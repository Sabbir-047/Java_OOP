/*
 * 
 *          ---------- Reverse ----------
 * 
 */
import java.util.*;

public class Reverse {
    public static void main(String[] args) {
        // taking inputs
        Scanner scanner = new Scanner(System.in);
        System.out.println("Take a num");
        int num = scanner.nextInt(), reversed = 0;

        // conditions to get last
        while (num != 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;
        }
        System.out.println("Reversed Number: " + reversed);
        scanner.close();
    }
}
