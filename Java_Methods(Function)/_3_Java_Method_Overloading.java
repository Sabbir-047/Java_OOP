// With method overloading, multiple methods can have the same name with
// different parameters
/*
 * Example :
 * --------->
 * 
 * int myMethod(int x)
 * float myMethod(float x)
 * double myMethod(double x, double y)
 * 
 */

// Note: Multiple methods can have the same name as long as the number and/or type of parameters are different.

public class _3_Java_Method_Overloading {
    static int mySum(int x, int y) {
        return x + y;
    }

    static double mySum(double x, double y, double z) {
        return x + y + z;
    }

    public static void main(String[] args) {
        int sum1 = mySum(3, 7);
        double sum2 = mySum(10.2, 23.23, 45.23);
        System.out.println("Int result : " + sum1);
        System.out.println("double result : " + sum2);
    }
}
