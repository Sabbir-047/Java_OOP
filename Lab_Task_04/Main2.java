import java.util.*;

public class Main2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Take student size :");
        int n = input.nextInt();
        // array of objects
        Student2[] student2s = new Student2[n];

        for (int i = 0; i < n; i++) {
            // space for each object
            student2s[i] = new Student2();
            System.out.println("Take student infos : " + (i + 1));
            System.out.print("Name : ");
            String name = input.next();
            input.nextLine();
            System.out.print("Id :");
            int id = input.nextInt();
            input.nextLine();
            System.out.print("Cg :");
            double cg = input.nextDouble();
            input.nextLine();

            student2s[i].insertInfo(name, id, cg);
        }

        // printing the info
        for (Student2 s : student2s) {
            s.display();
        }

        input.close();
    }
}
