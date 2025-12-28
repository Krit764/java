class Animal {
    String color = "White";
    void displayColor() { System.out.println("Animal color: " + color); }
}

class Dog extends Animal {
    String color = "Brown";
    void displayColor() {
        System.out.println("Dog color: " + color);
        System.out.println("Parent color: " + super.color); // access parent
    }
}

public class Superrrrrrr {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.displayColor();
    }
}
