import java.util.*;

public class Max_From_Three {
    public static void main(String[] args) {
        // Taking numbers
        Scanner scanner = new Scanner(System.in);
        System.out.println("Take 1st num : ");
        int num1 = scanner.nextInt();
        System.out.println("Take 2nd num : ");
        int num2 = scanner.nextInt();
        System.out.println("Take 3rd num : ");
        int num3 = scanner.nextInt();

        // conditions
        if (num1 > num2 && num1 > num3)
            System.out.println("Num 1 is big : " + num1);
        else if (num2 > num3 && num2 > num1)
            System.out.println("Num 2 is big : " + num2);
        else
            System.out.println("Num 3 is big : " + num3);
        scanner.close();
    }
}
