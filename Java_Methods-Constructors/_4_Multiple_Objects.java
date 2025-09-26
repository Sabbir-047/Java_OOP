public class _4_Multiple_Objects {
    int x = 5;
    // multiple attributes can be added
    String First_Name = "Sabbir";
    String Last_Name = "Bhuiyan";
    int age = 21;

    public static void main(String[] args) {
        _4_Multiple_Objects myObj1 = new _4_Multiple_Objects();
        _4_Multiple_Objects myObj2 = new _4_Multiple_Objects();
        myObj2.x = 45;
        System.out.println(myObj1.x);
        System.out.println(myObj2.x);
        System.out.println("Name: " + myObj1.First_Name + " " + myObj1.Last_Name);
    }
}
