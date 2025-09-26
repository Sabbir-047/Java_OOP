/*
  Note that the constructor name must match the class name, and it cannot have a return type (like void).

Also note that the constructor is called when the object is created.

All classes have constructors by default: if you do not create a class constructor yourself, Java creates one for you. However, then you are not able to set initial values for object attributes.
 * 
 * 
 */

public class _6_Java_Constructors {
    // creating class attribute
    int Myage;
    String Myname;

    // creating class constructor
    public _6_Java_Constructors(int y, String name) {
        Myage = y;
        Myname = name;
    }

    public static void main(String[] args) {
        _6_Java_Constructors myObj = new _6_Java_Constructors(21, "Sabbir Bhuiyan");
        System.out.println("My age is : " + myObj.Myage + " \nMy name : " + myObj.Myname);
    }
}
