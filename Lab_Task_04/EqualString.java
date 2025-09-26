import java.util.Scanner;

public class EqualString {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("String 1 : ");
        String str1 = input.next();
        System.out.println("String 2 : ");
        String str2 = input.next();
        System.out.println("String 3 : ");
        String str3 = input.next();

        if (str1.compareTo(str3) == 0 && str1.compareTo(str2) == 0) {
            System.out.println("All three are equal");
        } else if (str1.compareTo(str2) == 0) {
            System.out.println(str1 + " is equal to " + str2);
        } else if (str2.compareTo(str3) == 0) {
            System.out.println(str2 + " is equal to " + str3);
        } else if (str1.compareTo(str3) == 0) {
            System.out.println(str1 + " is equal to " + str3);
        } else {
            System.out.println("No one is equal");
        }

        input.close();

    }
}

/*
 * if result = 0; || Strings are equal
 * if result > 0; || first string is big lexiographically
 * if result < 0; || first string is small lexiographically
 */
