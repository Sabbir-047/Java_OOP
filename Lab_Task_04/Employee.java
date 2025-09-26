import java.util.Scanner;

public class Employee {
    private String name;
    private String id;
    private int age;
    private double salary;

    // name, id
    public void setEmpNameId(String name, String id) {
        this.name = name;
        this.id = id;
    }

    // age
    public void setAge(int age) {
        this.age = age;
    }

    // salary
    public void setSalary(double salary) {
        this.salary = salary;
    }

    // display
    public void display() {
        System.out.println("Name : " + name + " Id : " + id + " age : " + age + " salary : " + salary);
    }

    // main
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Take employee length : ");
        int n = input.nextInt();
        // created array of object
        Employee[] employees = new Employee[n];

        // taking inputs
        for (int i = 0; i < n; i++) {
            employees[i] = new Employee(); // taking each object space
            System.out.print("Name : ");
            String name = input.next();
            input.nextLine();
            System.out.print(" Id : ");
            String id = input.next();
            input.nextLine();
            System.out.print(" age : ");
            int age = input.nextInt();
            input.nextLine();
            System.out.print(" Salary : ");
            double salary = input.nextDouble();
            input.nextLine();

            employees[i].setEmpNameId(name, id);
            employees[i].setAge(age);
            employees[i].setSalary(salary);
        }

        // printing the values
        for (Employee emp : employees) {
            emp.display();
        }

        input.close();
    }
}