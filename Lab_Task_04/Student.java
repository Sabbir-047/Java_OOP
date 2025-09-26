public class Student {
    private String name;
    private int id;
    private double cg;

    // Constructor
    public Student(String name, int id, double cg) {
        this.name = name;
        this.id = id;
        this.cg = cg;
    }

    // display function
    public void display() {
        System.out.println("Name : " + name + " || Id :" + id + " || Cg :" + cg);
    }
}
