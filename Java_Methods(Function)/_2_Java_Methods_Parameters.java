public class _2_Java_Methods_Parameters {
    // Parameter
    static void myMethod(String names, int age) {
        System.out.println(names + " is : " + age);
    }

    // multiple return parameters
    static int myMethod1(int x, int y) {
        return x + y;
    }

    // main function
    public static void main(String[] args) {
        // Arguments
        myMethod("Sabbir", 21);
        myMethod("Musa'b", 1);
        myMethod("Manha", 3);

        // return function
        int z = myMethod1(324, 32);
        System.out.println("The sum is : " + z);
    }
}
