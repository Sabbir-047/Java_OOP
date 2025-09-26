public class AddTwo {
    
    // methods
    public static int adder(int a, int b) {
        return a + b;
    }

    public static int adder(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        System.out.println("Sum of 2 ints: " + adder(12, 22));
        System.out.println("Sum of 3 ints: " + adder(12, 45, 36));
    }
}
