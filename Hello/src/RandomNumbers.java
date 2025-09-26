import java.util.Random;

public class RandomNumbers {
    public static void main(String[] args) {
        Random rand = new Random();

        System.out.println("Random Numbers:");
        for (int i = 0; i < 5; i++) {
            int randomNum = rand.nextInt(101) + 100;
            System.out.println(randomNum);
        }
    }
}


