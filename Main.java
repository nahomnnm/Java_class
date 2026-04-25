class Person {
    String name;
    void walk() { System.out.println("Walking..."); }
}
class Employee extends Person {
    void work() { System.out.println("Working up..."); }
}
class Manager extends Employee {
    void manage() { System.out.println("Managing..."); }
}
public class Main {
    public static void main(String[] args) {
        Manager m = new Manager();
        m.name = "Ali"; m.walk(); m.work(); m.manage();
    }
}
