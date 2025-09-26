public class MyClass {
    public static void main(String[] args) {
        Mobile m1 = new Mobile();
        m1.insertRecord("Pixel 8", 201, 699.99, "Google");

        Mobile m2 = new Mobile();
        m2.insertRecord("Galaxy S21", 202, 599.00, "Samsung");

        Mobile m3 = new Mobile();
        m3.insertRecord("iPhone 13", 203, 799.00, "Apple");

        System.out.println("\n All Mobile Records:");
        Mobile.displayAll();

        System.out.println("\n Searching for 'Samsung':");
        Mobile.searchRecord("Samsung");

        System.out.println("\n Deleting Mobile with code 202...");
        Mobile.deleteRecord(202);

        System.out.println("\n Remaining Mobile Records:");
        Mobile.displayAll();
    }
}
