public class Max_Min_Math {
    public static void main(String[] args) {
        int num1 = 12;
        int num2 = 13;
        int num3 = 11;

        int maximum = Math.max(num1, Math.max(num2, num3));
        int minimum = Math.min(num1, Math.min(num2, num3));

        System.out.println("Max : " + maximum);
        System.out.println("Min : " + minimum);
    }
}
