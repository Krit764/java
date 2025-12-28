public class MethodOverloading {

    // Overloaded method 1
    void sum(int a, int b) {
        System.out.println("Sum of 2 integers: " + (a + b));
    }

    // Overloaded method 2
    void sum(double a, double b) {
        System.out.println("Sum of 2 doubles: " + (a + b));
    }

    public static void main(String[] args) {
        MethodOverloading obj = new MethodOverloading();
        obj.sum(5, 10);
        obj.sum(5.5, 10.5);
    }
}
