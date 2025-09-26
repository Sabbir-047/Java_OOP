public class Person {
    String name;
    int id;

    public static void main(String[] args){
        Person obj1 = new Person();
        Person obj2 = new Person();
        
        // object 1
        obj1.id = 111111;
        obj1.name = "duck";
        System.out.println("Id-1 : " + obj1.id + "\nName-1 : " + obj1.name);

        // object 2
        obj2.id = 122221;
        obj2.name = "duck go";
        System.out.println("Id-2 : " + obj2.id + "\nName-2 : " + obj2.name);
    }
} 
