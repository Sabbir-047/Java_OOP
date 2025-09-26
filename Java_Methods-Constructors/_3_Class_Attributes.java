public class _3_Class_Attributes {
    // two attributes "x" and "y"
    int x = 5;
    // final int x = 33; final won't let change the variable again and generate an error
    int y = 10;

    // We can access attributes by creating an object of the class, and by using the dot syntax (.)
    public static void main(String[] args){
        _3_Class_Attributes myObjAttributes = new _3_Class_Attributes();
        // change the attribute value
        myObjAttributes.x = 564;
        System.out.println(myObjAttributes.x);
    }
}
