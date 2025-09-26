public class _1_Java_Methods {
    /*
     * myMethod() -> is the name of the method
     * 
     * static -> means that the method belongs to the Main class and not an object
     of the Main class.
     * 
     * void -> means that this method does not have a return value.
     */
    static void myMethod() {
        System.out.println("First method");
    }

    // main function
    public static void main(String[] args){
        myMethod();
        myMethod();
    }
}