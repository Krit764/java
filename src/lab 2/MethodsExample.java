public class MethodsExample {

    // Static method
    static void staticMethod() {
        System.out.println("This is a static method.");
    }

    // Instance method
    void instanceMethod() {
        System.out.println("This is an instance method.");
    }

    public static void main(String[] args) {
        MethodsExample.staticMethod(); // Call static method

        MethodsExample obj = new MethodsExample();
        obj.instanceMethod(); // Call instance method
    }
}
