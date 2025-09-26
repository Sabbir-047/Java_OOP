class Vehicle {
    void run(){
        System.out.println("Boomerang");
    }
}

public class Bike extends Vehicle{
    void run(){
        System.out.println("Burakh");
    }

    public static void main(String[] args){
        Bike bike = new Bike();
        bike.run();
    }
}
