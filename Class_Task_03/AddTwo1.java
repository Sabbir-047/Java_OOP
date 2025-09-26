public class AddTwo1 {

    // methods
    public static int adder(int a, int b) {
        return a + b;
    }

    public static double adder(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println("Sum of ints: " + adder(12, 22));
        System.out.println("Sum of doubles: " + adder(12.3, 45.45));
    }
}

