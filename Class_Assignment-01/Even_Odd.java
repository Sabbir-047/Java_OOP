import java.util.*;

public class Even_Odd {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number : ");
        // number input
        int num = scanner.nextInt();
        if (num % 2 == 0)
            System.out.println("Even number is : " + num);
        else
            System.out.println("Odd number is : " + num);
        scanner.close();
    }
}  