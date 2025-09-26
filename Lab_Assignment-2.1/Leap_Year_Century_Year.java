/*
 *          ---------- Leap Year + Century Year ----------
 * 
 */
import java.util.*;

public class Leap_Year_Century_Year {
    public static void main(String[] args) {
        // input
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a year :");
        int year = scanner.nextInt();

        // conditions
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)
            System.out.println(year + " is a leap year");
        else {
            System.out.println(year + " is not a leap year");
        }
        if (year % 100 == 0)
            System.out.println(year + " is a century year");
        else
            System.out.println(year + " is not a century year");
        scanner.close();
    }
}
