public class Calculator {
    // addition methods
    public int add(int x, int y) {
        return x + y;
    }
    // subtraction methods
    public int sub(int x, int y) {
        return x - y;
    }
    // multiplication methods
    public int multi(int x, int y) {
        return x * y;
    }
    // divide methods
    public int divide(int x, int y) {
        return x / y;
    }

    public static void main(String[] args) {
        int x = 40;
        int y = 20;
        Calculator obj = new Calculator();
        int add = obj.add(x, y);
        System.out.println("Sum is : " + add);
        int sub = obj.sub(x, y);
        System.out.println("Sub is : " + sub);
        int multi = obj.multi(x, y);
        System.out.println("Multi is : " + multi);
        int divide = obj.divide(x, y);
        System.out.println("Divide is : " + divide);
    }
}
