import java.util.*;

public class Pow {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Take a num : ");
        int num = input.nextInt();
        for (int i = 0; i < num; i++) {
            System.out.println(Math.pow(num, i));
        }
        input.close();
    }
}
