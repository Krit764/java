class MathOperation {
    int sum(int a, int b) { return a + b; }
    double sum(double a, double b) { return a + b; }
}

public class CompileTimePolymorphism {
    public static void main(String[] args) {
        MathOperation m = new MathOperation();
        System.out.println(m.sum(5, 10));      // int sum
        System.out.println(m.sum(5.5, 10.5));  // double sum
    }
}
