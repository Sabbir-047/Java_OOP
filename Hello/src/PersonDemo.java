class Person {
    String name;
    int age;

    Person(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class PersonDemo {
    public static void main(String[] args) {
        Person person1 = new Person("Sabbbir", 21);
        Person person2 = new Person("Reza", 22);

        person1.display();
        person2.display();
    }
}

