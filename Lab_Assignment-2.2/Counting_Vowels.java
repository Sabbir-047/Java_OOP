/*
 * 
 *          ------------ Counting vowels ----------
 * 
 */
import java.util.*;

public class Counting_Vowels {
    public static void main(String[] args){
        // taking inputs
        Scanner scanner = new Scanner(System.in);
        System.out.println("Take a word :");
        String word = scanner.next();

        // count
        int count = 0;

        // conditions
        for (int i = 0; i < word.length(); i++) {
            if ((word.charAt(i) == 'A') || (word.charAt(i) == 'E') || (word.charAt(i) == 'I') || (word.charAt(i) == 'O') || (word.charAt(i) == 'U') || (word.charAt(i) == 'a') || (word.charAt(i) == 'e') || (word.charAt(i) == 'i') || (word.charAt(i) == 'o') || (word.charAt(i) == 'u')) {
                count++;
            }
        }
        System.out.println("The word 'Hello' has "+ count + " words");
        scanner.close();
    }
}
