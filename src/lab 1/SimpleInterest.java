import java.util.*;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal: ");
        double p = sc.nextDouble();
        System.out.print("Enter Time: ");
        double t = sc.nextDouble();
        System.out.print("Enter Rate: ");
        double r = sc.nextDouble();

        double si = (p * t * r) / 100;
        double amount = p + si;

        System.out.println("Simple Interest = " + si);
        System.out.println("Amount = " + amount);
    }
}
