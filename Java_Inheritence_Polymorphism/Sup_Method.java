class Parent{
    int speed = 40;
    void display(){
        System.out.println("Speed is : " + speed);
    }
}

public class Sup_Method extends Parent {
    void display(){
        super.display(); // parent class method is called
        System.out.println("Another speed : " + super.speed);
    }
    public static void main(String[] args){
        Sup_Method obj = new Sup_Method();
        obj.display();
    }    
}
