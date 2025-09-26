public class Java_Math {
    public static void main(String[] args) {
        // max function
        System.out.println("Max number is : " + Math.max(4, 10));
        // min function
        System.out.println("Min number is : " + Math.min(56, 22));
        // square funciton
        System.out.println("Square of num is : " + Math.sqrt(64));
        // absolute function
        System.out.println("abs num is : " + Math.abs(-34));
        // Math.random() returns a random number between 0.0 (inclusive), and 1.0
        System.out.println("Random num is : " + Math.random());
        // to get random number from 0 - any
        int randomNum = (int)(Math.random() * 101);
        System.out.println("Second random number is : " + randomNum);
    }
}
