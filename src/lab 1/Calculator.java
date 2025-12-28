import java.util.*;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        System.out.println("1: Add\n2: Subtract\n3: Multiply\n4: Divide");
        System.out.print("Choose operation: ");
        int ch = sc.nextInt();

        switch (ch) {
            case 1 -> System.out.println("Result = " + (a + b));
            case 2 -> System.out.println("Result = " + (a - b));
            case 3 -> System.out.println("Result = " + (a * b));
            case 4 -> System.out.println("Result = " + (a / b));
            default -> System.out.println("Invalid choice");
        }
    }
}
