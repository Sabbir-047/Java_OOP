import java.util.*;

public class Linear {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("How many numbers ? : ");
        int size = input.nextInt();

        // initialized array
        int[] numbers = new int[size];
        System.out.println("Enter array elements : ");

        // taking array inputs
        for (int i = 0; i < size; i++) {
            numbers[i] = input.nextInt();
        }

        // search element
        System.out.println("Enter data u wanna search : ");
        int search = input.nextInt();

        // printing location
        for (int i = 0; i < size; i++) {
            if (numbers[i] == search) {
                System.out.println("Found data at : " + i + " index");
                break;
            }
        }

        input.close();
    }
}
