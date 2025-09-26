import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // taking array list
        ArrayList<Student> students = new ArrayList<>();

        // taking student inputs
        System.out.println("Take student size : ");
        int n = input.nextInt();

        // taking students info
        for (int i = 0; i < n; i++) {
            System.out.println("Info of std : " + (i + 1));
            System.out.println("Name : ");
            String name = input.next();
            System.out.println("Id :");
            int id = input.nextInt();
            System.out.println("Cg :");
            double cg = input.nextDouble();

            // passing through the constructor
            students.add(new Student(name, id, cg));
        }

        // printing the infos
        for (Student s : students) {
            s.display();
        }

        input.close();
    }
}
