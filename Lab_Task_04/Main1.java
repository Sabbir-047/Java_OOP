import java.util.*;

public class Main1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // creating objects
        Student1 std1 = new Student1();
        Student1 std2 = new Student1();

        // taking student inputs
        System.out.println("Take student 1 infos : ");

        // taking students info
        System.out.print("Name : ");
        String name1 = input.next();
        input.nextLine();
        System.out.print("Id :");
        int id1 = input.nextInt();
        input.nextLine();
        System.out.print("Cg :");
        double cg1 = input.nextDouble();
        input.nextLine();


        // taking student inputs
        System.out.println("Take student 2 infos : ");

        // taking students info
        System.out.print("Name : ");
        String name2 = input.next();
        input.nextLine();
        System.out.print("Id :");
        int id2 = input.nextInt();
        input.nextLine();
        System.out.print("Cg :");
        double cg2 = input.nextDouble();
        input.nextLine();

        // insert info
        std1.insertInfo(name1, id1, cg1);
        std2.insertInfo(name2, id2, cg2);
        
        // display info
        std1.display();
        std2.display();


        input.close();
    }
}
