/*
 *                ---------- Triangle ----------
 * 
 */
import java.util.*;

public class Triangle {
    public static void main(String[] args){
        // taking inputs
        Scanner scanner = new Scanner(System.in);
        System.out.println("Side 1 :");
        int side1 = scanner.nextInt();
        System.out.println("Side 2 :");
        int side2 = scanner.nextInt();
        System.out.println("Side 3 :");
        int side3 = scanner.nextInt();

        // conditions
        if (side1 == side2 && side1 == side3 && side2 == side3)
            System.out.println("Equilateral Triangle");
        else if (side1 == side2 || side1 == side3 || side2 == side3)
            System.out.println("Isosceles Triangle");
        else
            System.out.println("Scalene Triangle");
        scanner.close();
    }
}
