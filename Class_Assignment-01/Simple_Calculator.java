import java.util.*;

public class Simple_Calculator {
    public static void main(String[] args) {
        // taking numbers and sign
        Scanner scanner = new Scanner(System.in);
        System.out.println("Take 1st num : ");
        double num1 = scanner.nextDouble();
        System.out.println("Take the sign : ");
        char sign = scanner.next().charAt(0);
        System.out.println("Take 2nd num : ");
        double num2 = scanner.nextDouble();

        // condition
        switch (sign) {
            case '+':
                System.out.println("Result = " + (num1 + num2));
                break;
            case '-':
                System.out.println("Result = " + (num1 - num2));
                break;
            case '*':
                System.out.println("Result = " + (num1 * num2));
                break;
            case '/':
                if (num2 != 0) {
                    System.out.println("Result = " + (num1 / num2));
                } else {
                    System.out.println("Error can not divide by zero");
                }
                break;

            default:
                System.out.println("Invalid operator ! Use +, -, *, /");
                break;
        }
        scanner.close();
    }
}