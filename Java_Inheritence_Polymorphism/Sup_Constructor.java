class Vehicle{
    int speed = 50;
    public Vehicle(int speed){
        System.out.println("Vehicle created");
        this.speed = speed;
    }
}

public class Sup_Constructor extends Vehicle {
    public Sup_Constructor(){
        super(100);
        System.out.println("Another created");
    }

    public void display(){
        System.out.println("Speed is : " + super.speed);
        System.out.println("Another speed is : " + speed);
    }

    public static void main(String[] args){
        Sup_Constructor obj = new Sup_Constructor();
        obj.display();
    }
}
