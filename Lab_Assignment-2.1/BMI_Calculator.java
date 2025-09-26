/*
 *                ---------- BMI Calculator ----------
 * 
 */
import java.util.*;

public class BMI_Calculator {
    public static void main(String[] args){
        // taking input of height and weight
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter height : ");
        double height = scanner.nextDouble();
        System.out.println("Enter weight : ");
        double weight = scanner.nextDouble();
        double BMI = weight / (height * height);

        // conditions
        if (BMI < 18.5)
            System.out.println("Underweight : " + BMI);
        else if(BMI >= 18.5 && BMI <= 25)
            System.out.println("Normal weight : " + BMI);
        else if(BMI >= 25 && BMI <= 30)
            System.out.println("Normal weight : " + BMI);
        else
            System.out.println("Obese : " + BMI);
        scanner.close();
    }
}