import java.util.*;

public class NestedIf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        if (age >= 18) {
            if (age >= 60)
                System.out.println("Senior Citizen");
            else
                System.out.println("Adult");
        } else {
            System.out.println("Minor");
        }
    }
}
