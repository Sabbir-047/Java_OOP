import java.util.*;

public class Leap_Year {
    public static void main(String[] args){
        // taking scanner
        Scanner scanner = new Scanner(System.in);
        System.out.println("Take a year : ");
        int year = scanner.nextInt();

        // conditions for leap year
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)
            System.out.println("Year is leap year : " + year);
        else    
            System.out.println("Not a leap year : " + year);
        scanner.close();
    }
}
