public class _5_Class_Methods {
    // Static method -> can be accessed without creating an object of the class.
    // Public => can only be accessed by objects\


    // Static method
    static void myStatic(){
        System.out.println("Static printed");
    }

    // Public method
    public void myPublic(){
        System.out.println("Public printed");
    }

    public static void main(String[] args){
        myStatic();
        _5_Class_Methods myObj = new _5_Class_Methods();
        myObj.myPublic();
    }
}
