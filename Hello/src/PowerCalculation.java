import java.util.Scanner;

public class PowerCalculation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = scanner.nextInt();

        for (int i = 0; i <= n; i++) {
            System.out.println("2^" + i + " = " + Math.pow(2, i));
        }
        scanner.close();
    }
}

