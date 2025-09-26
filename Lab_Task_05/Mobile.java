import java.util.ArrayList;

public class Mobile {
    private String name;
    private int code;
    private double price;
    private String brand;

    // Universal list to hold all records
    public static ArrayList<Mobile> allMobiles = new ArrayList<>();

    public void insertRecord(String name, int code, double price, String brand) {
        this.name = name;
        this.code = code;
        this.price = price;
        this.brand = brand;

        // Automatically add this object to the global list
        allMobiles.add(this);
    }

    public void displayRecord() {
        System.out.println("Name: " + name + ", Code: " + code + ", Price: $" + price + ", Brand: " + brand);
    }

    public static void displayAll() {
        if (allMobiles.isEmpty()) {
            System.out.println(" No mobiles to show.");
            return;
        }
        for (Mobile m : allMobiles) {
            m.displayRecord();
        }
    }

    public static void searchRecord(String keyword) {
        boolean found = false;
        for (Mobile m : allMobiles) {
            if (m.matches(keyword)) {
                m.displayRecord();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No match found for \"" + keyword + "\"");
        }
    }

    public static void deleteRecord(int code) {
        boolean removed = allMobiles.removeIf(m -> m.code == code);
        System.out.println(removed ? "Mobile deleted." : "Code not found.");
    }

    private boolean matches(String keyword) {
        return name.equalsIgnoreCase(keyword) ||
               brand.equalsIgnoreCase(keyword) ||
               String.valueOf(code).equals(keyword);
    }
}

