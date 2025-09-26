import java.util.Scanner;

public class LongString {
    public static String FindLarge(String str1, String str2, String str3) {
        if (str1.compareTo(str2) > 0) {
            if (str1.compareTo(str3) > 0) {
                return str1;
            }
            return str3;
        }

        else {
            if (str2.compareTo(str3) > 0) {
                return str2;
            } else {
                return str3;
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("String 1 : ");
        String str1 = input.next();
        System.out.println("String 2 : ");
        String str2 = input.next();
        System.out.println("String 3 : ");
        String str3 = input.next();

        String result = FindLarge(str1, str2, str3);
        System.out.println("String " + result + " is big");

        input.close();

    }
}

/*
 * if result = 0; || Strings are equal
 * if result > 0; || first string is big lexiographically
 * if result < 0; || first string is small lexiographically
 */
