public class Test {
    // methods
    public static int adder(int a, int b){
        return a + b;
    }

    public static int adder(int a, int b, int c){
        return a + b + c;
    }
    public static void main(String[] args){
        System.out.println("Sum of 2 :" + adder(12, 2));
        System.out.println("Sum of 3 :" + adder(12, 2, 5));
    }
}
