import java.util.*;

public class MinMax {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("How many cgpa ?");
        int size = input.nextInt();

        // taking array
        double[] cgList = new double[size];

        double max = 0;
        double min = 5;

        for (int i = 0; i < size; i++) {
            cgList[i] = input.nextDouble();
            // for max
            if (cgList[i] > max) {
                max = cgList[i];
            }
            // for min
            if (cgList[i] < min) {
                min = cgList[i];
            }
        }

        // Printing output
        System.out.println("Largest cg : " + max);
        System.out.println("Smallest cg : " + min);

        input.close();
    }
}
