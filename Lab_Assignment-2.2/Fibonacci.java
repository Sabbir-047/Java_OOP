/*
 * 
 *          ------------ Fibonacci ----------
 * 
 */
import java.util.*;

public class Fibonacci {
    public static void main(String[] args) {
        // taking inputs
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give sequence : ");
        int sequence = scanner.nextInt();

        int first = 0, second = 1;

        // conditions
        for (int i = 1; i <= sequence; ++i) {
            System.out.print(first + ", ");
            int next = first + second;
            first = second;
            second = next;
        }
        scanner.close();
    }
}
