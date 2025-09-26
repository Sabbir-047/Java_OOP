class Car1 {
    int speed = 50;
}

public class Sup_Variable extends Car1 {
    int speed = 100;

    // with super keyword it will show 50 as output
    void display() {
        System.out.println(super.speed);
    }

    public static void main(String[] args) {
        Sup_Variable obj = new Sup_Variable();
        obj.display();
    }
}
