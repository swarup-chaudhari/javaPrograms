interface A {
    void show();
}

interface B {
    void demo();
}

class C implements A, B {
    public void show() {
        System.out.println("Hello");
    }

    public void demo(){
        System.out.println("Welcome");
    }
}

public class MultipleInheritance {
    public static void main(String[] args) {
        C c1=new C();
        c1.show();
        c1.demo();

    }
}
