import java.util.*;

public class Positive_Negative {
    public static void main(String[] args){
        // taking scanner
        Scanner scanner = new Scanner(System.in);
        System.out.println("Take a number : ");
        int num = scanner.nextInt();
        
        // conditions
        if (num > 0)
            System.out.println("Pos num is : " + num);
        else  if(num < 0)  
            System.out.println("Neg num is : " + num);
        else
            System.out.println("It's zero bruv");
        scanner.close();
    }
}
