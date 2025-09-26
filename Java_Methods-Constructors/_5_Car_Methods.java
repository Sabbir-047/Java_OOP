public class _5_Car_Methods {
    // method-1
    public void fullThrottle(){
        System.out.println("Car is faster now !");
    }

    // method-2
    public void speed(int maxSpeed){
        System.out.println("speed : " + maxSpeed);
    }

    public static void main(String[] args){
        _5_Car_Methods myCar = new _5_Car_Methods();
        myCar.fullThrottle();
        myCar.speed(230);
    }
}
