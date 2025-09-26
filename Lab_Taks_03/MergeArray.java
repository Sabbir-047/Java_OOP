import java.util.*;

public class MergeArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Array 1 size : ");
        int size1 = input.nextInt();
        System.out.println("Array 2 size : ");
        int size2 = input.nextInt();

        // arrays
        int[] arr1 = new int[size1];
        int[] arr2 = new int[size2];

        // array 1 & 2  elements
        System.out.print("Take array 1 : ");
        for (int i = 0; i < size1; i++) {
            arr1[i] = input.nextInt();
        }

        System.out.print("Take array 2 : ");
        for (int i = 0; i < size2; i++) {
            arr2[i] = input.nextInt();
        }

        // merged array
        int[] mergedArray = new int[arr1.length + arr2.length];

        // Copy elements from array1
        int index = 0;
        for (int element : arr1) {
            mergedArray[index++] = element;
        }

        // Copy elements from array2
        for (int element : arr2) {
            mergedArray[index++] = element;
        }

        // print the array
        for (int element : mergedArray) {
            System.out.print(element + " ");
        }

        input.close();
    }
}
