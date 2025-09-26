public class MaxVal {
    // Method
    public static int Max(int[] arr, int size) {
        int max = 0;
        for (int i = 0; i < size; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] myArr = { 2, 1, 3, 7 };
        int maximum = Max(myArr, myArr.length);
        System.out.println("Max from array : " + maximum);
    }
}
