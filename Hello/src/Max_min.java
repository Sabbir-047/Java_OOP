/*
 * 
 *  <------ Max min ------>
 * 
 * 
 */


public class Max_min {
    public static void main(String[] args) {
                int a = 25, b = 42, c = 17;
        
                int max = Math.max(a, Math.max(b, c));
                int min = Math.min(a, Math.min(b, c));
        
                System.out.println("Maximum: " + max);
                System.out.println("Minimum: " + min);    
    }
}
