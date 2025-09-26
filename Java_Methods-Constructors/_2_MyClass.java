// class
public class _2_MyClass {
    int x = 5;
    // we can create multiple objects of one class
    public static void main(String[] args){
    // clss-name   Object-name = new class-name();
        _2_MyClass myObj = new _2_MyClass();
        _2_MyClass myObj2 = new _2_MyClass();
        System.out.println("The value is : " + myObj.x);
        System.out.println("The value is : " + myObj2.x);
    }
}
