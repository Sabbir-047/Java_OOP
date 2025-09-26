/*
            <--------  Math cal -------->
*/
import java.util.*;
class Calc {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please provide a number : ");
        double num = scanner.nextDouble();
        
        // conditions
        System.out.println("Abs val is : " + Math.abs(num));
        System.out.println("floor val is : " + Math.floor(num));
        System.out.println("round val is : " + Math.round(num));
        System.out.println("ceil val is : " + Math.ceil(num));
        System.out.println("sqrt val is : " + Math.sqrt(num));
        scanner.close();
    }
}