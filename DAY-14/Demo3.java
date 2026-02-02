class A {
    int x;
    String name;

    A() {
        x = 10;
        name = "Swarup";

    }

    void show() {
        System.out.println("id : " + x);
        System.out.println("name : " + name);
    }
}

public class Demo3 {
    public static void main(String[] args) {
        A a = new A();
        a.show();
    }

}
