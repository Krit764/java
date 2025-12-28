class Person {
    String name;
    Person(String name) {
        this.name = name;
    }
}

class Student extends Person {
    int age;
    Student(String name, int age) {
        super(name); // call parent constructor
        this.age = age;
    }
    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class ConstructorOverriding {
    public static void main(String[] args) {
        Student s = new Student("Kritan", 21);
        s.display();
    }
}
