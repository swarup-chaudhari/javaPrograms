class A {
    void show() {
        System.out.println("Hello");
    }
}

class D extends A {
    void demo() {
        super.show();
        System.out.println("Welcome");
    }
}

public class SuperMethod {
    public static void main(String[] args) {
        D d = new D();
        d.demo();
    }
}
