import java.util.*;

public class Contact {
    public static void main(String[] args) {
        ArrayList<Phone> contacList = new ArrayList<>();

        // creating objects
        Phone p1 = new Phone();
        Phone p2 = new Phone();

        // information
        p1.setName("Khalid");
        p1.setPhone("32432");
        p1.setEmail("nor@gmail.com");

        p2.setName("Jamil");
        p2.setPhone("242323");
        p2.setEmail("dor@gmail.com");

        contacList.add(p1);
        contacList.add(p2);

        // printing the list
        for (Phone p : contacList) {
            p.display();
        }

        // searching
        String search = "Jamil";
        System.out.println("Searcin for : 'Jamil' " + search);
        for (Phone p : contacList) {
            if (p.matches(search)) {
                p.display();
            }
        }

        // deleting
        contacList.removeIf(p -> p.getName().equalsIgnoreCase(search));

        for (Phone p : contacList) {
            p.display();
        }
    }
}
