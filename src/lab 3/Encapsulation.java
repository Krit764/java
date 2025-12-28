class Student {
    private String name;  // private variable

    public void setName(String name) {  // setter
        this.name = name;
    }

    public String getName() {  // getter
        return name;
    }
}

public class Encapsulation{
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("Kritan");
        System.out.println("Student Name: " + s.getName());
    }
}
