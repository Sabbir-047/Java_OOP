public class Student1 {
    private String name;
    private int id;
    private double cg;

    // Constructor
    public void insertInfo(String name, int id, double cg) {
        this.name = name;
        this.id = id;
        this.cg = cg;
    }

    // display function
    public void display() {
        System.out.println("Name : " + name + " || Id :" + id + " || Cg :" + cg);
    }
}
