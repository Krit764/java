// Single Inheritance
class A {
    void msgA() { System.out.println("Class A"); }
}
class B extends A {
    void msgB() { System.out.println("Class B"); }
}

// Multilevel Inheritance
class C extends B {
    void msgC() { System.out.println("Class C"); }
}

// Hierarchical Inheritance
class D extends A {
    void msgD() { System.out.println("Class D"); }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        B b = new B();
        b.msgA(); b.msgB();

        C c = new C();
        c.msgA(); c.msgB(); c.msgC();

        D d = new D();
        d.msgA(); d.msgD();
    }
}
