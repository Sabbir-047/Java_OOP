class Calculation {
    int z;

    // methods
    public void addition(int x, int y) {
        z = x + y;
        System.out.println("Add : " + z);
    }

    public void subtraction(int x, int y) {
        z = x - y;
        System.out.println("sub : " + z);
    }
}

// child class
public class MyCalculation extends Calculation {

    // methods
    public void multi(int x, int y) {
        z = x * y;
        System.out.println("multi : " + z);
    }

    public void division(int x, int y) {
        z = x / y;
        System.out.println("div : " + z);
    }

    // main class
    public static void main(String[] args) {
        int x = 10, y = 4;
        MyCalculation obj = new MyCalculation();
        obj.addition(x, y);
        obj.subtraction(x, y);
        obj.multi(x, y);
        obj.division(x, y);
    }
}
