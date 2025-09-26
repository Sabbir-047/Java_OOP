import java.util.*;

public class Sort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many numbers ? : ");
        int size = scanner.nextInt();
        System.out.println("Enter  array elements : ");

        // declaring array and taking inputs
        int[] myArr = new int[size];
        for (int i = 0; i < size; i++) {
            myArr[i] = scanner.nextInt();
        }

        // sortintg the array
        Arrays.sort(myArr);

        // printing the array5
        for (int i : myArr) {
            System.out.println(i + " ");
        }
        scanner.close();
    }
}