class AC{
    int x=10;
    static class BC{
        int y=5;
    }
}
public class NestedClass {
    static void main(String[] args) {
        AC a1= new AC();
        System.out.println(a1.x);
        AC.BC b1= new AC.BC();
        System.out.println(b1.y);
    }
}