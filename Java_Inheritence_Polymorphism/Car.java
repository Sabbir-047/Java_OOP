class Sup_Variable {
    int speed = 50;
}

public class Car extends Sup_Variable {
    int speed = 100;

    // without super keyword it will show 100 as output in the result
    void display() {
        System.out.println(speed);
    }

    public static void main(String[] args) {
        Car obj = new Car();
        obj.display();
    }
}
