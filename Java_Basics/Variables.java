public class Variables {
    public static void main(String[] args) {
        // all the variables are same as c++ or c
        // int myNum = 12;
        // float myFloatNum = 5.99f; 
        // <-- ---> Float must end with f;
        // char myLetter = 'D';
        // boolean myBool = true;
        // String myText = "Hello";

        /*
         * The println() method is often used to display variables.
         * To combine both text and a variable, use the + character
         */

        String name = "Sabbir";
        System.out.println("Assalamu Alaikum " + name);

        // multiple variables
        int x = 11, y = 2, z = 3;
        System.out.println("Your given sum is : " + (x + y - z));
    }
}