/*
 * 
 *          ------------ Natural Sum ----------
 * 
 */
import java.util.*;

public class Natural_Sum {
    public static void main(String[] args) {
        // taking inputs
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a num :");
        int num = scanner.nextInt(), sum = 0;

        // conditions
        for (int i = 1; i <= num; ++i) {
            sum += i;
        }
        System.out.println("Sum = " + sum);
        scanner.close();
    }
}