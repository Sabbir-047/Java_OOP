/*
 * 
 *          ------------ Factorial ----------
 * 
 */
import java.util.*;

public class Factorial {

    // factorial function
    static void factorial_Method(int num){
        int result = 1;
        for (int i = num; i >= 1; i--) {
            result *= i;
        }
        // return result;
        System.out.println(result);
    }

    public static void main(String[] args){
        // taking inputs
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a num :");
        int num = scanner.nextInt();
        // conditions
        factorial_Method(num);
        scanner.close();
    }
}
